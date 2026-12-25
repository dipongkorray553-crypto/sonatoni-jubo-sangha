# Official Brand Asset Inventory

## Logo package — `logo/`
- `primary-organization-logo.svg`: editable primary vertical logo with exact Bengali/English names and motto; transparent canvas.
- `primary-transparent.png`: 1024px transparent full-color export.
- `primary-organization-logo-{128,256,512,1024}.png`: transparent export sizes (height follows 5:4 artwork ratio).
- `primary-organization-logo-dark.svg` + matching PNGs: light foreground treatment for dark surfaces.
- `primary-organization-logo-monochrome.svg` + PNGs: single-ink version, transparent negative space.
- `primary-organization-logo-light-background.svg` + 256/512/1024 PNGs: ivory-backed use.
- `primary-organization-logo-dark-background.svg` + 256/512/1024 PNGs: obsidian-backed use.
- `secondary-minimal-symbol.svg` + 64/128/256/512/1024 PNGs: text-free compact brand symbol.
- `secondary-minimal-symbol-dark.svg` + PNGs: light mark treatment for dark contexts.
- `circular-emblem.svg` + PNG: standalone circular identity.
- `horizontal-lockup.svg` + PNG: horizontal name/motto lockup.

## Member package — `member/`
- `launcher.svg`, launcher PNG sizes 128/256/512/1024, plus Android density raster exports under `android/member/res/mipmap-*`.
- `brand-symbol.svg`, transparent PNG, and reversed white/gold SVG/PNG for dark hero backgrounds.
- `login-branding.svg/png` and `splash-preview.svg` with 540×960 and 1080×1920 PNGs.

## Admin package — `admin/`
- Obsidian/gold launcher SVG and PNG sizes 128/256/512/1024, Android density PNGs and adaptive-icon source XML.
- `brand-symbol.svg/png` and `admin-login-branding.svg/png`.
- Dark splash SVG and 540×960 / 1080×1920 PNG previews.

## Android integration — `android/`
- Member adaptive-icon foreground, monochrome foreground, adaptive-icon XML, and density raster resources mirrored from the actual app resources.
- Admin adaptive-icon XML, foreground/monochrome vector sources, background color, and density exports are prepared as assets only; no separate Admin module/package was added.

## Fonts and previews
- Noto Sans Bengali and Manrope are copied to `design/brand/fonts/` from existing app resources.
- `previews/brand-family-overview.png` is an asset composition preview, not a screenshot of a running Android app.

## Preservation
- The original Phase 2.9 concept files remain under `design/brand/logo/concept_a/` and `concept_b/` unchanged.
- Phase-1 launcher vector is preserved at `legacy/ic_launcher-phase1.xml`.
- The tracked zero-byte mdpi launcher placeholder was replaced after confirming it was empty; the new file is a valid density asset.
