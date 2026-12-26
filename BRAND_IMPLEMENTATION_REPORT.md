# Sonatoni Youth Association — Official Brand Implementation Report

**Status:** **PARTIAL** — deliverables and CI build verified; Android runtime/device visual validation is still required.
**Working branch:** `phase2/brand-implementation`
**Base commit:** `2a3e443c8a0e9b6c9e53622351b6d9db4f908235` (Phase 2.9 brand assets)
**Code commit built in CI:** `55b124b4c8f6ddfc9f9d8a534807363d2f78adbb`
**Report commit:** separate documentation-only commit following the CI-verified code commit.

## 1) Identity consolidated

The new explicit direction authorized consolidating the visual references into a consistent identity. The selected family uses:
- **Primary logo:** premium burgundy circular cultural emblem with a restrained temple/arch, three community figures and an open-book/lotus motif.
- **Secondary/app symbol:** simplified geometric arch + three figures + open-book/lotus, designed to hold at small sizes.
- **Member:** warm ivory, royal burgundy, champagne/antique gold, terracotta accent.
- **Admin companion:** obsidian/deep burgundy surfaces, gold-first mark, ivory text and restrained burgundy accents.
- Exact wordmark copy in actual font-rendered vector text: `সোনাতনী যুব সংঘ`, `SONATONI YOUTH ASSOCIATION`, `UNITY • SERVICE • CULTURE`.

The earlier Phase 2.9 Concept A/B assets and commit are preserved. New files in `design/brand/official/` form the consolidated official family. No uploaded reference file was modified.

### Reference availability disclosure
The request names seven visual reference types, but the image attachments were represented as removed placeholders in the session and no individual reference image files were found in the local upload directory (only the earlier source ZIP was present). Accordingly, this implementation uses the written design directions and reference names; it does **not** claim a full visual analysis of all original images. Re-attach the source images if exact reference-by-reference comparison or refinement is required.

## 2) Deliverables

- Production SVGs: primary logo, dark treatment, monochrome treatment, light/dark-background compositions, circular emblem, horizontal lockup, secondary symbol, Member/Admin brand symbols and splash/login brand artwork.
- PNG transparent logo and sized exports (logo 128/256/512/1024; compact symbol 64/128/256/512/1024).
- Member launcher artwork with square PNG exports, density assets, adaptive icon source, monochrome launcher icon, splash preview and login branding.
- Admin obsidian/gold launcher, adaptive icon source, density assets, splash preview and login branding.
- Official color, typography, guidelines, asset inventory and Android integration documents.
- Existing Noto Sans Bengali and Manrope font assets reused; no new font dependency.

Full inventory: `design/brand/official/ASSET_INVENTORY.md` and `design/brand/official/ASSET_LIST.tsv`.

## 3) Android integration performed

- Preserved the only existing app module `:app` and package ID `com.sonatoni.jubosangha`.
- Added Android adaptive Member icon (API 26+) with ivory background, vector foreground and themed monochrome mark; added mdpi, hdpi, xhdpi, xxhdpi and xxxhdpi fallback raster icons.
- Updated manifest to use the adaptive mipmap resource.
- Added AndroidX Core SplashScreen integration, splash starting theme and vector emblem. `MainActivity` installs the splash screen before `super.onCreate()` and retains edge-to-edge behavior. No timed delay was added.
- Replaced the zero-byte mdpi icon after confirming it was empty. Preserved its original phase-1 vector source in `design/brand/official/legacy/`.
- Applied the official brand palette to Compose light/dark schemes, prepared `SonatoniAdminTheme`, added reusable spacing/radius/elevation/touch-target tokens, and used the brand symbol in the shared HeroBanner.
- Updated application label and visible English organization copy to the supplied official English name.
- Did not create a second Android module/APK, backend, authentication, or business feature.

## 4) Files / scope summary

Changed app/config files include: `app/build.gradle.kts`, `gradle/libs.versions.toml`, `app/src/main/AndroidManifest.xml`, `MainActivity.kt`, design-system color/theme/token/identity sources, shared `Components.kt`, official-name display defaults, official brand strings/themes, new adaptive/splash/icon/logo resources, and the HomeViewModel test. Added `BrandIdentityTest.kt` and `BRAND_ANDROID_INTEGRATION_REPORT.md`.

Added brand files are under `design/brand/official/`; existing `design/brand/logo/concept_a/`, `concept_b/`, and phase-history reports were not deleted or rewritten.

## 5) Validation evidence

- SVG sources: 18 source SVGs rendered successfully through `rsvg-convert` with the bundled fonts.
- XML/SVG well-formedness: 16 resource/vector/SVG XML files parsed successfully in the validation pass; Android resource compilation additionally passed in CI.
- Image dimensions checked: primary logo PNG `1024×1280`; brand-family overview `1800×1260`; launcher fallbacks are exact Android density dimensions.
- Former zero-byte `mipmap-mdpi/ic_launcher.png` now has a verified nonzero 48×48 PNG.
- Exact Bengali and English copy is present as Unicode/vector text and centralized in `BrandIdentity` constants; unit tests assert official names/motto and brand color values.
- GitHub Actions verified `testDebugUnitTest` and `assembleDebug` success. Full evidence is in `BRAND_BUILD_VERIFICATION_REPORT.md`.
- Downloadable APK: https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases/download/debug-55b124b/app-debug.apk
- APK SHA-256: `046b38822b3d023b0ddc278b26b1d149ef3126ea819816d5500ef8083e8b499b`.

## 6) Not claimed / remaining limitations

- Moto G96 install/launch, actual adaptive icon mask/shape, Android system splash appearance, light/dark screenshot, and Bengali clipping/glyph shaping: **NOT TESTED** on-device.
- Admin assets/theme are companion branding assets only. There is no separate Admin app/module or login screen in this single-app project.
- The Admin adaptive icon source was prepared but is not built/installed by the current `:app` module.
- No actual application screenshots were captured; `brand-family-overview.png` is a composed asset preview, not a runtime screenshot.
- The uploaded files for all seven named visual references were not available individually in the local upload directory, as disclosed above.

## 7) Git safety

- Work is on isolated `phase2/brand-implementation` based on Phase 2.9.
- `master` was not modified; Phase 1/2/2.9 commits remain in history.
- No reset, force-push, branch overwrite, unrelated backend or separate APK work was performed.
