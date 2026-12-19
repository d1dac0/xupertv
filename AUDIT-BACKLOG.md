# XuperTV 4.34.4 - Audit Backlog

Living backlog from the two audit passes (2026-12-18/19). ID `XTV-<n>`.
Class: **E** = EDITABLE (compiled from source), **B** = BINARY-ONLY (original dex).
Status: **Done**, **Backlog**, **Blocked** (needs a device/release), **Won't fix**.

Health score at last review: **4/10** - functional and stable on the emulator, but
TV focus rendering, player teardown and main-thread DB work remain the weak points.

## Sprint 1 - closed

| ID | Finding | Location | Class | Status |
|----|---------|----------|-------|--------|
| XTV-1 | Per-frame `StringBuilder` + `Log.d` in `dispatchDraw` | `VodDetailRootView` | E | Done - logs only on exception |
| XTV-2 | Focus border animated `LayoutParams` width/height (layout per frame) | `BaseEffectBridgeWrapper$ScaleView`, `MainUpView` | E | Done - new `ScaleBorderBridge` animates translation; size changes once |
| XTV-3 | Download DB cursors never closed, N+1 thread query, two DB handles | `DefaultDownloadDBController` | E | Done - cursors closed, helper extracted, one handle |
| XTV-4 | Message counts loaded whole tables | `UmengPushDao` | E | Done - `Selector.count()` |
| XTV-5 | Perpetual marquees / 10-13sp text / `wrap_content` RecyclerView / `match_parent` after sibling icon | several layouts | E | Done (focus-trap attributes left: they are intentional edge guards) |
| XTV-6 | `largeHeap`, unused locales, duplicated ABIs | manifest, `app/build.gradle` | E | Done - `resConfigs`, ABI splits; `largeHeap` removed (needs low-RAM regression) |
| XTV-7 | `hybridDebug` appended the original dex again on every run | `hybridize.py` | E | Done - idempotent by SHA-256 |
| XTV-8 | `UmengPush` constants (`TYPE_*`, `UN_READ`) were `null` after recovery | `UmengPush` | E | Done - values restored from the dex |
| XTV-9 | NPE when `MemoryListView` has no `OnItemSelectedListener` | `MemoryListView` | E | Done - null check |
| XTV-10 | `Rect` allocated on every focus-border draw | `BaseEffectBridgeWrapper` | E | Done - reusable field |
| XTV-11 | GitHub release update notifications | `p9/a.java` | E | Done - verified end-to-end on the emulator |
| XTV-12 | Firebase push/crash reporting | manifest | E | Done (partial) - FCM services, Crashlytics and Analytics registrars removed; see XTV-20 |
| XTV-13 | Leaked Google API key in the public repo | `values/strings.xml` | E | Mitigated - dummy key in the tree, history force-pushed; old key must still be revoked in GCP |

## Backlog - next candidates

| ID | Finding | Location | Class | Status |
|----|---------|----------|-------|--------|
| XTV-14 | N+1 SQLite queries on the UI thread (one per EPG program) | `c8.v.a0` called from `g8/y.java:236`, `h8/y0.java:397,477,579,748` | B | Backlog - location corrected after spike |
| XTV-15 | `onResume` Rx subscription never disposed; emitter never completes; bare `subscribe()` without `onError` | `VodDetailsActivity` | B | Backlog |
| XTV-16 | 90 s interval `M1` and `C1` not disposed in `onDestroyView` | `ud/n1.java` | B | Backlog |
| XTV-17 | Fire-and-forget subscriptions; Firebase init + token fetch before `super.onCreate()` | `HomeActivity` | B | Done - `CompositeDisposable` (`mBag`), helper `h0(Disposable)`, both subscriptions registered, cleared in `onDestroy`; Firebase init/token fetch removed. Emulator: 7 tabs pass, player released on tab change, no fatal exceptions |
| XTV-18 | Two subscriptions never stored/disposed | `MFInfoBar` | B | Backlog |
| XTV-19 | 3 s Handler messages run after the Activity is destroyed | `VodCategoryActivity` | B | Backlog |
| XTV-20 | FirebaseApp initialized and fetched the FCM token at startup; API key could not be removed without a crash | `HomeActivity`, `strings.xml` | B | Done - `P6()` deleted, `t5.d.p(...)` call removed, `google_app_id`/`google_api_key` resources removed; `Q6()`/`e6()` kept for binary compat. Emulator: starts, warns "Default FirebaseApp failed to initialize" only |
| XTV-21 | Message popup holds the Activity, delayed focus steal after dismiss, DB on `computation()` | `wd/k.java` | B | Backlog |
| XTV-22 | `setSelection()` inside `getView()`, drawable reloaded per bind, Glide without `override()`/`RGB_565` | `b8/g`, `b8/b`, `xa/o0` | B | Done for `b8/g` - imported, setSelection posted, placeholder cached, Glide called directly; `b8/b`/`xa/o0` remain |
| XTV-23 | No audio focus request/abandon | `yc/e`, `ud/n1` | B | Backlog |
| XTV-24 | `singleTask` activities without `onNewIntent` (stale extras) | `TopicMoreActivity`, `LocalPlayActivity` | B | Done for `TopicMoreActivity` - imported to source, `onNewIntent` + `setIntent` + `recreate`; `LocalPlayActivity` remains |
| XTV-25 | Static `ThumbnailRequest.mDisposable`/`mthumbnailCallback` shared by all callers and never cleared | `ThumbnailRequest` | B | Done - imported into source; Retrofit cached, callback/disposable cleared |
| XTV-26 | Home `ViewPager2` had no `setOffscreenPageLimit`, so adjacent feature fragments stayed alive | `HomeActivity` | B | Done - `setOffscreenPageLimit(1)`; emulator: LIVE played, MOVIES tab released the player (`mediaPlayer has release`), no hidden playback |
| XTV-27 | Baseline profile is a 1.2 KB stub; R8/resource shrinking unsafe while the original dex is appended | `app/build.gradle` | E | Backlog |
| XTV-28 | `largeHeap` removal not regression-tested on a 1.5 GB device | manifest | E | Blocked - needs hardware |
| XTV-29 | Full app flow not verified on a real TV box (only API 35 x86_64 emulator) | - | - | Blocked - needs hardware |

## Notes

- Emulator run (API 35, x86_64): launch, D-pad navigation, VOD details, message center,
  upgrade dialog and live playback all work; no crash and no ANR.
- Binary-only items can only be fixed after importing the class family from
  `reference-vineflower/java` into the source build and verifying it on a device.
- The dummy Firebase key keeps the app starting; revoke the old key in Google Cloud
  Console to neutralize the historical exposure.
