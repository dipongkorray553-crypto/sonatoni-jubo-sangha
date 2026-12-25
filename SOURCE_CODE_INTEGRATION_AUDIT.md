# SOURCE_CODE_INTEGRATION_AUDIT.md

**Status:** VERIFIED (static inspection only; no build executed from ZIP; no device test)  
**Date:** 2026-12-25  
**Auditor:** OpenCode (automated, evidence-first)  
**Scope:** Inspect provided ZIP and compare with existing GitHub repository. No feature implementation started.

## 1) Inputs inspected

### A. Provided ZIP (read-only, not modified)
- Path: `/data/user/0/ai.antigem/files/home/.antigem/uploads/41dee70232d44248/sonatoni-jubo-sangha-fixed-source.zip`
- Size: 60225 bytes
- ZIP entries: 17 files
- Top-level: `sonatoni-jubo-sangha/`

**ZIP contents (complete):**
1. `.github/workflows/android-build.yml`
2. `.gitignore`
3. `README.md`
4. `app/build.gradle`
5. `app/src/main/AndroidManifest.xml`
6. `app/src/main/java/com/sonatoni/jubosangha/MainActivity.java` (24,862 bytes; single-file Java offline MVP)
7. `app/src/main/res/drawable/ic_launcher.xml`
8. `app/src/main/res/values/strings.xml`
9. `app/src/main/res/values/styles.xml`
10. `docs/SOURCE_AUDIT.md`
11. `docs/legacy/previous-compose-build-config.reference.txt`
12. `gradle.properties`
13. `gradle/wrapper/gradle-wrapper.jar`
14. `gradle/wrapper/gradle-wrapper.properties`
15. `gradlew`
16. `gradlew.bat`
17. `settings.gradle.kts`

### B. Existing repository (local working copy + GitHub)
- Repo: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha
- Branch audited: `master`
- Baseline commit (verified): `98a34743958b73a5b8298887a78031f0846c60ec` ("fix(ci): publish debug APK to GitHub Release for downloadable delivery")
- Latest verified CI build evidence (from previous re-audit): run https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51823684329 (success), APK SHA-256 `20ff20307a76f9ac3cb746c3056e07b17f46e36053d992f9af063308dc9f59bc`, package `com.sonatoni.jubosangha`, downloadable release https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases/tag/debug-98a3474. (This is evidence for the minimal skeleton build, not for full app features.)

**Repository tracked files (complete at baseline):**
1. `.github/workflows/android-build.yml`
2. `.gitignore`
3. `app/build.gradle`
4. `app/build.gradle.kts.pending` (preserved, inactive)
5. `app/src/main/AndroidManifest.xml`
6. `app/src/main/java/com/sonatoni/jubosangha/MainActivity.java` (minimal "Hello Sonatoni Jubo Sangha")
7. `app/src/main/res/mipmap-mdpi/ic_launcher.png` (0 bytes, placeholder)
8. `app/src/main/res/values/strings.xml`
9. `gradle.properties`
10. `gradle/libs.versions.toml`
11. `gradle/wrapper/gradle-wrapper.jar`
12. `gradle/wrapper/gradle-wrapper.properties`
13. `gradlew`
14. `gradlew.bat`
15. `settings.gradle.kts`
16. `user_gradle.properties`

## 2) What the ZIP actually contains (evidence)

### Implemented in ZIP (code exists; NOT verified by build/device in this environment)
- Single Activity (`MainActivity.java`, Java, Android View system) with bottom-nav style sections: Home, Members, Notices, Events, Finance, Settings.
- Local CRUD (create/list/long-press delete) for members, notices, events, income/expense transactions.
- Local persistence via `SharedPreferences` JSON (`sonatoni_local_store` / `organization_data`).
- Dashboard totals (member/notice/event counts; income/expense/net).
- Bengali/English UI toggle (stored in prefs).
- JSON backup export via `ACTION_CREATE_DOCUMENT` (no import/restore).
- Branded colors in code (maroon/saffron/gold/ivory) and vector launcher drawable.
- Simple GitHub Actions debug build workflow (artifact upload only, retention 1 day; no release publishing).

### Explicitly NOT implemented in ZIP (per ZIP's own README/audit and confirmed by inspection)
- No Kotlin, no Jetpack Compose, no Material 3 Compose, no MVVM/Clean Architecture layers.
- No Room database, no DataStore, no Coroutines/Flow architecture, no WorkManager, no Retrofit/OkHttp.
- No real authentication (no member/admin login), no role-based authorization, no secure session.
- No online backend, no Supabase/Firebase, no sync/conflict resolution, no multi-device support.
- No member registration/application workflow, no approval flow, no profile editing, no committee/role permissions.
- No meeting attendance, no gallery/media upload/management.
- No donation campaign management, no digital receipt/PDF, no financial reports, no approval workflow.
- No backup import/restore, no encrypted storage, no audit logs.
- No notifications.
- No automated tests (only junit dependency declared; no test source files).
- No release signing / Play config.

