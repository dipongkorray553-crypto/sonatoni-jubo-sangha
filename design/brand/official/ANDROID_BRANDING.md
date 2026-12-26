# Android Branding Integration

## Current app scope
The checked-in project still has one Android application module `:app` with application ID `com.sonatoni.jubosangha`. There is no separate Admin APK/module. Therefore the Member identity is integrated in `:app`; Admin assets and Compose theme source are prepared as companions without creating another app.

## Member launcher
- Adaptive icon: `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- Foreground: `@drawable/ic_member_launcher_foreground`
- Monochrome (Android themed icon): `@drawable/ic_member_launcher_monochrome`
- Background color: warm ivory.
- Legacy raster launcher: mdpi through xxxhdpi; generated from square artwork without stretching.
- Manifest uses the mipmap icon as both `icon` and `roundIcon`.

## Splash
- Uses AndroidX Core SplashScreen (`core-splashscreen:1.0.1`) with platform-compatible `Theme.SplashScreen` starting theme.
- `MainActivity` calls `installSplashScreen()` before `super.onCreate()`.
- Splash background is warm ivory; vector emblem is used as animated-icon asset (static vector, no artificial delay).
- Existing `enableEdgeToEdge()` remains in place.
- Splash artwork previews (portrait) are design previews; they are not held on screen with a timer.

## Admin assets
`design/brand/official/android/admin/` contains adaptive-icon XML/vector/color source. `design/brand/official/admin/` contains dark splash/login branding and icon exports. These are not wired to a second package/module by design.

## Original icon preservation
The phase-1 vector icon is preserved at `design/brand/official/legacy/ic_launcher-phase1.xml`. The tracked `mipmap-mdpi/ic_launcher.png` was inspected and was zero bytes; it is now replaced with a valid density export, and other legacy densities were added.
