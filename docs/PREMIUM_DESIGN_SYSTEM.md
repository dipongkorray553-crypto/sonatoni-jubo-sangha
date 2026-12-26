# Sonatoni Youth Association — Premium Design System

**Design Direction:** Premium Modern + Hindu Cultural Heritage + Contemporary Android (Material 3)  
**Target Platform:** Modern Android phones (Android 8.0–16, API 26–36)  
**Languages:** Bengali (Primary) & English (Secondary)

---

## 1. Color System & Contrast Validation

Grounded in the approved brand direction (Royal Burgundy, Champagne Gold, Warm Ivory, Subtle Saffron, Deep Obsidian), tuned for WCAG AA contrast (≥ 4.5:1 normal text, ≥ 3:1 large text/icons).

### Light Theme — Warm Ivory Heritage

| Role | Token Name | Hex | Usage | Contrast Pair |
| --- | --- | --- | --- | --- |
| Primary | `RoyalBurgundy` | `#641D35` | Primary buttons, active tab, hero header, key accents | `#FFFFFF` on `#641D35` ≈ **10.7:1** (AAA) |
| Primary Dark | `DeepBurgundy` | `#3D1023` | Deep hero surfaces, card emphasis, splash frame | `#FAF6EE` on `#3D1023` ≈ **14.3:1** (AAA) |
| Primary Container | `RoseParchment` | `#F3DFE5` | Active tab indicator, tonal badges | `#3D1023` on `#F3DFE5` ≈ **11.5:1** (AAA) |
| Secondary | `MutedSaffron` | `#A95422` | Cultural/event accents, subtle callouts | `#FFFFFF` on `#A95422` ≈ **5.1:1** (AA) |
| Tertiary / Accent | `RoyalGold` | `#C9A45C` | Borders, hairlines, cultural motifs, card trims | Use `#3D2B0B` text on gold (**7.2:1**) |
| Tertiary Container | `ChampagneSoft` | `#E7D5AD` | Soft highlights, status chips, emblem halo | `#3B290A` on `#E7D5AD` ≈ **9.6:1** (AAA) |
| Background | `WarmIvory` | `#FAF6EE` | App canvas (warm editorial paper feel) | `#23151B` on `#FAF6EE` ≈ **15.8:1** (AAA) |
| Surface | `IvorySurface` | `#FFFCF7` | Cards, bottom bar, dialogs | `#23151B` on `#FFFCF7` ≈ **16.5:1** (AAA) |
| Surface Variant | `SandTint` | `#EFE7DA` | Input fills, recessed containers, chip bg | `#5E4D53` on `#EFE7DA` ≈ **6.1:1** (AA+) |
| On Background / Surface | `InkEspresso` | `#23151B` | Primary headlines and body text | — |
| On Surface Variant | `WarmSlate` | `#5E4D53` | Captions, metadata, helper text | — |
| Outline | `HairlineSand` | `#DDD0BE` | Dividers, delicate card borders | — |

### Dark Theme — Obsidian & Burgundy

| Role | Token Name | Hex | Usage | Contrast Pair |
| --- | --- | --- | --- | --- |
| Primary | `ChampagneGold` | `#E7D5AD` | Primary actions, active nav item, highlights | `#171216` on `#E7D5AD` ≈ **12.7:1** (AAA) |
| Primary Container | `BurgundyElevated` | `#4E1B2F` | Hero/selected surfaces | `#FAF6EE` on `#4E1B2F` ≈ **11.5:1** (AAA) |
| Secondary | `SaffronGlow` | `#E29A67` | Subtle activity/cultural accents | `#171216` on `#E29A67` ≈ **8.3:1** (AAA) |
| Tertiary | `RoyalGold` | `#C9A45C` | Metallic trims, hairline dividers | `#171216` on `#C9A45C` ≈ **7.8:1** (AAA) |
| Background | `ObsidianCanvas` | `#171216` | Main dark background | `#F6EFE4` on `#171216` ≈ **16.4:1** (AAA) |
| Surface | `ObsidianPlum` | `#22191E` | Cards, bottom bar, sheets | `#F6EFE4` on `#22191E` ≈ **15.0:1** (AAA) |
| Surface Variant | `PlumElevated` | `#2E2128` | Chips, search inputs, recessed sections | `#C8B9BD` on `#2E2128` ≈ **7.9:1** (AAA) |
| On Background / Surface | `CreamText` | `#F6EFE4` | Primary dark-mode text | — |
| On Surface Variant | `DustySilver` | `#C8B9BD` | Secondary/muted text | — |
| Outline | `GoldHairline` | `#4A3A36` | Subtle borders and separators | — |

### Semantic Status Colors
- **Success:** `#2A7456` (light) / `#7AD0AA` (dark)
- **Warning:** `#A66A14` (light) / `#F0BA63` (dark)
- **Error:** `#A93232` (light) / `#FFB4AB` (dark)
- **Info:** `#2C5F7D` (light) / `#93C6E4` (dark)