### ZIP quality/security findings
- Data stored as plain JSON in SharedPreferences (not encrypted). ZIP README correctly warns this.
- Financial records are simple local list entries; no transaction integrity, no audit trail, no server authority, no conflict handling.
- `allowBackup="false"` in ZIP manifest (good) but storage is still unencrypted.
- No INTERNET permission in ZIP manifest (matches offline-only MVP).
- `android:fontFamily="sans"` in styles is not a valid font family reference (minor).
- Launcher is vector drawable (usable). No adaptive-icon/mipmap density set.
- Package/applicationId is `com.sonatoni.jubosangha` (matches required).

## 3) Existing repository state (evidence)

- Current app is a **minimal skeleton**: Java `MainActivity` shows "Hello Sonatoni Jubo Sangha" only. No features.
- Active build: Groovy `app/build.gradle` (AGP 8.13.2, compileSdk/targetSdk 35, minSdk 26, appcompat/material/core-ktx deps, Compose disabled). This is the config proven by CI run 51823684329.
- Preserved inactive config: `app/build.gradle.kts.pending` + `gradle/libs.versions.toml` contain the intended modern stack (Compose BOM, Material3, Navigation, Room, Hilt, WorkManager, DataStore, Retrofit/OkHttp, Coil, security-crypto, coroutines, liquid-glass JitPack dep, test libs). **NOT IMPLEMENTED/NOT VERIFIED as a working build.** Also includes AGP/Kotlin versions that must be validated against real Maven repos before activation.
- Workflow on master publishes debug APK to GitHub Release (verified working).
- `mipmap-mdpi/ic_launcher.png` is 0 bytes (broken placeholder).
- Manifest has INTERNET permission and uses AppCompat theme.
- No Kotlin source, no architecture packages, no Room entities, no tests.

## 4) File-by-file comparison (ZIP vs repo)

| Area | ZIP | Repo (master 98a3474) | Comparison / risk |
|---|---|---|---|
| `MainActivity.java` | 24KB offline MVP (members/notices/events/finance/settings, BN/EN, SharedPreferences) | 16-line Hello World | ZIP has useful MVP UI/flow/content; but wrong tech stack for required app. |
| `app/build.gradle` | AGP 8.13.2, v1.0.1 (code 2), no appcompat/material deps, minify off both | AGP 8.13.2, v1.0.0 (code 1), has appcompat/material/core-ktx + test deps, aaptOptions | Different; repo build already CI-proven. ZIP removes deps used by current manifest theme. |
| `app/build.gradle.kts.pending` | absent (has legacy reference txt only) | present (Compose/Hilt/Room stack, unverified) | Repo preserves future-stack intent; ZIP drops it. Must not lose repo version. |
| `gradle/libs.versions.toml` | absent | present | Repo keeps dependency catalog; ZIP drops it. |
| `AndroidManifest.xml` | no INTERNET, allowBackup false, drawable launcher, custom style theme | INTERNET permission, allowBackup true, mipmap launcher, AppCompat theme | ZIP has safer allowBackup=false but breaks current theme/icon refs if merged blindly. |
| `res/values/strings.xml` | Bengali app name only | English app name + hello | ZIP better for branding; needs merge. |
| `res/values/styles.xml` | present (Material-light system theme) | absent | ZIP adds style; but required target is Compose Material3. |
| `res/drawable/ic_launcher.xml` | present (vector) | absent | ZIP useful (real icon). |
| `res/mipmap-mdpi/ic_launcher.png` | absent | present but 0 bytes | ZIP icon is better than broken PNG. |
| `settings.gradle.kts` | no JitPack | has JitPack (for liquid-glass) | Repo needed for planned deps. |
| `gradle.properties` | parallel/caching on, no java.home | similar but includes machine-java.home comment risk absent; repo has no java.home | Both safe. |
| `.gitignore` | ignores `gradle-wrapper.jar` (bad) and has `*.hprof` | correctly keeps wrapper jar | ZIP would break reproducible wrapper if applied. |
| `workflow` | simple artifact upload, retention 1 day, no release/aapt verify | release publishing + aapt verify + SHA256 + best-effort artifact | Repo workflow is superior/verified. Do NOT regress. |
| `docs/SOURCE_AUDIT.md` | present (describes ZIP MVP) | absent | Useful reference; can be added under docs. |
| `README.md` | present (MVP scope + warnings) | absent | Useful but must not overclaim. |
| `user_gradle.properties` | absent | present | Repo-only; harmless. |

