# XuperTV 4.34.4 - recovered Gradle project

Rebuild of `com.lite.fczx` 4.34.4 (versionCode 43404) from the original APK
(`../xupertv.apk`, SHA-256 `4df9bdc5187fc1e1c01be1ec8f1047c57d68f86cb08c1ec16e2069df289ebf0d`).

## Layout

| Path | Contents |
| --- | --- |
| `app/src/main/java` | App sources compiled by this build (Vineflower decompile, original dex names) |
| `app/src/main/res` | Original resources. `values/public_ids.xml` locks the original resource IDs; `app/stable-ids.txt` feeds them to AAPT2 |
| `app/src/main/assets`, `app/src/main/jniLibs` | Original assets and native libraries |
| `app/libs/xupertv-classes.jar` | Classes of the original APK, `compileOnly` (not packaged) |
| `original-dex/` | Original `classes.dex`, `classes2.dex`, `classes3.dex`, appended to the APK at runtime |
| `reference-jadx/java` | Full JADX decompile of the APK (readable reference, not compiled) |
| `reference-pending/java` | App sources not yet part of the build |
| `reference-vineflower/java` | Full Vineflower decompile (base for the full source rebuild) |
| `hybridize.py` | Appends the original dex files, aligns and signs the APK |

## Build

### Required versions

| Tool | Version | Notes |
| --- | --- | --- |
| JDK | 17 | Set `JAVA_HOME` to it. JDK 21 hits a javac crash on the decompiled signatures. |
| Gradle | 8.13 | No wrapper is committed; install Gradle 8.13 and run it from `java-project/`. |
| Android SDK platform | 36 (`android-36`) | `compileSdk 36`. |
| Android build-tools | 36.1.0 | Pinned by `app/build.gradle` (`buildToolsVersion '36.1.0'`). |
| Python | 3 | Used by `hybridize.py` (and the scripts in `tools/`). |

### Clean clone

```
git clone https://github.com/d1dac0/xupertv.git
cd xupertv/java-project
copy local.properties.example local.properties
```

Then edit `sdk.dir` in `local.properties` to point at your Android SDK (it is
git-ignored; never put secrets in it). Install the SDK pieces with
`sdkmanager "platforms;android-36" "build-tools;36.1.0"` if they are missing.

### Environment check

Before building, validate the machine setup:

```
powershell -ExecutionPolicy Bypass -File java-project/tools/check_build_env.ps1
```

It checks the JDK 17 in `JAVA_HOME`, the SDK path from `local.properties`,
build-tools 36.1.0, platform android-36 and Python 3, reports whether
`keystore.properties` exists, and exits 1 with a list of what is missing.

### Build

```
set JAVA_HOME=C:\tools\jdk17
gradle :app:hybridDebug
```

`hybridDebug` runs `assembleDebug`, then appends the original dex files as
`classesN.dex`, zipaligns and re-signs every produced APK with the debug
keystore. ABI splits are enabled, so the output directory contains
`app-arm64-v8a-debug.apk`, `app-armeabi-v7a-debug.apk` and the universal
`app-universal-debug.apk` in `app/build/outputs/apk/debug/`.

Install the APK that matches the device (or the universal one):

```
adb install -r app/build/outputs/apk/debug/app-arm64-v8a-debug.apk
adb shell am start -n com.lite.fczx/com.interactive.brasiliptv.ui.activity.WelcomeActivity
```

## Release (CI)

`.github/workflows/release.yml` builds and publishes a release when a tag
matching `v*` is pushed. Required repository secrets
(Settings > Secrets and variables > Actions):

| Secret | Contents |
| --- | --- |
| `XTV_KEYSTORE_BASE64` | Release keystore, base64-encoded: `base64 -w0 xupertv-release.jks` |
| `XTV_KEYSTORE_PASSWORD` | Keystore password |
| `XTV_KEY_ALIAS` | Key alias |
| `XTV_KEY_PASSWORD` | Key password (falls back to the keystore password when empty) |

The workflow decodes the keystore, writes `keystore.properties` (git-ignored),
runs `gradle :app:hybridDebug` and attaches the APKs to the GitHub release. If
`XTV_KEYSTORE_BASE64` is not set, it still builds and uploads debug-signed APKs
as artifacts, but publishes no release.

Release steps:

1. Bump `versionCode` and `versionName` in `app/build.gradle` and commit to `main`.
2. Tag and push it: `git tag v4.34.5 && git push origin v4.34.5`.
3. Wait for the `Release` workflow and check the GitHub release.

Back up `xupertv-release.jks` and its passwords offline: losing them blocks all
future updates, because Android only installs an update signed with the same key.
The full policy (keystore, versioning, release steps, rollback, approval) is in [RELEASE.md](RELEASE.md).

