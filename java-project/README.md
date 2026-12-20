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

## How it works

The APK is rebuilt from the original resources, manifest, assets and native
libraries. App classes whose decompiled source compiles are built from source
and placed in the first dex files; everything else is loaded from the original
dex files appended after them. Because the decompiler keeps the original dex
names, the source classes stay binary compatible with the original ones.

## Source coverage

- 711 app source files compile in this build and are
  verified on the emulator: the APK installs, the app starts and reaches the
  LIVE home screen with the channel list.
- 1,060 other app source files are in `reference-pending/java` and come from
  the original dex files at runtime.
- Known gap: the full Vineflower tree is syntactically valid but still has
  semantic errors (generics, synthetic members), so a 100% source build is not
  there yet.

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
