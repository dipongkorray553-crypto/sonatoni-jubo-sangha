# PHASE_2_10_1_TEST_REPORT.md

## Unit test source
`app/src/test/kotlin/com/sonatoni/jubosangha/core/auth/AuthValidationTest.kt`

Tests added:
- Backend-only auth contract never returns an authenticated success.
- Member/Admin auth route constants are defined.
- Protected route names remain explicit.

## x86_64 CI execution
- Run: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51898620849
- Unit-test step: SUCCESS
- `./gradlew testDebugUnitTest --stacktrace`
- Result: `BUILD SUCCESSFUL in 1m 29s`

## Compose UI tests
NOT RUN. No Compose UI instrumentation test source was added to avoid falsely claiming runtime UI verification. The existing Android UI test dependencies are not evidence of executed tests.

## Device tests
BLOCKED. `adb` was not on PATH and no supported device/testing environment was available.

## Local validation
No local JVM/Gradle test pass is claimed. Local Gradle was blocked by x86-64 AAPT2 running on AArch64.
