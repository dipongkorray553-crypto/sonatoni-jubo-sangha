<div align="center">

<img src="design/brand/previews/sonatoni_banner_bengali_english.png" alt="Sonatoni Youth Association — সোনাতনী যুব সংঘ" width="100%" />

<br/>

# Sonatoni Youth Association · সোনাতনী যুব সংঘ

**Premium Public & Member Android Application**  
*Unity · Service · Culture — ঐক্য · সেবা · সংস্কৃতি*

<p>
  <a href="https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/workflows/android-build.yml">
    <img src="https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/workflows/android-build.yml/badge.svg" alt="Android Debug Build CI" />
  </a>
  <img src="https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin 2.0.21" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-BOM%202024.12.01-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose BOM 2024.12.01" />
  <img src="https://img.shields.io/badge/Material%203-Heritage%20Theme-641D35?style=flat-square" alt="Material 3 Heritage Theme" />
  <img src="https://img.shields.io/badge/Android-API%2026--35-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android API 26 to 35" />
  <img src="https://img.shields.io/badge/Languages-বাংলা%20%7C%20English-C9A45C?style=flat-square" alt="Bilingual Bengali and English" />
</p>

<p>
  <a href="#overview">Overview</a> •
  <a href="#visual-identity">Visual Identity</a> •
  <a href="#architecture--navigation">Architecture</a> •
  <a href="#build--verification">Build</a> •
  <a href="#roadmap">Roadmap</a> •
  <a href="#বাংলা-পরিচিতি">বাংলা পরিচিতি</a>
</p>

</div>

---

> **Development Branch Notice:** Active Android application development lives on [`work/manual-ui-development`](https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/tree/work/manual-ui-development). The `master` branch is intentionally preserved for workflow and baseline history.

---

## Overview

**Sonatoni Youth Association** (*সোনাতনী যুব সংঘ*) is a modern, bilingual (**Bengali & English**) Android application designed for community members and the public. Built with **Kotlin**, **Jetpack Compose**, and **Material 3**, the project emphasizes cultural heritage elegance, honest data states, accessibility, and clean modular UI architecture.

### Architectural Direction

- **Public + Member App (this repository):** Member-facing discovery, notices, activities, membership hub, digital card placeholder, organization profile, and preferences.
- **Admin & Admission Management (separate future app):** Administrative approvals and dashboards are intentionally detached from the member `NavHost` and reserved for a separate future Admin application sharing a common backend/API.
- **Zero Fake Data Policy:** No fabricated member counts, fake notices, mock events, fake donations, or simulated backend success states are presented. Unconnected sections display clear, calm backend-required states.

---

## Key Features Implemented (Through Phase C3)

| Area | Status | Details |
|---|---|---|
| **Premium Design Foundation (Phase C1)** | Implemented | Royal Burgundy, Deep Burgundy, Champagne Gold, Warm Ivory, and Obsidian palette with `BrandTokens`, `SonatoniEmblem`, `OrnamentalDivider`, `HonestStatusBanner`, and `BrandEmptyState`. |
| **Five-Tab Navigation Shell (Phase C2)** | Implemented | Root bottom navigation across **Home**, **Notices**, **Activities**, **Membership**, and **Profile** — visible strictly on root tabs and hidden on sub-screens. |
| **Admin Route Isolation (Phase C2)** | Implemented | `ADMIN`, `ADMIN_LOGIN`, and `APPLICATION_APPROVAL` routes are detached from the member `NavHost` and covered by unit tests. |
| **Local Preference Persistence (Phase C2)** | Implemented | `SharedPreferences`-backed language (`বাংলা` / `English`) and theme (Light / Dark) persistence via `AppPreferencesStore` with an in-memory implementation for JVM tests. |
| **Activities & Membership Hubs (Phase C2)** | Implemented | Dedicated hubs unifying Events/Meetings/Gallery and Membership application/directory/committee/org profile. |
| **Redesigned Heritage Home (Phase C3)** | Implemented | Cultural heritage hero card with architectural corner motifs, compact top bar, honest snapshot strip, responsive 2×2 quick-access grid, notices & activities previews, and bilingual footer. |
| **Edge-to-Edge & Window Insets** | Implemented | Eliminated nested `Scaffold` layouts and duplicate system-bar padding; `48dp` minimum touch targets on primary actions. |

