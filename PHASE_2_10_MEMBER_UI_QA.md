# PHASE_2_10_MEMBER_UI_QA.md

## Scope
Static QA of Member-classified routes and shared preview UI. No device/runtime screenshots.

## Verified source behavior
- Home dashboard, public profile, member directory/details, application preview, notices, events, meetings, gallery, notifications, settings, and profile routes exist.
- Bengali/English text switches are centralized in screen-level `isBn` values.
- Noto Sans Bengali and Manrope fonts are bundled.
- Empty states exist for missing/filtered preview records.
- Back navigation callbacks exist on secondary screens.
- Preview data is visually labeled in most screens.

## Findings
- No login/registration/auth entry screen exists.
- Member profile hardcodes an Admin User in `ProfileScreen.kt`; this is inaccurate for a general Member profile.
- Membership application clearly marks preview/local validation only.
- Event registration and attendance are local mutable Compose state, not backend operations.
- Hardcoded preview totals remain visible but correctly labeled.
- Touch targets are not guaranteed by source inspection; runtime/accessibility scanning is not available.

## Status
- Implemented preview UI: PARTIAL
- Real Member navigation: NOT RUN
- Bengali runtime rendering: NOT RUN
- Responsive/device QA: BLOCKED