## 5) Feature matrix (required vs ZIP vs repo)

Legend: VERIFIED = proven by build/test/device evidence; PARTIALLY VERIFIED = code exists but not fully proven; NOT IMPLEMENTED = missing; BLOCKED = cannot complete now; NOT TESTED = not run.

| Required feature | ZIP | Repo (master) | Evidence |
|---|---|---|---|
| Public home & organization info | PARTIALLY VERIFIED (local UI only) | NOT IMPLEMENTED | ZIP code shows home screen; no CI/device proof for ZIP build. |
| Member registration & login | NOT IMPLEMENTED | NOT IMPLEMENTED | ZIP has local member CRUD only, no auth. |
| Admin login & role-based permissions | NOT IMPLEMENTED | NOT IMPLEMENTED | No auth/RBAC in either. |
| Member profiles & directory | PARTIALLY VERIFIED (basic list) | NOT IMPLEMENTED | ZIP: name/phone/category/local id only. |
| Membership applications & approval | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Committee & role management | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Notices & announcements | PARTIALLY VERIFIED (local CRUD) | NOT IMPLEMENTED | ZIP only. |
| Events & event registration | PARTIALLY VERIFIED (local event CRUD, no registration) | NOT IMPLEMENTED | Registration missing. |
| Meetings & attendance | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Gallery & media management | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Donations & contribution records | PARTIALLY VERIFIED (basic income tx) | NOT IMPLEMENTED | No campaign/receipt/donor workflow. |
| Income & expense management | PARTIALLY VERIFIED (local ledger) | NOT IMPLEMENTED | No approvals/audit/immutable ledger. |
| Digital receipts | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Financial reports | NOT IMPLEMENTED (only totals) | NOT IMPLEMENTED | Missing real reports/export. |
| Offline DB & online sync | NOT IMPLEMENTED (SharedPreferences only) | NOT IMPLEMENTED | No Room, no sync. |
| Backup & restore | PARTIALLY VERIFIED (export only) | NOT IMPLEMENTED | No import/restore/encryption. |
| Notifications | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Audit logs & security settings | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Kotlin + Jetpack Compose + Material 3 | NOT IMPLEMENTED | NOT IMPLEMENTED (catalog pending only) | ZIP is Java/View; repo kts pending. |
| MVVM + Clean Architecture | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |
| Room/DataStore/WorkManager/Retrofit secure stack | NOT IMPLEMENTED | NOT IMPLEMENTED (declared pending only) | Missing runtime code. |
| Bengali+English support | PARTIALLY VERIFIED | NOT IMPLEMENTED | ZIP has runtime toggle for limited strings. |
| Dark/Light themes | NOT IMPLEMENTED | NOT IMPLEMENTED | ZIP light only. |
| Premium/Liquid Glass UI | NOT IMPLEMENTED | NOT IMPLEMENTED | Missing. |

## 6) Compatibility / build assessment

- **ZIP buildability:** Likely buildable on x86_64 CI with JDK21+Android SDK 35 (simple Java/AGP 8.13.2), but **NOT TESTED** in this audit. It would also need workflow/.gitignore fixes to avoid regressions.
- **Repo buildability:** VERIFIED by CI run 51823684329 (debug APK built, verified, released).
- **Required target stack buildability (Compose/Kotlin/Room/Hilt/liquid-glass):** NOT VERIFIED. `app/build.gradle.kts.pending` and `gradle/libs.versions.toml` contain versions that must be validated (AGP/Kotlin/plugin/Compose BOM/library compatibility). Liquid glass is a JitPack dependency (`com.github.ntvien:liquid-glass:0.4.0`) — network/JitPack availability and API fit must be verified during Phase 1.
- **Main conflict:** ZIP is Java/View/offline MVP; required product is Kotlin/Compose/MVVM/Room/secure/synced. Direct replacement would destroy the required architecture direction and remove repo CI/release improvements.

## 7) Security problems (must be handled in implementation)

- ZIP stores data as plain JSON in SharedPreferences (not encrypted, no auth, no multi-user isolation).
- No authentication/authorization/RBAC; admin/member separation absent.
- No audit trail; financial records mutable/deletable without controls.
- No input validation beyond basic empties/amount>0; no schema migrations.
- Backup export is plaintext JSON; no restore validation/signing/encryption.
- No secrets management needed yet, but future Supabase/Firebase keys must not be hardcoded.
- Release signing, Play integrity, privacy policy, and real-device security testing not done.