> **Rule:** Never use shiny yellow-orange gradients for "gold". Use flat `RoyalGold (#C9A45C)` hairlines (0.75–1 dp), `Champagne (#E7D5AD)` fills, and deep burgundy contrast.

---

## 2. Typography Rules (Bengali + English)

- **Primary Bengali Font:** `NotoSansBengali` (`R.font.noto_sans_bengali`)
- **English Editorial Font:** `Manrope` (`R.font.manrope`) for Latin-only labels/numerals or English mode; falls back cleanly to `NotoSansBengali` whenever Bengali characters appear.
- **No negative letter-spacing on Bengali text!** Bengali vowel signs (কার) and conjuncts (যুক্তাক্ষর) clip or crowd with negative tracking. Set `letterSpacing = 0.sp` on Bengali styles.
- **Generous line-height:** Minimum `1.45×` to `1.55×` font size on body text and `1.32×` to `1.40×` on titles/headings so ascending/descending Bengali matras (`ী`, `ু`, `ূ`, `ৃ`, `ঁ`) never clip.
- **Scale:**
  - `displayLarge`: 36 sp / 48 sp
  - `displayMedium`: 30 sp / 42 sp
  - `headlineLarge`: 26 sp / 36 sp
  - `headlineMedium`: 22 sp / 32 sp
  - `headlineSmall`: 19 sp / 28 sp
  - `titleLarge`: 18 sp / 26 sp
  - `titleMedium`: 15 sp / 23 sp
  - `titleSmall`: 14 sp / 21 sp
  - `bodyLarge`: 15.5 sp / 25 sp
  - `bodyMedium`: 14 sp / 22 sp
  - `bodySmall`: 12.5 sp / 19 sp
  - `labelLarge`: 14 sp / 20 sp
  - `labelMedium`: 12 sp / 17 sp
  - `labelSmall`: 11 sp / 16 sp

---

## 3. Spacing, Shapes & Elevation

- **Spacing Scale (`BrandSpacing`):** `4 dp`, `8 dp`, `12 dp`, `16 dp`, `20 dp`, `24 dp`, `32 dp`, `48 dp`.
- **Screen Horizontal Padding:** `16 dp` on compact phones (`< 380 dp`), `20 dp` standard.
- **Shape Philosophy (Avoid excessive pill/bubble cards):**
  - Small controls / chips / icon badges: `10–12 dp`
  - Standard content cards & inputs: `16 dp`
  - Featured hero / Digital Membership Card: `20 dp`
  - Bottom navigation bar: full-width grounded surface with top `1 dp` subtle hairline (no floating bubble overlap obscuring content)
  - Emblem frame: `CircleShape` (hides RGB corner artifacts of `sonatoni_main_emblem.png`!)
- **Elevation:** Prefer tonal surface contrast + `1 dp` hairline border over heavy drop shadows. Reserve shadow (`4–8 dp`) only for modal sheets and the Digital Membership Card.
- **Minimum Touch Target:** Strictly `48 × 48 dp` for every interactive icon button, chip, and list action.

---

## 4. Cultural Motifs & Visual Restraint

- **Subtle Heritage Accents:** Thin gold horizontal ornamental divider with a tiny centered diamond/lotus mark (`OrnamentalDivider`), circular framed emblem (`SonatoniEmblem`), quiet deep-burgundy editorial header band.
- **Restraint:** Avoid cluttering every card with borders + shadows + icons + gradients. Let Warm Ivory whitespace carry the layout.

---

## 5. Core Reusable Components

1. `SonatoniEmblem(size, showGoldRing)` — Circular-clipped `sonatoni_main_emblem.png` with subtle `1.06×` scale to cleanly crop out the source PNG's corner artifacts, plus an optional `1.5.dp` Royal Gold ring.
2. `OrnamentalDivider()` — Subtle hairline gold rule with centered diamond motif.
3. `EditorialScreenHeader(eyebrow, title, subtitle)` — Typographic section opener inspired by modern editorial Android apps (JetNews style), no noisy card box.
4. `HonestStatusBanner(title, body, icon, actionLabel, onAction)` — Calm, dignified indicator for `BackendRequired`, `Offline`, or `Cached` states (never alarmist red unless a real error occurred).
5. `DigitalMembershipCardSurface(...)` — Deep Burgundy (`#3D1023` → `#641D35`) horizontal card (`1.586:1` aspect ratio like a real ID card) with subtle gold corner rule, emblem, bilingual org name, member fields (or honest unavailable dash), and honest "Verification pending backend" footer (no fake QR).
6. `MemberSectionListRow(icon, title, subtitle, trailing, onClick)` — Clean editorial row with hairline divider (reduces repetitive card clutter).
7. `BrandEmptyState(icon, title, body, primaryAction)` — Centered, generous whitespace empty state with subtle tonal icon circle.

---

## 6. Motion & Transitions

- Keep motion crisp, calm, and lightweight for lower-end Android devices:
  - Screen/tab switches: subtle `fadeIn(200ms) + fadeOut(160ms)`
  - Expandable sections / filters: `animateContentSize(spring(stiffness = Spring.StiffnessMediumLow))`
  - No heavy continuous shimmer or infinite blur loops.
