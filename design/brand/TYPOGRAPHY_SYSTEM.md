# TYPOGRAPHY_SYSTEM.md

## Fonts
- Bengali: Noto Sans Bengali (`noto_sans_bengali.ttf`) — exact official Bengali name and app copy.
- English UI/display: Manrope (`manrope.ttf`) — labels, navigation, titles and numbers.
- Optional English display: Fraunces — editorial/display only; no reference file is bundled in this phase.
- Optional technical display: Space Grotesk — not bundled in this phase.

## Roles
- Display: 34–42 px, Noto Sans Bengali/Manrope, bold.
- Page title: 24–28 px, semi-bold.
- Section heading: 18–20 px, semi-bold.
- Body: 14–16 px, regular/medium.
- Labels: 12–14 px, medium.
- Numbers/financial figures: Manrope/tabular style where supported.
- Buttons/navigation: 14 px, medium/semi-bold.

## Bengali validation
- Font file exists and is referenced by Android resources in `app/src/main/res/font/`.
- SVG exports resolve `Noto Sans Bengali` and were rendered successfully using Fontconfig.
- Device/runtime visual confirmation remains pending (no real-device ADB QA).
