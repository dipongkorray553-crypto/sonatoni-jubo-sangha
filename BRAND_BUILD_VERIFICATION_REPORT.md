# Brand Build Verification Report

## GitHub Actions evidence
- Workflow: Sonatoni Jubo Sangha Android Debug Build
- Run ID: `51851851339`
- Run: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51851851339
- Branch: `phase2/brand-implementation`
- Code commit built: `55b124b4c8f6ddfc9f9d8a534807363d2f78adbb`
- Overall conclusion: **success**
- Unit-test step: **success** (`./gradlew testDebugUnitTest --stacktrace`; Gradle reported `BUILD SUCCESSFUL in 1m 29s`)
- APK build step: **success** (`./gradlew assembleDebug --stacktrace`; Gradle reported `BUILD SUCCESSFUL in 1m 30s`)
- Verify APK step: **success**
- GitHub Release publish step: **success**

## APK evidence
- CI path: `app/build/outputs/apk/debug/app-debug.apk`
- Size: `17,492,059 bytes` (displayed as 17M in runner listing)
- SHA-256: `046b38822b3d023b0ddc278b26b1d149ef3126ea819816d5500ef8083e8b499b`
- AAPT package: `com.sonatoni.jubosangha`
- versionCode: 2
- versionName: `1.1.0-phase1`
- compile/target SDK: 35
- application label: `Sonatoni Youth Association`
- Release: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases/tag/debug-55b124b
- Direct APK: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases/download/debug-55b124b/app-debug.apk
- Release asset size/digest verified with `gh release view`: 17,492,059 bytes; SHA-256 matches the CI checksum.

## Scope limits
- CI verifies resource/Kotlin compilation and JVM tests. It does not prove actual launcher appearance, system splash rendering, or Bengali glyph shaping on a physical device.
- Moto G96/device install and runtime screenshots: **NOT TESTED** in this run. No device result is claimed.
