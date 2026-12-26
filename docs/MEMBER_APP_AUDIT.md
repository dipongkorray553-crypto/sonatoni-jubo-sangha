# Member App Complete Project Audit — Sonatoni Youth Association

**Organization:** Sonatoni Youth Association / সোনাতনী যুব সংঘ  
**Package / Application ID:** `com.sonatoni.jubosangha`  
**Repository:** `dipongkorray553-crypto/sonatoni-jubo-sangha`  
**Audited Branch:** `work/manual-ui-development`  
**Audited HEAD Commit:** `371e54c` (`fix: resolve remaining Kotlin build errors`)  
**Audit Date:** 2026-12-26  
**Scope:** Member-facing Android application only (ordinary users and registered members). Admin features are out of scope.

---

## 1. Build, Toolchain & CI Status

| Item | Current Value | Notes |
| --- | --- | --- |
| AGP | `8.13.2` | Via `gradle/libs.versions.toml` |
| Kotlin | `2.0.21` | With `kotlin-compose` plugin |
| Gradle Wrapper | `8.14.4` | `./gradlew` present and executable |
| Compose BOM | `2024.12.01` | Material 3 + `material-icons-extended` |
| Navigation Compose | `2.8.5` | Single-module `NavHost` in `AppRoot.kt` |
| Lifecycle / ViewModel | `2.8.7` | Only `HomeViewModel` exists |
| SplashScreen API | `androidx.core:core-splashscreen:1.0.1` | Installed in `MainActivity.kt` |
| `compileSdk` / `targetSdk` | `35` / `35` | `android-36` (Android 16) SDK is available locally in `/opt/android-sdk/platforms/android-36`, ready for future upgrade when approved |
| `minSdk` | `26` | Android 8.0+ |
| `versionCode` / `versionName` | `2` / `1.1.0-phase1` | Update planned when shipping upgraded member build |
| Root `build.gradle.kts` | **Missing** | Currently `app/build.gradle.kts` resolves plugins via `settings.gradle.kts` + version catalog. |
| GitHub Actions CI | **Passing** on `371e54c` | Run `51930669679` (`completed / success`) on `work/manual-ui-development` |
| Local VM Build | **Blocked (Plugin resolution)** | `./gradlew testDebugUnitTest --no-daemon` could not resolve `org.jetbrains.kotlin.android:2.0.21` from Maven/Gradle repos in this sandbox environment. Pre-installed SDKs include `android-34`, `android-35`, `android-36` and `build-tools 35.0.0`. CI (`ubuntu-latest` x86-64) is the verified build runner. |
| Existing Unit Tests | 4 files | `AuthValidationTest.kt`, `BrandIdentityTest.kt`, `HomeUiStateZeroDemoTest.kt`, `HomeViewModelTest.kt` |

---

## 2. Architecture & Codebase Inventory

- **Total Kotlin lines (`app/src/main/kotlin`):** 4,872 lines across 42 files.
- **No DataStore, Room, Retrofit/Ktor, Hilt/Koin, or Coil** dependencies are configured. Preferences (language, dark theme) live only in memory inside `HomeViewModel` (`MutableStateFlow<HomeUiState>`), so they reset when the process restarts.
- **No `INTERNET` permission** is declared in `AndroidManifest.xml` (no network layer exists yet).
- **Clear zero-demo-data contract already in place:**
  - `core/data/DataAvailability.kt` (`Loading`, `BackendRequired`, `Available<T>`, `Error`)
  - `core/auth/AuthContract.kt` (`AuthenticationService`, `BackendNotConfiguredAuthentication`, `AuthResult.BackendRequired`)
  - `core/ui/DataState.kt` (`LoadingState`, `BackendRequiredState`, `DataErrorState`)
- **Domain models** exist in `domain/model/Models.kt` (`Member`, `Notice`, `EventItem`, `Transaction`, `Meeting`, `GalleryItem`, `NotificationItem`, `ActivityItem`).

### Critical Codebase Findings & Technical Debt

1. **Duplicate / Orphaned Donations Screen:**
   - `AppRoot.kt` imports the 12-line stub `feature/finance/DonationsScreen.kt`.
   - The fuller 192-line `feature/donations/DonationsScreen.kt` is **orphaned and never navigated to**.
2. **12–26 Line Stub Screens:**
   - `CommitteeScreen.kt` (12 lines)
   - `ReceiptScreen.kt` (12 lines)
   - `ReportsScreen.kt` (12 lines)
   - `GalleryScreen.kt` (12 lines)
   - `MemberDetailsScreen.kt` (12 lines)
   - `NotificationsScreen.kt` (12 lines)
   - `ProfileScreen.kt` (12 lines)
   - `IncomeExpenseScreen.kt` (19 lines)
   - `PublicProfileScreen.kt` (26 lines)
