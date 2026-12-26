# Contributing to Sonatoni Youth Association

Thank you for your interest in improving **Sonatoni Youth Association** (*সোনাতনী যুব সংঘ*).

## Guiding Principles

1. **Honest Data Only:** Never introduce fake member counts, fabricated notices, mock donation figures, or simulated backend success states. Unconnected features must display clear backend-required states.
2. **Product Separation:** This repository focuses on the **Public + Member App**. Admin and admission-approval workflows belong in a separate future Admin application.
3. **Design System Consistency:** Follow [`docs/PREMIUM_DESIGN_SYSTEM.md`](docs/PREMIUM_DESIGN_SYSTEM.md) and reuse `BrandTokens` / `BrandComponents`. Do not introduce competing color systems.
4. **Bilingual & Theme Support:** Ensure user-facing text works cleanly in both **Bengali (`বাংলা`)** and **English**, and respect both Light and Dark themes.
5. **Accessibility & Insets:** Maintain `>= 48dp` minimum touch targets and avoid nested `Scaffold` layouts or duplicate system-bar padding.

## Workflow

1. Create a branch from `work/manual-ui-development`:
   ```bash
   git checkout work/manual-ui-development
   git pull origin work/manual-ui-development
   git checkout -b feat/your-short-description
   ```
2. Keep changes focused and minimal. Do not modify unrelated files or commit generated build outputs (`app/build/`, APKs, caches, local properties).
3. Verify your changes before opening a pull request:
   ```bash
   git diff --check
   ./gradlew testDebugUnitTest --no-daemon
   ./gradlew assembleDebug --no-daemon
   ```
4. Use clear [Conventional Commit](https://www.conventionalcommits.org/) messages (for example: `feat: ...`, `fix: ...`, `docs: ...`, `test: ...`).
5. Open a pull request against `work/manual-ui-development` using the repository PR template.

## Reporting Bugs or Suggesting Features

Please use the GitHub Issue templates in `.github/ISSUE_TEMPLATE/` and include reproduction steps, Android version, device details (if applicable), and screenshots where helpful.
