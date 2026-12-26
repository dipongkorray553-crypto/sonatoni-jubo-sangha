# MEMBER_AUTH_FLOW_QA.md

## Static verified
- Member login route: `Routes.MEMBER_LOGIN`
- Member registration route: `Routes.MEMBER_REGISTER`
- Login and registration navigation is wired in `AppRoot.kt`.
- Back navigation callbacks exist.
- Password visibility controls exist.
- Required-field, password-length and confirmation validation exist.
- Screens explicitly state backend dependency.

## Runtime NOT RUN
- Compose rendering.
- Keyboard behavior.
- Login navigation state.
- Registration validation interaction.
- Password visibility interaction.
- Font scaling and small-screen wrapping.

## Authentication status
UI_ONLY / BLOCKED. No real account or session is created.
