# Member App Feature Matrix — Sonatoni Youth Association

**Branch:** `work/manual-ui-development`  
**Audit Commit:** `371e54c`  
**Date:** 2026-12-26

Status Legend:
- **Implemented and verified** — Complete UI & logic, tested in CI.
- **Partially implemented** — Exists with meaningful UI/validation, needs UX polish, localization, or persistence.
- **UI only** — Screen exists visually with no real data layer or action persistence.
- **Backend required** — UI boundary/state exists or is planned; cannot function without a real server/API.
- **Not implemented** — Stub (≤12 lines) or missing screen.
- **Blocked** — Cannot proceed without external input/resource.

---

## Member-Facing Modules (In Scope)

| # | Module | Current File(s) | Current Status | Key Gaps Found in Audit | Target Phase |
| --- | --- | --- | --- | --- | --- |
| 5.1 | Welcome, Onboarding & Public Experience | `MainActivity.kt`, `ic_sonatoni_splash.xml`, `HomeScreen.kt` | Partially implemented | Android 12+ splash exists, but no concise public welcome/mission intro or clean framed `sonatoni_splash_poster.png` onboarding experience. | C3 |
| 5.2 | Member Authentication (Login / Register / Forgot Password) | `feature/auth/AuthScreens.kt`, `core/auth/AuthContract.kt` | Backend required | Login & Register forms exist with basic validation and `BackendRequired` feedback. Missing: Forgot Password flow, session persistence boundary, polished visual design, consistent error/info styling (line 88 always uses `error` color). | C7 |
| 5.3 | Premium Member Home | `feature/home/HomeScreen.kt`, `HomeUiState.kt`, `HomeViewModel.kt` | Partially implemented | Zero-demo-data contract respected, but: nested `Scaffold`, unclipped artifacted emblem, 44dp touch targets, crowded 4-icon TopAppBar, links to out-of-scope `APPLICATION_APPROVAL`, no offline/online indicator clarity. | C3 |
| 5.4 | Member Profile | `feature/profile/ProfileScreen.kt` | Not implemented | 12-line stub only. Missing: member info slots, honest unavailable states, privacy/visibility info, logout state, links to membership card & settings. | C4 |
| 5.5 | Digital Membership Card | None | Not implemented | No digital membership card screen or tab exists. Needs branded burgundy-and-gold card with honest unavailable fields and **no fake QR code**. | C4 |
| 5.6 | Member Directory & Details | `feature/members/MembersScreen.kt`, `MemberDetailsScreen.kt` | Partially implemented / UI only | Directory (296 lines) exists with honest backend-required state; `MemberDetailsScreen` is a 12-line stub. Needs privacy-respecting empty/search/detail polish. | C4 |
| 5.7 | Notices & Announcements | `feature/notices/NoticesScreen.kt` | UI only / Backend required | 343-line screen exists. Needs design system alignment, search/priority filter polish, and honest offline/backend-required presentation. | C5 |
| 5.8 | Events & Programs | `feature/events/EventsScreen.kt`, `EventDetailsScreen.kt` | UI only / Backend required | Both screens exist (153 & 160 lines). Should be unified under **Activities** navigation tab alongside Meetings, with consistent upcoming/past/gallery states. | C5 |
| 5.9 | Meetings | `feature/meetings/MeetingsScreen.kt` | UI only / Backend required | 157-line screen exists. Should link cleanly from **Activities** tab with agenda/location/document honest states. | C5 |
| 5.10 | Donations & Contributions | `feature/donations/DonationsScreen.kt` (192 ln, orphaned!), `feature/finance/DonationsScreen.kt` (12 ln, wired stub!), `feature/finance/FinanceScreen.kt` (517 ln), `IncomeExpenseScreen.kt`, `ReceiptScreen.kt`, `ReportsScreen.kt` | Partially implemented (miswired) | `AppRoot.kt` routes `DONATIONS` to the **12-line stub** instead of the 192-line screen! Receipts/Reports/IncomeExpense are stubs. Must keep honest "online payment not yet available" state with no fake transactions or receipts. | C6 |
| 5.11 | Organization Information (About, Mission, Vision, Contact) | `feature/profile/PublicProfileScreen.kt` | Partially implemented | Only 26 lines. Needs rich editorial presentation of identity, mission, vision, activities, member responsibilities, and public contact placeholders. | C6 |
| 5.12 | Gallery & Media | `feature/gallery/GalleryScreen.kt` | Not implemented | 12-line stub only. Needs clean media gallery structure, category filter, and honest backend-required empty state. | C6 |
| 5.13 | Member Notifications | `feature/notifications/NotificationsScreen.kt` | Not implemented | 12-line stub only. Needs notification feed layout, category indicators, preferences link, and honest backend-required state. | C6 |
| 5.14 | Settings & Support | `feature/settings/SettingsScreen.kt` | Partially implemented | 59 lines with in-memory theme/language switches (not persisted!). Missing: explicit Bengali/English segmented toggle, notification preferences info, privacy info, help/support, contact org, logout section, persisted prefs. | C2 / C6 |
| — | Localization (Bengali + English) | `res/values/strings.xml`, `res/values-bn/strings.xml`, inline `if (isBn)` | Partially implemented | Only 15 strings in XML; most labels hardcoded inline; several `contentDescription` attributes hardcoded in English only. | C1–C7 |
| — | Online / Offline State Architecture | `core/data/DataAvailability.kt`, `core/ui/DataState.kt` | Backend required | Seal interface exists, but no local preference persistence, no connectivity status awareness, and no repository contracts. | C2 / D |

---

## Out-of-Scope Modules (Do Not Expose to Ordinary Members)

| Module | Current File(s) | Current Status | Action Plan |
| --- | --- | --- | --- |
| Admin Dashboard | `feature/admin/AdminDashboardScreen.kt` (12 ln), `Routes.ADMIN` | Stub / Out of scope | Do not expose in member navigation; remove HomeScreen dead-end references. Keep architecture extensible for a separate admin app/module later. |
| Application Approval | `feature/applications/ApplicationApprovalScreen.kt` (12 ln), `Routes.APPLICATION_APPROVAL` | Stub / Out of scope | Unlink from `HomeScreen` stats tile; do not expose administrative approval UI to ordinary members. |
| Admin Login | `AdminLoginScreen` in `feature/auth/AuthScreens.kt`, `Routes.ADMIN_LOGIN` | Out of scope | Do not link from member UI. Preserve contract boundaries without exposing admin operations. |
| Admin Theme | `SonatoniAdminTheme` in `Theme.kt` | Unused in member flow | Preserve or isolate without applying to member-facing screens. |
