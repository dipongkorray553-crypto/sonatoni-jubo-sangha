# Typography System

## Bundled fonts
- **Noto Sans Bengali** (`noto_sans_bengali.ttf`): Bengali-first app typography, logo Bengali wordmark, body copy.
- **Manrope** (`manrope.ttf`): Latin brand wordmark, English labels and editorial/UI accent.
- Fraunces and Space Grotesk are not bundled/used in this implementation; no additional fonts were needed.

## UI roles
- Display: 30–34sp, bold.
- Screen/title: 22–28sp, semi-bold/bold.
- Section title: 16–20sp, semi-bold.
- Body: 14–16sp, regular.
- Labels/navigation: 12–14sp, medium.
- Financial figures: Manrope where an English-only numeric display is appropriate; preserve Bengali fallback in mixed-language UI.

## Rendering
Compose typography keeps Noto Sans Bengali as the default family because many UI strings mix Bengali and Latin. Manrope is bundled for deliberate English wordmarks/labels. SVG logo/splash exports were rendered using the bundled font files and Fontconfig. Android runtime/device glyph shaping was not tested in this environment.
