# PHASE_2_10_1_BUILD_CI_REPORT.md

## Local AAPT2 investigation
- Environment architecture: `aarch64`
- Local AAPT2: ELF 64-bit x86-64
- Result: `cannot execute binary file: Exec format error`
- Conclusion: previous syntax error was the ARM64 host failing to execute an x86-64 AAPT2 binary, not a Gradle source syntax issue.
- No blind Gradle/SDK configuration changes were made.

## CI build
- Workflow: Sonatoni Jubo Sangha Android Debug Build
- Run: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51898620849
- Branch: `phase2/brand-implementation`
- HEAD: `2ec851a282fb3a733ec7fbe38f1f14acc29bb152`
- Status: COMPLETED/SUCCESS
- Unit tests: SUCCESS
- `assembleDebug`: SUCCESS
- Verify APK: SUCCESS
- AAPT package: `com.sonatoni.jubosangha`
- Version: `1.1.0-phase1`, versionCode `2`, platformBuildVersionCode `35`

## APK
- Release: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases/tag/debug-2ec851a
- Direct: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases/download/debug-2ec851a/app-debug.apk
- Size: `17,524,886 bytes`
- SHA-256: `c083ab17e3ca01804e7484b4cc00e7ef2aa124a984983f0fd9af11cdc7b746b4`