---

## Visual Identity

Grounded in [`docs/PREMIUM_DESIGN_SYSTEM.md`](docs/PREMIUM_DESIGN_SYSTEM.md) and `core/designsystem/Color.kt`.

| Swatch | Role | Token | Hex |
|---|---|---|---|
| ![Royal Burgundy](https://img.shields.io/badge/-%23641D35-641D35?style=flat-square) | Primary Heritage Accent | `RoyalBurgundy` | `#641D35` |
| ![Deep Burgundy](https://img.shields.io/badge/-%233D1023-3D1023?style=flat-square) | Hero Surface / Depth | `DeepBurgundy` | `#3D1023` |
| ![Champagne Gold](https://img.shields.io/badge/-%23C9A45C-C9A45C?style=flat-square) | Restrained Ornamental Accent | `RoyalGold` | `#C9A45C` |
| ![Warm Ivory](https://img.shields.io/badge/-%23FAF6EE-FAF6EE?style=flat-square) | Light Theme Canvas | `WarmIvory` | `#FAF6EE` |
| ![Obsidian](https://img.shields.io/badge/-%23171216-171216?style=flat-square) | Dark Theme Canvas | `ObsidianCanvas` | `#171216` |

### Brand Assets & Previews

> **Note on Screenshots:** Live device/emulator UI screenshots are not yet committed to this repository because automated verification runs in a headless environment. The visuals below are genuine project brand assets from `design/brand/`.

<table>
  <tr>
    <td align="center" width="55%">
      <img src="design/brand/official/previews/brand-family-overview.png" alt="Sonatoni Brand Family Overview" width="100%" />
      <br/><sub>Official Brand Family Overview</sub>
    </td>
    <td align="center" width="45%">
      <img src="design/brand/official/logo/horizontal-lockup.png" alt="Sonatoni Horizontal Lockup" width="90%" />
      <br/><br/>
      <img src="design/brand/official/logo/circular-emblem.png" alt="Sonatoni Circular Emblem" width="38%" />
      <br/><sub>Horizontal Lockup & Circular Emblem</sub>
    </td>
  </tr>
</table>

<details>
<summary><b>View Member Splash Preview</b></summary>
<p align="center">
  <img src="design/brand/official/member/splash-preview-540x960.png" alt="Member App Splash Preview" width="240" />
</p>
</details>

---

## Architecture & Navigation

```text
app/src/main/kotlin/com/sonatoni/jubosangha/
├── MainActivity.kt              # Edge-to-edge host & HomeViewModel factory wiring
├── core/
│   ├── auth/                    # Auth contracts (backend pending)
│   ├── data/                    # DataAvailability & AppPreferencesStore (SharedPreferences)
│   ├── designsystem/            # Color, Type, Theme, BrandTokens, BrandIdentity
│   ├── navigation/              # AppRoutes, MemberNavigation (pure Kotlin), AppRoot
│   └── ui/                      # BrandComponents, PremiumComponents, DataState, ScreenScaffold
├── data/repository/             # AppInfoRepository
├── domain/model/                # Domain models
└── feature/
    ├── home/                    # Redesigned Heritage Home, HomeSections, HomeViewModel, HomeUiState
    ├── notices/                 # Notice Board
    ├── activities/              # Activities Hub (Events, Meetings, Gallery)
    ├── membership/              # Membership Hub (Card placeholder, Application, Directory, Committee)
    ├── profile/                 # Member Profile & shortcuts (Settings, Finance, More, Auth)
    ├── events/ meetings/ gallery/
    ├── members/ committee/ applications/
    ├── finance/ donations/ notifications/ settings/ more/
    └── admin/                   # Legacy isolated files (detached from member NavHost)
```

### Five-Tab Member Navigation

| Tab (EN / BN) | Route | Owns Sub-Routes |
|---|---|---|
| **Home / হোম** | `home` | — |
| **Notices / নোটিশ** | `notices` | — |
| **Activities / কার্যক্রম** | `activities` | `events`, `event_details`, `meetings`, `gallery` |
| **Membership / সদস্যপদ** | `membership` | `membership_application`, `members`, `member_details`, `committee` |
| **Profile / প্রোফাইল** | `profile` | `settings`, `public_profile`, `notifications`, `donations`, `finance`, `income_expense`, `reports`, `receipt`, `more`, `member_login`, `member_register` |

---

## Tech Stack

Verified from [`gradle/libs.versions.toml`](gradle/libs.versions.toml) and [`app/build.gradle.kts`](app/build.gradle.kts):

| Layer | Technology / Version |
|---|---|
| Language | Kotlin `2.0.21` (JVM Target `17`) |
| UI Framework | Jetpack Compose (`compose-bom:2024.12.01`) + Material 3 |
| Navigation | Navigation Compose `2.8.5` |
| Architecture | MVVM + StateFlow (`lifecycle-viewmodel-compose:2.8.7`) |
| Async | Kotlin Coroutines `1.9.0` |
| Splash | AndroidX Core SplashScreen `1.0.1` |
| Build System | Gradle `8.14.4` · Android Gradle Plugin `8.13.2` |
| SDK Targets | `minSdk 26` · `compileSdk 35` · `targetSdk 35` |
| Testing | JUnit `4.13.2` · Coroutines Test `1.9.0` · AndroidX Test / Espresso |

---

## Build & Verification

### Prerequisites

- JDK **21** (CI environment) or JDK **17+**
- Android SDK **35** (`platforms;android-35`, `build-tools;35.0.0`)

### Clone & Build

```bash
git clone https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha.git
cd sonatoni-jubo-sangha
git checkout work/manual-ui-development

# Run JVM unit tests
./gradlew testDebugUnitTest --no-daemon

# Build debug APK
./gradlew assembleDebug --no-daemon
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

### Pre-release Debug Builds

Automated verification builds are published as pre-releases on the [GitHub Releases](https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/releases) page whenever the workflow runs on push or manual dispatch. Note that these are **debug verification APKs**, not production releases.

### Verified Test Suite (Phase C3 — `ef90213`)

- **Unit Tests:** `19 / 19 passed` (`0 failed`, `0 skipped`) across:
  - `AuthValidationTest` (2)
  - `BrandIdentityTest` (2)
  - `MemberNavigationTest` (4)
  - `HomeSectionsTest` (4)
  - `HomeUiStateZeroDemoTest` (1)
  - `HomeViewModelTest` (6)
- **GitHub Actions CI:** [Run `51948541770`](https://github.com/dipongkorray553-crypto/sonatoni-jubo-sangha/actions/runs/51948541770) — **Success** (3m 2s)
- **Physical Device / Emulator QA:** Not yet performed in this automated environment.

---

## Roadmap

- [x] **Phase A:** Member App Audit & Feature Matrix
- [x] **Phase B:** Heritage Design System Specification
- [x] **Phase C1:** Brand Tokens, Palette, Typography & Reusable Components
- [x] **Phase C2:** Five-Tab Navigation Shell, Hubs, Admin Isolation & Preference Persistence
- [x] **Phase C3:** Premium Cultural Heritage Home Redesign
- [ ] **Phase C4:** Digital Membership Card & Membership Experience Polish *(planned)*
- [ ] **Phase C5+:** Notices, Activities, Directory & Profile Visual Refinements *(planned)*
- [ ] **Future:** Verified Shared Backend/API Integration & Separate Admin Application

---

## Documentation

| Document | Description |
|---|---|
| [`docs/PREMIUM_DESIGN_SYSTEM.md`](docs/PREMIUM_DESIGN_SYSTEM.md) | Official color palette, typography, spacing, and surface rules |
| [`docs/MEMBER_APP_AUDIT.md`](docs/MEMBER_APP_AUDIT.md) | Phase A architectural audit of the Member App |
| [`docs/MEMBER_APP_FEATURE_MATRIX.md`](docs/MEMBER_APP_FEATURE_MATRIX.md) | Feature separation and backend-readiness matrix |
| [`CONTRIBUTING.md`](CONTRIBUTING.md) | Contribution workflow, branching, and code-quality guidelines |
| [`SECURITY.md`](SECURITY.md) | Security policy and vulnerability reporting process |

---

## License

No open-source license file is currently attached to this repository. Until a license is explicitly chosen by the owner, please assume standard copyright applies and contact the maintainer before reusing or redistributing the code or brand assets.

---

## বাংলা পরিচিতি

**সোনাতনী যুব সংঘ (Sonatoni Youth Association)** একটি আধুনিক, দ্বিভাষিক (**বাংলা ও ইংরেজি**) অ্যান্ড্রয়েড অ্যাপ্লিকেশন, যা সংগঠনের সদস্য ও সাধারণ ব্যবহারকারীদের জন্য তৈরি করা হয়েছে। **Kotlin**, **Jetpack Compose** এবং **Material 3** ব্যবহার করে নির্মিত এই অ্যাপটি ঐতিহ্যবাহী নন্দনতত্ত্ব, স্বচ্ছ তথ্য উপস্থাপনা এবং পরিচ্ছন্ন আর্কিটেকচারের ওপর গুরুত্ব দেয়।

### মূল বৈশিষ্ট্য

- **পাঁচ-ট্যাব নেভিগেশন:** হোম, নোটিশ, কার্যক্রম, সদস্যপদ এবং প্রোফাইল — কেবল মূল ট্যাবগুলোতে bottom navigation দৃশ্যমান থাকে।
- **সততা ও স্বচ্ছতা:** কোনো কাল্পনিক সদস্য সংখ্যা, নকল নোটিশ বা ভুয়া ইভেন্ট দেখানো হয় না। ব্যাকএন্ড সংযুক্ত না থাকা পর্যন্ত স্পষ্ট `Backend Required` বার্তা প্রদর্শিত হয়।
- **অ্যাডমিন অ্যাপ বিচ্ছিন্ন:** অ্যাডমিন ও আবেদন অনুমোদন ব্যবস্থা আলাদা ভবিষ্যৎ অ্যাপের জন্য রাখা হয়েছে এবং বর্তমান Member App-এর নেভিগেশন থেকে বিচ্ছিন্ন।
- **বাংলা ও ইংরেজি + লাইট ও ডার্ক থিম:** ব্যবহারকারীর পছন্দকৃত ভাষা ও থিম `SharedPreferences`-এ সংরক্ষিত থাকে।
- **প্রিমিয়াম সাংস্কৃতিক নকশা:** Royal Burgundy (`#641D35`), Deep Burgundy (`#3D1023`), Champagne Gold (`#C9A45C`), Warm Ivory (`#FAF6EE`) এবং Obsidian (`#171216`) রঙের সামঞ্জস্যপূর্ণ ব্যবহার।

### বর্তমান অবস্থা

Phase A, B, C1, C2 এবং C3 সম্পন্ন হয়েছে (সকল ১৯টি ইউনিট টেস্ট ও GitHub Actions CI সফল)। বাস্তব ডিভাইস টেস্টিং এবং ব্যাকএন্ড/API সংযোগ ভবিষ্যৎ ধাপে সম্পন্ন হবে।

---

<div align="center">

Maintained by **Dipongkor Roy** ([@dipongkorray553-crypto](https://github.com/dipongkorray553-crypto))  
Email: [dipongkorray553@gmail.com](mailto:dipongkorray553@gmail.com)

</div>