3. **Out-of-Scope Admin Artifacts Still Present:**
   - `Routes.ADMIN`, `Routes.ADMIN_LOGIN`, `Routes.APPLICATION_APPROVAL` remain in `AppRoutes.kt` and `AppRoot.kt`.
   - `feature/admin/AdminDashboardScreen.kt` (12 lines) and `feature/applications/ApplicationApprovalScreen.kt` (12 lines) exist as stubs.
   - `AdminLoginScreen` exists in `feature/auth/AuthScreens.kt` and `SonatoniAdminTheme` / `AdminColors` exist in `Theme.kt`.
   - `HomeScreen.kt` currently links the "Pending Applications" stat tile directly to `Routes.APPLICATION_APPROVAL` (`UnauthorizedAdminScreen`), which is confusing and dead-end for ordinary members.
4. **Navigation Structure Mismatch with Member Focus:**
   - Current bottom navigation has 4 items: `Home`, `Members`, `Finance`, `More`.
   - Target member-first bottom navigation: **Home**, **Notices**, **Activities** (Events + Meetings), **Membership** (Digital Membership Card + Status + Application), **Profile** (Member Profile + Settings/Org/Gallery/Donations/Directory shortcuts).
   - `HomeScreen.kt` creates a nested `Scaffold` inside `AppRoot`'s `Scaffold`, causing unnecessary padding/inset complexity.
5. **Localization Gaps:**
   - `res/values/strings.xml` and `res/values-bn/strings.xml` only contain **15 strings each** (legacy Phase 1 strings).
   - Nearly all UI copy, validation messages, and empty states are hardcoded inline with `if (isBn) "..." else "..."`.
   - Multiple `contentDescription` attributes in `HomeScreen.kt` and `AppRoot.kt` are hardcoded in English (`"Language"`, `"Theme"`, `"Notifications"`, `"Profile"`, `item.labelEn`).
   - `SettingsScreen.kt` uses a `Switch` labeled "English language" when toggled rather than an explicit Bengali / English selector.
6. **Accessibility & Layout Issues:**
   - `HomeScreen.kt` TopAppBar action buttons use `Modifier.size(44.dp)`, which is **below the 48×48 dp minimum touch target**.
   - Four `IconButton` actions sit in the `HomeScreen` TopAppBar beside a long organization name ("Sonatoni Youth Association"), risking truncation on compact screens (360 dp wide).
   - `Type.kt` defines negative `letterSpacing` on display/headline/title styles (`-1.2.sp` to `-0.2.sp`) and maps **one single font file** (`noto_sans_bengali.ttf`) to all 4 weights (`Normal`, `Medium`, `SemiBold`, `Bold`), while `Manrope` (`manrope.ttf`) is defined but unused. Negative letter spacing degrades Bengali conjunct readability.
7. **Legacy / Redundant Files:**
   - `app/build.gradle.kts.pending`, `app/build.gradle.legacy`, `user_gradle.properties`, and numerous historical `PHASE_*.md` reports clutter the root directory. These are preserved untouched for history safety.

---

## 3. Brand Asset Visual Audit

All 6 requested assets were visually inspected:

| Asset Path | Dimensions | Format | Visual Audit Findings | Usage Recommendation |
| --- | --- | --- | --- | --- |
| `app/src/main/res/drawable-nodpi/sonatoni_main_emblem.png` | `710 × 750` | RGB PNG (no alpha) | Cropped from the full concept sheet. **Outer corners contain red/yellow/black compression artifacts and a vertical gold edge line on the right.** Inner circular seal, Bengali/English lettering, Om, temple, youth silhouettes, book, and "Estd. 2025" ribbon are crisp. | Use inside a **circular clip (`CircleShape`) with subtle scale/inset crop (~1.04–1.08×)** so artifact corners are completely hidden. Request a clean transparent PNG export (`1024×1024`) in future asset refresh. |
| `app/src/main/res/drawable-nodpi/sonatoni_splash_poster.png` | `353 × 775` | RGB PNG (no alpha) | Low resolution for modern FHD+/QHD+ phones; includes thin outer crop border from concept sheet. Rich burgundy + gold Om + temple + bilingual wordmark composition. | Do **not** stretch full-screen at low res without framing. Use centered/framed with matching deep burgundy background (`#3D1023`) and subtle radial glow, or replace later with a `1080×1920+` export. |
| `design/brand/previews/sonatoni_app_icon_concept.png` | `260 × 360` | RGB PNG (no alpha) | Reference sheet crop showing simplified gold Om + temple + youth + book mark with wordmark inside a rounded gold-bordered burgundy plaque. | Reference only (already informed `ic_member_launcher_foreground.xml`). |
| `design/brand/previews/sonatoni_full_concept_reference.png` | `1287 × 1222` | RGB PNG (no alpha) | Complete master identity board showing emblem, icon concept, splash poster, and both banners. | Reference only. Do not bundle into APK. |
| `design/brand/previews/sonatoni_banner_bengali_english.png` | `1280 × 230` | RGB PNG (no alpha) | Cleanest wide asset: emblem + divider + Bengali/English wordmark + temple silhouette + gold wave. Good sharpness. | Suitable reference for hero header layout and About/Organization banner (not altered or moved unnecessarily). |
| `design/brand/previews/sonatoni_banner_english.png` | `1280 × 270` | RGB PNG (no alpha) | Contains a thick solid **black artifact bar** along the bottom edge. | Reference only; do not display directly without cropping/cleanup. |