## How it works

The APK is rebuilt from the original resources, manifest, assets and native
libraries. App classes whose decompiled source compiles are built from source
and placed in the first dex files; everything else is loaded from the original
dex files appended after them. Because the decompiler keeps the original dex
names, the source classes stay binary compatible with the original ones.

## Source coverage

The build is hybrid: classes under `app/src/main/java` are compiled from
source, and every other class of the original APK is loaded from the appended
original dex files. `tools/source_coverage.py` measures that split instead of
estimating it: it counts the source classes (`R`/`R$*` excluded) and the
`.class` entries of `app/libs/xupertv-classes.jar` (the original APK classes,
`compileOnly`), then ranks the packages that are still binary-only.

Current snapshot (2026-12-20):

- 529 source classes against 16,401 classes in the jar, so about 3.2% of the
  app's classes are source-backed (530 when inner classes of source files are
  included). The rest is binary-only.
- Largest binary-only packages: `h8` (305), `com.request.result` (209), `ac`
  (195), `l8` (192), `s8` (184), `c6` (133), `antlr` (131), `kd` (129).
- The percentage is low because the jar holds every packaged library
  (androidx, Kotlin, RxJava, Umeng, ...), not only app code. The ranking hides
  known third-party prefixes; the rows that remain are mostly app or
  obfuscated code.
- The build is verified on the emulator: the APK installs, the app starts and
  reaches the LIVE home screen with the channel list.
- Known gap: the full Vineflower tree is syntactically valid but still has
  semantic errors (generics, synthetic members), so a 100% source build is not
  there yet.

Run it (it is a report, it always exits 0):

```
python java-project/tools/source_coverage.py
python java-project/tools/source_coverage.py --markdown   # for an issue or PR
python java-project/tools/source_coverage.py --all-packages
```

`--all-packages` keeps third-party packages in the ranking; `--source-dir` and
`--jar` point the tool at another tree.

## Update functionality removed

The app can no longer update itself:

- `app/src/main/java/p9/a.java` is a stub replacement of the update client:
  its `f(...)` (the `/MarketServer/update` check used by `md.d` and `ha.f1`)
  does nothing, so no update dialog is ever shown from an API response.
- `app/src/main/java/com/module/db/UmengPushDao.java` drops upgrade messages:
  `addMessage` ignores `UmengPush.TYPE_UPGRADE`, `addOrUpdateUpgradeMessage`
  is empty, and `queryAllMessage` filters upgrade rows. Upgrade pushes
  (`TYPE_UPGRADE = "3"`) therefore never reach the message center
  (`wd.k`) or the upgrade dialogs (`md.b`/`md.d`).

`DownloadFileProvider` and the `REQUEST_INSTALL_PACKAGES` permission were also
removed from the manifest.

The update classes themselves still exist in the original dex, but they are
unreachable through these entry points. To physically delete them, they must
be brought into the source build (`md.d`, `md.b`, `ha.f1`, `wd.k`, `y9.d`,
`x8.p`, `o9.a`, `u9.d`) and their decompile errors fixed.

## Instrumentation tests

`app/src/androidTest/java/com/lite/fczx/AppSmokeTest.java` is a smoke test that starts the target application and checks its context.

The standard Gradle path does not work for this hybrid build: `gradle :app:connectedDebugAndroidTest` installs the plain Gradle APK, which lacks the ~1,000 classes that live in the original dex files, so the target `Application` (`com.interactive.brasiliptv.app.AppWrapper`) cannot be instantiated:

```
java.lang.ClassNotFoundException: Didn't find class "com.interactive.brasiliptv.app.AppWrapper"
```

Run the test manually against the hybrid APK instead:

```
gradle :app:hybridDebug
adb install -r app/build/outputs/apk/debug/app-universal-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w com.lite.fczx.test/androidx.test.runner.AndroidJUnitRunner
```

Expected output:

```
com.lite.fczx.AppSmokeTest:.

Time: 0.043

OK (1 test)
```

Use the APK that matches the device ABI (or the universal one).

## Known limitations

- Use JDK 17. JDK 21 hits a javac crash on the decompiled signatures.
- Practical minimum API is 21: the app's `Application` class comes from the
  original dex, which needs native multidex.
- The debug signature differs from the original release key, so the original
  app must be uninstalled before installing this build.

## Adding more source files

1. Take a file from `reference-vineflower/java` (keep the whole `Outer$*`
   family together).
2. Put it under `app/src/main/java` with the same relative path.
3. Run `gradle :app:hybridDebug` and fix any compile errors.
4. If it does not compile, move it to `reference-pending/java` again.

Classes that are not in the build are still present at runtime from the
original dex, so the app keeps working while coverage grows.
