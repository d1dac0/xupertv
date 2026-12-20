# Release policy

How XuperTV is versioned, signed, published and rolled back. The CI side lives
in `.github/workflows/release.yml`; this document is the operating contract
around it.

## Keystore policy

The release key is the identity of the app. Android only installs an update
over `com.lite.fczx` when the new APK has the same application ID **and is
signed with the same key** as the installed one.

- **Location:** the release keystore lives outside the repository at
  `C:\Users\diema\.keystores\xupertv-release.jks`.
- **Never committed:** `keystore.properties` is git-ignored (`.gitignore`), as
  are `*.jks`, `*.keystore` and `.keystores/`. `hybridize.py` reads
  `java-project/keystore.properties` when it exists and uses its `storeFile`,
  `storePassword`, `keyAlias` and `keyPassword` (key password falls back to the
  store password). Without it, the build is signed with the debug keystore.
- **CI:** the same keystore is stored base64-encoded in the repository secrets
  `XTV_KEYSTORE_BASE64`, `XTV_KEYSTORE_PASSWORD`, `XTV_KEY_ALIAS` and
  `XTV_KEY_PASSWORD`. The workflow decodes it to `xupertv-release.jks` and
  writes a temporary `keystore.properties` on the runner.
- **Backup:** keep at least two offline copies of the `.jks` file **and** the
  passwords and alias (password manager plus an offline medium). A backup that
  is missing the password is worthless.
- **Loss:** if the keystore or its password is lost, in-place updates become
  impossible. Every user must uninstall the app (losing its data) before
  installing a build signed with a new key.
- **Rotation:** generate a new keystore (`keytool -genkeypair ...`), update the
  four GitHub secrets, and treat it as a new app identity: existing installs
  cannot be updated in place and must be uninstalled and reinstalled. Announce
  a rotation before publishing the first release with the new key.

## Versioning contract

The single source of truth is `app/build.gradle` (`defaultConfig`):

```groovy
versionCode 43405
versionName '4.34.5'
```

- **`versionCode` must increase on every published build.** Android rejects an
  APK whose `versionCode` is lower than the installed one.
- **`versionName` must be greater than the installed build's versionName**, and
  the **GitHub release tag must be `v` + `versionName`** (for example
  `versionName '4.34.5'` -> tag `v4.34.5`).
- The in-app updater (`p9/a.java`) queries
  `https://api.github.com/repos/d1dac0/xupertv/releases/latest`, strips a
  leading `v`/`V` from the tag and compares it numerically with the installed
  `versionName`. It only prompts when the tag is strictly newer, so a tag lower
  than or equal to the installed version never prompts. A release without an
  `.apk` asset is ignored too.
- A release body containing `[FORCE]` or `FORCE_UPDATE` marks the update as
  mandatory.
- The CI workflow does not check the tag against `versionName`; the rule is
  enforced by whoever cuts the release. Check it before pushing the tag.

## Release steps

1. **Bump the version** in `app/build.gradle`: increase `versionCode` by at
   least 1 and set `versionName` to the new version. Commit it to `main` (via a
   pull request).
2. **Build locally** from `java-project/` with the release `keystore.properties`
   in place:
   `gradle :app:hybridDebug`
3. **Verify the APKs** in `app/build/outputs/apk/debug/`
   (`app-arm64-v8a-debug.apk`, `app-armeabi-v7a-debug.apk`,
   `app-universal-debug.apk`):
   - `apksigner verify --print-certs app-universal-debug.apk` shows the release
     certificate, not the debug one.
   - Install one on a device (`adb install -r ...`), start the app and check
     that the updater does not offer the same version.
4. **Tag** the commit: `git tag v4.34.5` (must equal `v` + `versionName`).
5. **Push the tag:** `git push origin v4.34.5`. The `Release` workflow builds
   `:app:hybridDebug` and publishes the GitHub release with the APKs attached
   (only when the signing secrets are configured; otherwise it uploads
   debug-signed artifacts and publishes nothing).
6. **Verify the GitHub release:**
   `gh release view v4.34.5 --repo d1dac0/xupertv` lists the APK assets, and
   `gh api repos/d1dac0/xupertv/releases/latest --jq .tag_name` returns the new
   tag (the updater uses `/releases/latest`, so a draft or prerelease is not
   seen).
7. **Approval:** get the release approved before announcing it (see below).

## Staged rollout and approval

- A release is published by CI but not announced until it has been manually
  approved after a device check (install, start, updater prompt, no re-prompt
  after installing).
- Keep the **previous APK** available (the previous GitHub release is never
  deleted) so users and testers can go back.
- Announce only after approval. If a problem is found, publish a fix as a new
  higher version instead of editing the release.

## Rollback and downgrade

- **Android rejects a lower `versionCode`.** There is no simple "roll back the
  release" for users already updated: the previous APK cannot be installed
  over the new one (`INSTALL_FAILED_VERSION_DOWNGRADE`).
- **Preferred rollback:** publish a new release with a higher
  `versionCode`/`versionName` containing the fix (or the reverted change).
- **Emergency downgrade on a device** (same signing key required):
  `adb install -d -r app-universal-debug.apk`. The `-d` flag allows a version
  downgrade.
- **Uninstall/reinstall** (`adb uninstall com.lite.fczx`, then install the older
  APK) always works but erases the app data.
