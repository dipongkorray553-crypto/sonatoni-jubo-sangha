# PHASE_3_0_AUDIT_AND_PLAN.md

**Project:** Sonatoni Youth Association (সোনাতনী যুব সংঘ)  
**Repo:** https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha  
**Branch:** `phase3/full-online-platform` (isolated; created from `phase2/device-qa`)  
**Date:** 2026-12-25  
**Status:** **PARTIAL / PHASE 3.0 COMPLETE (audit + plan only)**

## 0) Safety / preservation (verified)
- `master` preserved (baseline `98a34743958b73a5b8298887a78031f0846c60ec`).
- Phase 1/2 history preserved (branches/commits intact; no force-push/reset).
- Phase 2 UI work preserved on `phase2/premium-ui-ux` (and QA report on `phase2/device-qa`).
- Existing CI workflow, Gradle wrapper, release workflow preserved.
- No backend secrets/credentials added.

## 1) Repository & architecture audit (actual)

### Current app state
- Single Android app module: `:app` (`app/build.gradle.kts`), applicationId `com.sonatoni.jubosangha`, namespace same.
- Stack: Kotlin 2.0.21, AGP 8.13.2, Gradle 8.14.4, Compose BOM 2024.12.01, Material 3, Navigation Compose, Coroutines/Flow, JUnit.
- UI: premium Compose screens + navigation for 20 destinations (Phase 2) but backed by **local preview data only** (`data/preview/PreviewData.kt`).
- No real backend/auth/storage/push/sync.
- No Room/DataStore/Retrofit/Hilt configured in active build (only referenced in preserved pending config/libs history).
- Tests: JVM unit tests only (`HomeViewModelTest`, `PreviewDataTest`).

### CI/build
- GitHub Actions workflow builds/tests debug APK on x86_64 Ubuntu and publishes release asset (verified in prior phases).
- Local ARM64 device build has known AAPT2 x86_64 incompatibility; CI x86_64 is the reliable build path.
- Current workflow builds only `:app` single APK.

### Gaps vs requested target
- Not implemented: two separate apps (`com.sonatoni.member`, `com.sonatoni.admin`), real auth, real DB, cloud image storage, push notifications, RBAC server-side, real CRUD, sync, financial ledger safety, audit logs, admin provisioning, exports, backend deployment.
- Current package is `com.sonatoni.jubosangha` (must not break history; migration needs strategy).

## 2) Logo task (BLOCKED / NOT ACTIONABLE)
- The logo-edit request contains placeholders and references an image (`78680.png`) that is not present in the workspace and cannot be read by this model.
- **I cannot edit the logo.** Required to proceed: provide the actual logo image file path in workspace + exact final Bengali text, exact English ribbon text, exact slogan text (no placeholders). I will not invent/translate/modify words.

## 3) Backend architecture decision (proposed, not deployed)

**Recommended single backend: Supabase (PostgreSQL + Auth + Storage + RLS + Edge Functions) + FCM for push.**

Why:
- PostgreSQL fits relational org data (members, roles, events, attendance, donations, transactions, audit logs) with constraints/indexes/transactions.
- Supabase Auth supports email/phone auth; Postgres RLS enables server-side RBAC/row policies (critical requirement).
- Supabase Storage handles profile/gallery images with bucket policies.
- Works well with Kotlin/Retrofit/Ktor or Supabase Kotlin SDK; can keep secrets out of APK (anon key only; service role never in app).
- FCM handles Android push; can be triggered via Edge Function/webhook.
- Avoids mixing Firebase+Supabase as competing primary backends (use Firebase only for FCM if needed).

**Not selected as primary:** Firebase-only (weaker relational modeling for financial/audit/reporting needs), custom server (higher ops burden than needed now).

**Blocked until provided by owner:** Supabase project URL/anon key, FCM project config (`google-services.json` per app) or equivalent, admin bootstrap policy, storage bucket names/policies, and decision on auth method (phone OTP/email/password). No secrets will be hardcoded.

## 4) Target architecture (incremental, reuse existing)

### Modules (target)
- `:member-app` (`com.sonatoni.member`) - Member Android app
- `:admin-app` (`com.sonatoni.admin`) - Admin Android app
- `:core:designsystem` - shared theme/components
- `:core:common` - shared models/util/result
- `:core:domain` - use cases/entities/interfaces
- `:core:data` - repositories, mappers, sync
- `:core:network` - API client/DTOs (Supabase REST/RPC/SDK)
- `:core:database` - Room cache/offline
- `:core:auth` - auth/session/role

Migration strategy: keep existing `:app` temporarily as reference/build baseline while extracting shared code; switch CI to build both new apps; remove/retire `:app` only after both apps build and pass tests.

## 5) Data model (planned)

Tables/entities: `users`, `member_profiles`, `admin_users`, `roles`, `permissions`, `role_permissions`, `membership_requests`, `notices`, `events`, `event_participants`, `meetings`, `attendance`, `donations`, `transactions`, `financial_categories`, `gallery`, `notifications`, `audit_logs`, `organization_settings` (+ storage objects metadata). 
Rules: UUID PKs, FKs, unique member_id/phone/email, timestamps, soft-delete/status fields, audit rows for sensitive actions, transaction-safe financial writes (DB constraints/RPC), RLS per role/ownership.

## 6) Sequential execution plan

- **Phase 3.0 (this):** audit + plan. **DONE (doc only).**
- **Phase 3.1:** backend foundation (schema/migrations/RLS/storage buckets/auth config) — BLOCKED without backend project/credentials.
- **Phase 3.2:** multi-module split + two app IDs/build variants/CI matrix.
- **Phase 3.3:** member registration/profile/photo/member directory (real backend).
- **Phase 3.4:** admin management flows.
- **Phase 3.5:** finance/reports/audit logs.
- **Phase 3.6:** premium UI/UX for both apps.
- **Phase 3.7:** sync/push/offline/cache.
- **Phase 3.8:** tests/security.
- **Phase 3.9:** CI release for both APKs + checksums + device verification.

## 7) Honest blockers (current)
- No Supabase/Firebase/backend credentials or project access in environment.
- No FCM `google-services.json` / push config.
- No real device install automation (ADB unavailable; local pm install blocked by SELinux on this device).
- No logo source image + final text values provided.
- Full "two production apps + real online backend + complete functionality" cannot be truthfully marked complete in this session.

## 8) Next safe action (after approval)
Start Phase 3.2/3.1 prep that is possible without secrets: create multi-module skeleton (`member-app`, `admin-app`, shared core modules), preserve `:app`, wire CI to build both APKs, and add backend interface/config placeholders (no secrets). Actual backend enablement requires credentials/config.
