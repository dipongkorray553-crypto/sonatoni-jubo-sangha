# PHASE_2_10_SCREEN_INVENTORY.md

## Scope and method
Static source inventory from `app/src/main/kotlin/com/sonatoni/jubosangha/core/navigation/AppRoot.kt`, `AppRoutes.kt`, and `feature/**/*.kt`. No device runtime screenshots were available.

| Screen | Class | Source | Route | Status | QA | Evidence |
|---|---|---|---|---|---|---|
| Home dashboard | Member | `feature/home/HomeScreen.kt` | `home` | Implemented preview UI | PARTIAL | Source and AppRoot; no Compose/device runtime evidence |
| Public organization profile | Member | `feature/profile/PublicProfileScreen.kt` | `public_profile` | Implemented preview UI | PARTIAL | Source and branding assets |
| Member directory | Member | `feature/members/MembersScreen.kt` | `members` | Implemented local search/filter | PARTIAL | JVM preview tests; no instrumentation |
| Member details | Member | `feature/members/MemberDetailsScreen.kt` | `member_details/{id}` | Implemented preview lookup | PARTIAL | Invalid ID is handled by empty state |
| Membership application | Member | `feature/applications/MembershipApplicationScreen.kt` | `membership_application` | Local validation only | UI_ONLY | Submission text explicitly says backend required |
| Membership application approval | Admin | `feature/applications/ApplicationApprovalScreen.kt` | `application_approval` | Local preview decisions | UI_ONLY | No persistence/auth |
| Committee management | Admin/Member content | `feature/committee/CommitteeScreen.kt` | `committee` | Preview UI | UI_ONLY | Local preview data |
| Notices | Member/Admin | `feature/notices/NoticesScreen.kt` | `notices` | Search/filter preview | PARTIAL | Empty state implemented |
| Events | Member/Admin | `feature/events/EventsScreen.kt` | `events` | Filter/list preview | PARTIAL | Status filter; no backend |
| Event details | Member | `feature/events/EventDetailsScreen.kt` | `event_details/{id}` | Local register state | UI_ONLY | No persisted registration |
| Meetings and attendance | Member/Admin | `feature/meetings/MeetingsScreen.kt` | `meetings` | Local mark state | UI_ONLY | No backend attendance |
| Donations | Admin/Member | `feature/finance/DonationsScreen.kt` | `donations` | Preview summary | UI_ONLY | Explicit preview badge |
| Income/expense | Admin/Member | `feature/finance/IncomeExpenseScreen.kt` | `income_expense` | Preview filter/list | UI_ONLY | No transactions |
| Receipt | Member/Admin | `feature/finance/ReceiptScreen.kt` | `receipt` | Preview only | UI_ONLY | Sample receipt |
| Financial analytics/report | Admin/Member | `feature/finance/ReportsScreen.kt` | `reports` | Preview charts | UI_ONLY | No real analytics |
| Gallery | Member/Admin | `feature/gallery/GalleryScreen.kt` | `gallery` | Preview media | UI_ONLY | Local sample assets/data |
| Notifications | Member/Admin | `feature/notifications/NotificationsScreen.kt` | `notifications` | Preview list | UI_ONLY | No notification service |
| User profile | Member/Admin | `feature/profile/ProfileScreen.kt` | `profile` | Hardcoded preview profile | UI_ONLY | Hardcodes Admin User (finding) |
| Admin dashboard | Admin | `feature/admin/AdminDashboardScreen.kt` | `admin` | Preview dashboard | UI_ONLY | No authorization boundary |
| Settings | Shared | `feature/settings/SettingsScreen.kt` | `settings` | Working local theme/language state | WORKING | ViewModel state and unit tests |
| Finance module | Shared | `feature/finance/FinanceScreen.kt` | `finance` | Preview summary and links | UI_ONLY | Explicit preview data |
| More/module directory | Shared | `feature/more/MoreScreen.kt` | `more` | Module links | PARTIAL | Links to all routes |

## Missing/not invented
- No login or registration route/screen was found.
- No real splash/onboarding/member registration implementation exists beyond branded splash and application form preview.
- No Compose UI test source directory exists.
- No deep links are declared.
- No runtime authentication or role boundary exists.