## 8) Recommended integration plan (safe)

**Do NOT replace repo with ZIP.** Use ZIP as reference/prototype only.

### Phase 1 (next, after this audit) — foundation only
1. Create/keep development branch (this branch: `phase1/kotlin-compose-foundation`).
2. Activate a Kotlin+Compose+Material3 build from `app/build.gradle.kts.pending`/`libs.versions.toml` **only after** making versions CI-resolvable; keep `app/build.gradle` as rollback reference until KTS build passes CI.
3. Establish package structure: `core/`, `data/`, `domain/`, `ui/`, `feature/` (Clean Architecture/MVVM).
4. Implement Compose app shell: theme (brand colors, dark/light), typography, navigation, Bengali/English string resources, feature flags/placeholders backed by real screens (no fake success).
5. Port ZIP's useful assets/content selectively: Bengali labels, brand palette, icon drawable, feature list/copy, and UX flow references.
6. Keep CI/release workflow intact.
7. Verify with GitHub Actions build + artifact/release; record SHA-256.

### Phase 2+ (incremental)
- Phase 2: public home/info + dashboard UI (real navigation/state).
- Phase 3: auth + RBAC (secure, no hardcoded creds).
- Phase 4: members/committee (Room-backed).
- Phase 5: notices/events/meetings/gallery.
- Phase 6: donations/finance/receipts/reports (transaction-safe).
- Phase 7: offline-first sync (WorkManager) + conflict strategy (no unsafe last-write-wins for financial records).
- Phase 8: security/tests/perf hardening.
- Phase 9: real-device Moto G96 test + release APK.

## 9) Exact files to modify in Phase 1 (proposed)

**Create (new):**
- `app/src/main/kotlin/com/sonatoni/jubosangha/` (new Kotlin source tree: `SonatoniApp.kt`, `MainActivity.kt`, `ui/theme/*`, `ui/navigation/*`, `ui/components/*`, `feature/home/*` minimal real screens)
- `app/src/main/res/values/strings.xml` (replace/expand with BN/EN keys) and `values-bn/strings.xml` (or resource strategy)
- `app/src/main/res/drawable/ic_launcher.xml` (port from ZIP, adapted)
- `app/proguard-rules.pro` (if missing)

**Modify:**
- `app/build.gradle.kts.pending` -> resolve to a working `app/build.gradle.kts` (or new KTS) with validated versions/plugins.
- `gradle/libs.versions.toml` (version corrections as needed for CI).
- `settings.gradle.kts` (only if needed for plugin/repos).
- `.github/workflows/android-build.yml` (only if build command/tooling needs adjustment; preserve release delivery).
- `app/src/main/AndroidManifest.xml` (Compose activity/theme, keep package).

**Preserve (do not delete during Phase 1):**
- `app/build.gradle` (rollback reference until KTS CI passes)
- `app/build.gradle.kts.pending` (reference until replaced by verified KTS)
- `gradle/libs.versions.toml` history
- existing workflow/release behavior
- ZIP file (untouched)

**Delete later (only after verified replacement):** legacy `app/src/main/java/.../MainActivity.java` and 0-byte `mipmap-mdpi/ic_launcher.png` once Compose/Kotlin launcher is verified.

## 10) Risks and rollback

- **Risk:** pending Compose/Hilt/Room/AGP/Kotlin versions may not resolve on CI. *Mitigation:* validate versions incrementally; keep Groovy build as rollback.
- **Risk:** JitPack liquid-glass dependency unavailable/incompatible. *Mitigation:* isolate behind a small UI wrapper; fallback to Material3 surface styling.
- **Risk:** architecture rewrite breaks CI. *Mitigation:* branch + CI per phase; no master overwrite.
- **Risk:** ZIP MVP logic tempts unsafe shortcuts (plaintext storage, no auth). *Mitigation:* do not port storage/auth model; port only UX/content.
- **Rollback:** `git revert` phase commits on branch; keep `master` at `98a3474` until verified.

## 11) Audit conclusion / next action

- ZIP inspected completely: **VERIFIED**.
- Repo inspected: **VERIFIED**.
- ZIP contains a useful offline Java MVP prototype, **NOT** the required complete Kotlin/Compose/secure/synced application.
- No existing working feature should be replaced blindly. The repo's CI/release workflow and wrapper are already working; the ZIP's workflow/.gitignore would regress them.
- **Next action (Phase 1 only):** set up validated Kotlin + Jetpack Compose + Material 3 foundation on this branch, keeping CI green and preserving rollback path. No feature-milestone claims until built/tested.