### Missing / Recommended Asset Specification

| Asset Name | Target Path | Spec | Purpose |
| --- | --- | --- | --- |
| `sonatoni_main_emblem_transparent.png` | `app/src/main/res/drawable-nodpi/` | `1024×1024` RGBA PNG, transparent outside circular gold rim | Clean unclipped rendering on dark, ivory, and burgundy surfaces |
| `sonatoni_splash_poster_hd.png` | `app/src/main/res/drawable-nodpi/` | `1080×1920` RGB/RGBA PNG, edge-to-edge bleed (no border frame) | Full-bleed crisp splash/welcome artwork |
| `noto_sans_bengali_medium/semibold/bold.ttf` | `app/src/main/res/font/` | Separate static weights (or variable font setup) | Crisp visual weight hierarchy in Bengali headings vs body |
| `manrope_medium/semibold/bold.ttf` | `app/src/main/res/font/` | Static weights for Latin/English text | Distinct editorial pairing for English mode and numerals |

---

## 4. Backend & Offline Readiness Assessment

- **Authentication:** Not configured (`BackendNotConfiguredAuthentication` returns `AuthResult.BackendRequired`). No fake login, fake tokens, or fake verification.
- **Data Persistence / Offline:** No Room DB, DataStore, or disk cache yet.
  - **Can work offline right now:** Brand identity, navigation, organization mission/vision/static copy, member-facing UI shells, theme & language preferences (once persisted locally via `SharedPreferences` / lightweight storage without adding unneeded heavy dependencies).
  - **Requires backend:** Member login/registration/forgot password, member profile & edit, verified digital membership card & QR, member directory, notices feed, events & RSVP, meetings & attendance, donations & verified receipts, gallery media URLs, push notifications.
- **Safety:** Zero fabricated member records, zero fake announcements, zero fake transaction IDs or QR codes.

---

## 5. Recommended Implementation Plan

1. **Phase A (Complete):** Audit repo, assets, CI, and publish `docs/MEMBER_APP_AUDIT.md` & `docs/MEMBER_APP_FEATURE_MATRIX.md`.
2. **Phase B (Complete):** Define tokens, contrast-checked palette, typography, components, and motion in `docs/PREMIUM_DESIGN_SYSTEM.md`.
3. **Phase C — Foundation & Core Member Experience:**
   - **C1 — Theme, Typography & Brand Surface Components:** Refine `Color.kt`, `Theme.kt`, `Type.kt` (remove negative Bengali letter-spacing, pair `Manrope` for English mode where appropriate), add clean circular-clipped emblem component (`SonatoniEmblem`) and upgraded `PremiumComponents.kt`.
   - **C2 — Member-First Navigation & Local Preferences:** Upgrade bottom navigation to 5 member-focused destinations (`Home`, `Notices`, `Activities`, `Membership`, `Profile`), remove admin quick-link confusion from `HomeScreen`, persist language/theme locally via `SharedPreferences` (zero new dependency bloat).
   - **C3 — Welcome / Onboarding & Home Redesign:** Add concise public welcome/intro flow and upgrade `HomeScreen` (editorial layout, 48dp touch targets, honest status banners, no nested `Scaffold`, no crowded TopAppBar).
   - **C4 — Membership, Profile & Directory:** Upgrade `ProfileScreen`, `MembershipCard` (no fake QR — honest verification placeholder), `MembershipApplicationScreen`, `MembersScreen`, `MemberDetailsScreen`.
   - **C5 — Notices, Activities & Meetings:** Upgrade `NoticesScreen`, combine/link `EventsScreen`, `EventDetailsScreen`, and `MeetingsScreen` under cohesive **Activities** experience.
   - **C6 — Donations (deduplicate!), Organization Info, Gallery, Notifications & Settings:** Wire the richer `feature/donations/DonationsScreen.kt` (deprecate/unify duplicate stub), upgrade `PublicProfileScreen` (About/Mission/Vision/Activities/Contact), `GalleryScreen`, `NotificationsScreen`, and `SettingsScreen` (explicit Bengali/English switch, theme, notifications info, privacy, support, version).
   - **C7 — Auth Polish & Honest Backend Contracts:** Upgrade `MemberLoginScreen` & `MemberRegistrationScreen` with localized validation, password visibility, and forgot-password backend-required state. Keep admin workflows out of ordinary member flows.
4. **Phase D — Repository Contracts & Online/Offline Documentation:** Define clean repository interfaces (Auth, Member, Notices, Events, Meetings, Donations, Gallery, Notifications) returning `DataAvailability<T>` so a future backend plugs in cleanly.
5. **Phase E — Verification:** Push to `work/manual-ui-development` so GitHub Actions (`ubuntu-latest` x86-64) runs `testDebugUnitTest` and `assembleDebug`, plus update/expand unit tests for new navigation/state/localization rules.
6. **Phase F — Final Report:** Publish `docs/MEMBER_APP_FINAL_REPORT.md` with exact commit SHAs, CI build status, remaining backend dependencies, and roadmap.
