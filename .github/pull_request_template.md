## Summary

<!-- Briefly describe what this pull request changes and why. -->

## Type of Change

- [ ] Feature (`feat`)
- [ ] Bug fix (`fix`)
- [ ] Documentation (`docs`)
- [ ] Tests (`test`)
- [ ] Maintenance / Chore (`chore`)

## Verification

- [ ] `git diff --check` passed
- [ ] `./gradlew testDebugUnitTest --no-daemon` passed
- [ ] `./gradlew assembleDebug --no-daemon` passed
- [ ] Device/emulator QA performed (or noted as unavailable)

## Quality Checklist

- [ ] Changes are scoped to this PR and avoid unrelated refactoring
- [ ] No fake/demo data or simulated backend states were added
- [ ] Both Bengali and English strings were checked (if UI changed)
- [ ] Light and Dark theme colors use existing `BrandTokens` / `MaterialTheme`
- [ ] No `app/build/`, APK, signing keys, or local config files are included
