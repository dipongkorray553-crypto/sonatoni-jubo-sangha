# Controlled Compose Redesign Plan — Phase 1.1

**Original implementation source:** existing `:app` Kotlin + Jetpack Compose application
**Starting HEAD:** `fc84a5a5ed4e9fda3130c5c2a4fd1fe7fa7e1beed` is superseded here by the verified repository HEAD below; see Git log.

## Phase 1.1 stage gate
- Branch: `phase2/brand-implementation`
- Verified repository HEAD at audit time: `fc84a5a5ed4e9fda3130c5c2a4fd1fe7fa7e1bb0`
- Existing module: `:app` only
- Existing application ID: `com.sonatoni.jubosangha`
- Architecture: Compose, Material 3, Compose Navigation
- No ZIP Java/XML source will be copied into `:app`

## Updated ZIP ideas adopted safely
- Banner-first dashboard hierarchy
- Explicit `Data unavailable` treatment instead of fake values
- Financial overview grouped below member metrics
- Warm Ivory, Burgundy and Gold visual direction
- Device date may be presentation-only and must not be presented as organization data
- Scrollable mobile-first layout
- Bengali and English resource/content parity

## ZIP ideas rejected
- Java `Activity` replacement
- XML layout replacement
- Groovy-only build downgrade
- Manifest `allowBackup=true`
- Version downgrade to `1.0.0`/`versionCode=1`
- Placeholder launcher icon
- Loss of Compose navigation and existing Member/Admin features

## Stage A — plan and audit
No business data source exists in the repository. Therefore:
- No dashboard total may be rendered as 0 unless a verified source explicitly confirms an empty dataset.
- The UI will use `Loading`, `Backend Required`, `Data Unavailable` and `Empty` states.
- Authentication UI remains UI_ONLY until a real provider exists.
- Admin routes remain protected by the existing deny boundary.

## Stage B — design system and dashboard
- Reuse `core/ui/Components.kt` and `core/designsystem/*`.
- Improve shared cards, section headers and quick actions.
- Redesign the dashboard banner and unavailable-data sections.
- Add testable presentation components rather than demo records.
- No fake event dates or financial amounts.

## Stage C — Member UI
- Preserve route callbacks and local validation behavior.
- Improve hierarchy and touch targets in Member screens.
- Use backend-required/empty states for all external data.
- Do not add fake member records or success submission.

## Stage D — Admin UI
- Preserve dark premium styling and route denial.
- Improve existing preview UI only where no backend operation is implied.
- No destructive action is presented as an actual approval/rejection.

## Stage E — verification
- `git diff --check`
- `./gradlew testDebugUnitTest`
- `./gradlew lintDebug assembleDebug`
- GitHub Actions x86_64 build
- Source scan for `PreviewData`, fake names, sample money and credentials
- Navigation regression review
- APK SHA-256 and package ID verification
- Real device testing: NOT RUN unless a device is available

## Stop conditions
- Existing navigation regressions
- Stale/dangerous demo business content
- Auth or financial operation falsely claiming success
- Build failure without verified source fix
- Any attempt to use the ZIP as a source replacement
