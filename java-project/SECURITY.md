# Security and privacy posture

This project is a rebuild of the XuperTV Android TV app (`com.lite.fczx`) from
its published APK. The app is a hybrid: some classes are compiled from
decompiled source, the rest run from the original dex files appended to the
APK. This document records what is exposed, what has been fixed, and what only
the app owner can decide.

## Public identifiers and credentials in the tree

The tree is public. Anything checked in must be treated as public.

| Item | Where | Status |
| --- | --- | --- |
| `PORTAL_KEY` | `app/src/main/AndroidManifest.xml` (`<meta-data>`) | **Public.** Owner must rotate it and inject it from a local, untracked file. |
| Firebase project id / sender id | `res/values/strings.xml` (`project_id`, `gcm_defaultSenderId`) | Public identifiers, not secrets. Useful for abuse, so the owner should restrict the Firebase project. |
| Firebase API key | not present in the tree (`google_crash_reporting_api_key` is empty, no `google-services.json`) | Nothing to rotate here. If a key exists in the deployed build or in the owner's GCP project, restrict and rotate it there. |
| Obfuscated endpoint/config strings | `res/values/strings.xml` (`portal_main`, `portal_backup`, `ad_main`, `bigbee_main`, `epg_main`, `notice_main`, `upgrade_main`, `scan_qr_login`, ...) | Hex-encoded values consumed by the original dex. Treat them as sensitive; they are shipped in every copy of the APK regardless. |
| `BUGLY_APPID` | Manifest | Empty. |

These values cannot be made secret in a client app: any key shipped in an APK
can be extracted. The fix is server-side restriction plus rotation, not
hiding.

## Fixed in the tree

- **Backups disabled**: `android:allowBackup="false"` on `<application>`, so
  app data (including cached credentials) is not copied off-device by Android
  backup. `requestLegacyExternalStorage` was also dropped.
- **Signing passwords off the command line**: `hybridize.py` passes the
  keystore and key passwords to `apksigner` through private temporary files
  (`file:` scheme, mode 0600, deleted afterwards) instead of `pass:` arguments
  visible in the process list.
- **Push constants are immutable**: the Umeng message type constants in
  `com/module/db/UmengPush.java` are `static final`.
- **Update installation path removed**: `DownloadFileProvider` and
  `REQUEST_INSTALL_PACKAGES` are no longer in the manifest, and the update
  check is stubbed in `p9/a.java`.

## Exported components

Only two components are exported. Both are required.

| Component | Exported | Why it must stay exported |
| --- | --- | --- |
| `com.interactive.brasiliptv.ui.activity.WelcomeActivity` | `true` | Launcher entry point. It declares `MAIN` + `LAUNCHER` + `LEANBACK_LAUNCHER`; the TV launcher and the system must be able to start it. Removing this breaks starting the app. |
| `com.umeng.message.UMessageNotifyActivity` (activity-alias, target `UPushMessageNotifyActivity`) | `true` | Target of the Umeng push notification click (`com.umeng.message.action.notify`). The notification is posted by the system/Umeng process outside the app, so it must be reachable externally. It is also declared in `<queries>`. |

Everything else is a non-exported component: internal activities, Umeng/ACCS
push services and receivers, Firebase/DataTransport services, the Therouter
and Umeng content providers, and `ReportService`. Components with an
intent-filter already declare `android:exported="false"` explicitly;
components without one default to non-exported.

No other component was changed to `exported="false"` because none is
currently exported - there is nothing safe to tighten without changing the
list above. If a future manifest adds a component without `exported`, review
it before merging.

## PendingIntents

- Editable source (`app/src/main/java`): **no** `PendingIntent.getActivity`,
  `getService` or `getBroadcast` call exists, so there is nothing to patch
  with `FLAG_IMMUTABLE`.
- Binary-only code: the original dex files and `libs/xupertv-classes.jar` do
  contain `PendingIntent` call sites (for example `a4.a`, `l4.c`, `w4.a`,
  `i4.i`, `i4.j`, the Firebase Messaging classes, `UmengMessageHandler` and
  `com.taobao.accs.net.e`). They cannot be edited without bringing those
  classes into the source build. They are recorded here rather than changed.

## Cleartext network traffic

`res/xml/network_security_config.xml` sets
`cleartextTrafficPermitted="true"` for the base configuration, i.e. HTTP is
allowed to every host.

This is deliberate: IPTV stream URLs, EPG and portal endpoints are often
plain HTTP and are supplied at runtime by the portal, so their hosts are not
known at build time. Tightening this blindly would break playback and login.
The correct fix is a per-deployment `domain-config` (or HTTPS-only portal and
stream URLs), which depends on the owner's servers. Until then:

- any HTTP URL the app loads is readable and modifiable on the network;
- credentials sent over HTTP are exposed.

## Trackers and privacy

Third-party SDKs present in the manifest/dex:

- **Umeng / Alibaba push** (Umeng message, ACCS, Agoo) - push notifications
  and device identifiers.
- **Firebase** (Messaging, Installations, DataTransport) - analytics and
  Crashlytics collection are disabled by manifest flags, but messaging and
  installations still run.
- **Google Play services** (base, DataTransport/CCT) - transport and
  advertising id (`com.google.android.gms.permission.AD_ID` is requested).
- No advertising SDK is declared in the manifest.

There is no consent screen or privacy notice in the TV UI. That is a product
and legal decision for the owner (see below).

## Still needed from the owner

1. **Rotate `PORTAL_KEY`** and stop committing it; inject it from a local file
   at build time.
2. **Restrict/rotate the Firebase API key** in GCP (application restrictions,
   API restrictions) or finish removing Firebase.
3. **Decide the licensing/IP posture** of publishing decompiled third-party
   code (private repository? take-down risk?) and record the decision.
4. **Add a consent/privacy notice** for the TV UI covering Umeng, Firebase and
   Google Play services, or remove the trackers.
5. Optionally move HTTP endpoints to HTTPS so cleartext can be disabled.
