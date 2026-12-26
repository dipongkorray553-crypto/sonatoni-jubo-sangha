# ADMIN_AUTH_FLOW_QA.md

## Static verified
- Admin login route: `Routes.ADMIN_LOGIN`
- Admin login UI is present.
- `Routes.ADMIN` and `Routes.APPLICATION_APPROVAL` both route to `UnauthorizedAdminScreen`.
- No local role flag grants Admin access.
- No fake authenticated session is created.

## Runtime NOT RUN
- Admin login rendering.
- Logout/session expiry UI.
- Unauthorized route navigation.
- Back navigation after denial.

## Status
UI-only login with protected route denial. Real authorization remains BLOCKED without server-verified authentication and role policy.
