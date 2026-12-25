# PHASE_2_DEVICE_QA_REPORT.md

**Phase:** 2 — Real Device QA and Visual Polish Gate  
**Branch:** `phase2/device-qa` (no master changes, no force-push)  
**Date:** 2026-12-25  
**Status:** **BLOCKED** (device identified; exact APK install/launch/screenshot automation blocked by local shell permission/SELinux constraints; no screenshots fabricated)

## 1) Device / environment (actual)

- Device model (getprop `ro.product.model`): **moto g96 5G**
- Android version (getprop `ro.build.version.release`): **16**
- Device codename (getprop `ro.product.device`): **cuscoi**
- Shell identity: `uid=10534(u0_a534)` (Antigem/Termux-like app context on the device itself)

## 2) ADB connectivity check (actual)

Checked as requested (no assumption):
- `adb` binary: **NOT FOUND** (`which adb` empty; no `/usr/bin/adb`, `/usr/local/bin/adb`, `/data/user/0/ai.antigem/files/usr/bin/adb`, `/system/bin/adb`)
- ADB env/sockets: `ADB_SERVER_SOCKET` empty, `ANDROID_ADB_SERVER_PORT` empty, no `/tmp/adb*` sockets, no running adb process.
- Available local device tools: `pm`, `am`, `cmd`, `dumpsys`, `screencap`, `input`, `settings`, `getprop` (on-device local shell).

**Conclusion:** No ADB transport/binary available. This session is running on the target device itself (local shell), not via ADB.

## 3) APK under test (verified)

- Release: `debug-1ce08e5` (Phase 2 CI build)
- Asset: `app-debug.apk`
- Expected/verified SHA-256: `e92077b4c6fd5c5bf5cd1e741c093f3b353417a1e83b27598f35fc4257afa1a3`
- Size: `17,222,817 bytes` (17M)
- Downloaded locally for QA: `/data/user/0/ai.antigem/files/usr/tmp/opencode/app-debug-phase2.apk` (SHA-256 re-verified, matches)
- Copied for manual install: `/sdcard/Download/sonatoni-jubo-sangha-phase2-1ce08e5.apk` (SHA-256 same file)

## 4) Install/launch attempt (actual)

### Install attempts (all failed due to SELinux/file access from this shell context)
1. `pm install -r /data/user/0/ai.antigem/files/usr/tmp/opencode/app-debug-phase2.apk`  
   **Error:** `Unable to open file ... context u:object_r:app_data_file:s0 ... Consider using a file under /data/local/tmp/`
2. `pm install -r /sdcard/Download/sonatoni-jubo-sangha-phase2-1ce08e5.apk`  
   **Error:** `Unable to open file ... context u:object_r:fuse:s0 ... Consider using a file under /data/local/tmp/`
3. `cp ... /data/local/tmp/phase2.apk`  
   **Error:** `Permission denied` (cannot write `/data/local/tmp`)
4. `cmd package install-create` + `install-write`/`install-commit` (session)  
   **Result:** failed (package manager shell command exception; file not installable from accessible paths)

### Package presence check
- `pm list packages | grep sonatoni` indicates `package:com.sonatoni.jubosangha` exists on device (version/SHA not confirmed as Phase 2 APK). I did **not** launch or screenshot an unverified installed version as Phase 2 evidence.

## 5) Device QA execution results

- Install exact Phase 2 APK: **BLOCKED** (permission/SELinux path constraints)
- Launch app: **NOT TESTED** (exact APK not installed by this session)
- Genuine screenshots: **NOT CAPTURED** (no fabricated screenshots). `device_shots/phase2/` contains README only.
- 20 navigation destinations test: **NOT TESTED**
- Bengali/English switching runtime: **NOT TESTED**
- Light/dark theme runtime: **NOT TESTED**
- Scrolling/search/filter/form validation runtime: **NOT TESTED**
- Text clipping/overlap/layout overflow/touch target runtime: **NOT TESTED**
- Logcat crash capture: **NOT TESTED** (no controlled launch of exact build)
- Rendered UI verification: **NOT TESTED**

## 6) Defects/fixes

- No code/UI fixes applied during this QA (could not run the exact APK on-device). No Phase 2 commits modified.

## 7) Existing CI evidence (reference)

- Phase 2 CI build/tests/APK verified: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51837653353 (success, commit `1ce08e5`, SHA `e92077b4c6fd5c5bf5cd1e741c093f3b353417a1e83b27598f35fc4257afa1a3`)

## 8) Required manual unblock (minimal)

To complete this gate on the same device:
1. Install `/sdcard/Download/sonatoni-jubo-sangha-phase2-1ce08e5.apk` manually (or allow an ADB/session with install permission).
2. Confirm installed package/version corresponds to Phase 2 build.
3. Re-run this QA pass and capture real screenshots for all 20 screens (BN/EN, dark/light, key interactions) + logcat.

**No master changes. No force-push. No Phase 3 started.**
