# PHASE_2_10_1_REMEDIATION_REPORT.md

**Status:** PARTIAL
**Starting HEAD:** `c00d86337cbd6e5fc7e1d8fb60dff6cce5f96484`
**Implementation HEAD:** `2ec851a282fb3a733ec7fbe38f1f14acc29bb152`
**Branch:** `phase2/brand-implementation`

## Implemented
- Member login UI route and screen.
- Member registration UI route and screen.
- Admin login UI route and screen.
- Password visibility controls.
- Local input validation for required fields and password length/match.
- Backend-required authentication contract.
- Explicit unauthorized-admin screen.
- Admin dashboard and application approval routes now render the unauthorized screen instead of privileged preview screens.
- More/module navigation exposes login UI and clearly labels backend dependency.

## Blocked/not implemented
- Real member login or registration.
- Session persistence, refresh, expiry and logout semantics.
- Server-side role verification.
- Protected operations/server authorization.
- Compose UI/device runtime tests.
- Real-device installation/screenshots/Bengali rendering.

## Build evidence
GitHub Actions run: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51898620849
- Unit tests: SUCCESS, `BUILD SUCCESSFUL in 1m 29s`
- Debug APK: SUCCESS, `BUILD SUCCESSFUL in 1m 36s`
- APK package: `com.sonatoni.jubosangha`
- SHA-256: `c083ab17e3ca01804e7484b4cc00e7ef2aa124a984983f0fd9af11cdc7b746b4`

The release and exact release digest are recorded in `PHASE_2_10_1_BUILD_CI_REPORT.md`.

## Device and architecture limits
No `adb` binary or device was available. The local environment is AArch64 and the local AAPT2 executable is x86-64, so local builds cannot run it. The implementation was compiled by x86-64 GitHub Actions.
