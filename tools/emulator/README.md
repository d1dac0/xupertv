# Android TV test matrix

How to reproduce the TV devices XuperTV is tested on, used by the emulator
smoke tests in #38. The emulator covers UI, focus/D-pad navigation, launch and
basic playback flows. Real decoder, DRM, HDMI and arm64 behaviour is covered
by the hardware item (#16 / `hardware`), not here.

## Matrix

| Target | API | RAM | Notes |
| --- | --- | --- | --- |
| Low-end TV box | 28 | 1536 MB (1.5 GB) | Lowest supported API, smallest heap, check for OOM and slow first frame. |
| Mid TV box | 30 | 2048 MB | Legacy TV experience, older WebView and media stack. |
| Reference TV | 33 | 3072 MB (3 GB) | Default emulator target, closest to the current field boxes. |
| TV 1080p panel | 33 | 2048 MB | `tv_1080p` profile, xhdpi (320 dpi), 1920x1080. The same APK is 4K-capable: the UI is density-based and the panel scales. |
| Real arm64 box | - | varies | Hardware-only: real remote, hardware decoders, HDMI/DRM. Tracked by #16 / `hardware`. |

The 4K check is a display-size check, not a separate image: run the 1080p AVD
with `-skin 3840x2160` (or change `hw.lcd.width/height` to 3840x2160 while
keeping `hw.lcd.density=320`) and verify text and focus borders still scale.

## Prerequisites

- JDK 17 (`JAVA_HOME`).
- Android SDK with `cmdline-tools`, `platform-tools`, `emulator` and the
  system image for the API level you want.

Install a system image (example: API 33 Google APIs x86_64):

```
sdkmanager "system-images;android-33;google_apis;x86_64"
sdkmanager --licenses
```

API 28/30 images are also available as `system-images;android-28;google_apis;x86_64`,
`system-images;android-30;google_apis;x86_64` and (for TV) `...;android-tv;x86_64`.
On Apple Silicon use the `arm64-v8a` ABI instead of `x86_64`.

`create_tv_avd.ps1` finds the SDK through `-SdkRoot`, `ANDROID_SDK_ROOT`,
`ANDROID_HOME`, `%LOCALAPPDATA%\Android\Sdk` or `%USERPROFILE%\tools\android-sdk`,
in that order. AVDs are looked up in `ANDROID_USER_HOME\avd` (where
`avdmanager` writes by default), `ANDROID_AVD_HOME` and
`%USERPROFILE%\.android\avd`, so an existing AVD is never overwritten.

## Create an AVD

Default (API 33, TV 1080p profile, 2 GB RAM):

```powershell
.\tools\emulator\create_tv_avd.ps1
```

The other matrix entries:

```powershell
.\tools\emulator\create_tv_avd.ps1 -Name xtv_tv_api28_lowram -ApiLevel 28 -RamMb 1536 -DataPartitionGb 2
.\tools\emulator\create_tv_avd.ps1 -Name xtv_tv_api30 -ApiLevel 30 -RamMb 2048
.\tools\emulator\create_tv_avd.ps1 -Name xtv_tv_api33_3gb -ApiLevel 33 -RamMb 3072
```

Start one (the script never starts the emulator itself):

```powershell
& "$env:ANDROID_SDK_ROOT\emulator\emulator.exe" -avd xtv_tv_test -no-snapshot -gpu swiftshader_indirect
```

## What the script does

1. Resolves the SDK, the newest `cmdline-tools`, `avdmanager`, `sdkmanager` and
   the AVD home (`ANDROID_AVD_HOME`, `ANDROID_USER_HOME\avd`, or `~\.android\avd`).
2. Refuses to continue if an AVD with the requested name already exists. It
   never deletes, recreates or edits existing AVDs, and never passes
   `--force` to `avdmanager`.
3. Checks that the system image is installed. If not, it prints the exact
   `sdkmanager` command (and the `--licenses` command) and exits with code 2
   instead of failing silently.
4. Picks the `tv_1080p` device profile when `avdmanager list device` offers it,
   otherwise `tv_720p`, otherwise a 1080p phone profile (`Nexus 5`, then
   `pixel`, then `medium_phone`), and overrides the display to 1920x1080 xhdpi.
5. Creates the AVD with `avdmanager create avd` and writes the settings below
   into its `config.ini`.

## config.ini values

These are the exact values written by the script (all overridable by
parameters):

| Key | Value | Why |
| --- | --- | --- |
| `hw.ramSize` | `2048` (`-RamMb`) | Matches the mid TV box; use 1536 for the low-RAM target and 3072 for the 3 GB target. |
| `vm.heapSize` | `256` (`-HeapMb`) | The app does not use `largeHeap`; this catches heap misuse. |
| `disk.dataPartition.size` | `4G` (`-DataPartitionGb`) | Enough for the APK, logs and a few videos; 2G for the low-RAM target. |
| `hw.lcd.width` | `1920` | 1080p TV panel. |
| `hw.lcd.height` | `1080` | 1080p TV panel. |
| `hw.lcd.density` | `320` | xhdpi, the TV baseline used by the layouts. |
| `hw.initialOrientation` | `landscape` | TVs are always landscape. |
| `hw.keyboard` | `yes` | Lets a host keyboard type into search fields. |
| `hw.dPad` | `yes` | Enables D-pad input from the host and the emulator remote. |
| `hw.gpu.enabled` | `yes` | Render on the host. |
| `hw.gpu.mode` | `swiftshader_indirect` | Software GPU, so results do not depend on the host GPU driver. |
| `hw.cpu.ncore` | `4` | Typical TV box CPU count. |
| `hw.audioInput` | `no` | TVs have no microphone. |
| `hw.camera.back` / `hw.camera.front` | `none` | TVs have no cameras. |
| `showDeviceFrame` | `no` | The TV frame only wastes screen space. |
| `PlayStore.enabled` | `no` | `google_apis` image, no Play Store. |
| `fastboot.forceColdBoot` | `yes` | Every run starts from the same cold state. |
| `fastboot.forceFastBoot` | `no` | Do not reuse a stale snapshot. |

The SD card is created at 512 MB by `avdmanager` (`-SdCardMb`).

## Manual verification

```powershell
# device profiles and existing AVDs
avdmanager list device
avdmanager list avd
```

Do not start a new AVD while another emulator (for example `rf_pixel`) is
running; stop it first or run the new AVD on a different port with
`-port 5556`.

## CI note

The smoke tests in #38 run these commands on a headless runner, for example:

```powershell
.\tools\emulator\create_tv_avd.ps1 -Name xtv_ci -RamMb 3072
emulator -avd xtv_ci -no-window -no-audio -no-snapshot -gpu swiftshader_indirect
adb wait-for-device
```

An AVD is a generated artifact, not a checked-in binary: the script plus the
values above are the reproducible definition.
