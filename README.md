# XuperTV 4.34.4 (com.lite.fczx) - recovered Gradle project

Hybrid source rebuild of the shipped XuperTV APK (versionCode 43404), an
IPTV/VOD player for Android TV boxes and sticks.

The project is built from the original resources, manifest, assets and native
libraries. Classes whose decompiled source compiles are built from source; the
rest are loaded from the original dex files appended to the APK at runtime, so
the app stays binary compatible with itself.

## Layout

- `java-project/` - the Gradle project and its README with build details.
- `java-project/app/src/main/java` - classes compiled from source.
- `java-project/app/src/main/res` - original resources (locked resource IDs).
- `java-project/original-dex` - original `classes*.dex`, appended at runtime.
- `java-project/hybridize.py` - appends the dex, aligns and signs the APK.

The original APK, the full JADX/Vineflower decompile trees and build outputs
are intentionally not committed (see `.gitignore`); they are reproducible from
the shipped APK.

## Build

Requirements: JDK 17, Android SDK (compileSdk 36, build tools 36.1.0),
Gradle 8.13, Python.

```
gradle :app:hybridDebug
```

ABI splits are enabled, so the output directory contains per-ABI APKs plus a
universal APK:

```
app/build/outputs/apk/debug/app-arm64-v8a-debug.apk
app/build/outputs/apk/debug/app-armeabi-v7a-debug.apk
app/build/outputs/apk/debug/app-universal-debug.apk
```

Install the APK matching the device and start the launcher activity:

```
adb install -r app-arm64-v8a-debug.apk
adb shell am start -n com.lite.fczx/com.interactive.brasiliptv.ui.activity.WelcomeActivity
```

## Optimizations applied to this rebuild

- Focus border animates translation only (no per-frame `requestLayout`).
- Per-frame logging removed from the VOD detail root view.
- Download database cursors closed; count queries use SQL `count()`.
- Locale pruning, ABI splits and no `largeHeap`.
- Various TV layout fixes (readable text sizes, no perpetual marquees,
  bounded RecyclerView measurement).

## Disclaimer

This repository contains recovered/decompiled material for research and
auditing. XuperTV and all third-party trademarks and libraries belong to their
respective owners.
