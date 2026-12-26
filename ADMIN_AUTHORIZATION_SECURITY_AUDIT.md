# ADMIN_AUTHORIZATION_SECURITY_AUDIT.md

## Security status: BLOCKED

Admin authentication and authorization are not complete. No UI-only local boolean is accepted as security.

## Current boundary
- `Routes.ADMIN` renders `UnauthorizedAdminScreen`.
- `Routes.APPLICATION_APPROVAL` renders `UnauthorizedAdminScreen`.
- Admin login UI is a backend-required form only.
- Administrative source screens remain in the codebase but are not rendered by protected routes.

## Server-side requirement
The future backend must:
1. Authenticate the actual identity.
2. Return or verify a server-issued session.
3. Verify roles/permissions for every privileged operation.
4. Reject stale/expired sessions.
5. Enforce authorization independently of Android UI or local flags.

## Not verified
- Authenticated admin session.
- Role claim validity.
- Privilege escalation protection.
- Server-side authorization.
- Session expiration.

## Critical limitation
This app remains vulnerable from a security perspective if privileged operations are exposed through another screen or backend because no backend exists and no real authorization policy is enforced. The UI boundary is only an availability guard, not security.
