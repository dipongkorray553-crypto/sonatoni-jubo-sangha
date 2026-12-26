package com.sonatoni.jubosangha.core.designsystem

import androidx.compose.ui.graphics.Color

// =====================================================
// SONATONI YOUTH ASSOCIATION — PREMIUM DESIGN TOKENS
// Source of truth: docs/PREMIUM_DESIGN_SYSTEM.md
// =====================================================

// --- Light Theme: Warm Ivory Heritage ---
val RoyalBurgundy = Color(0xFF641D35)
val DeepBurgundy = Color(0xFF3D1023)
val RoseParchment = Color(0xFFF3DFE5)
val MutedSaffron = Color(0xFFA95422)
val RoyalGold = Color(0xFFC9A45C)
val ChampagneSoft = Color(0xFFE7D5AD)
val WarmIvory = Color(0xFFFAF6EE)
val IvorySurface = Color(0xFFFFFCF7)
val SandTint = Color(0xFFEFE7DA)
val InkEspresso = Color(0xFF23151B)
val WarmSlate = Color(0xFF5E4D53)
val HairlineSand = Color(0xFFDDD0BE)

// --- Dark Theme: Obsidian & Burgundy ---
val ObsidianCanvas = Color(0xFF171216)
val ObsidianPlum = Color(0xFF22191E)
val PlumElevated = Color(0xFF2E2128)
val BurgundyElevated = Color(0xFF4E1B2F)
val SaffronGlow = Color(0xFFE29A67)
val CreamText = Color(0xFFF6EFE4)
val DustySilver = Color(0xFFC8B9BD)
val GoldHairline = Color(0xFF4A3A36)

// --- Semantic Status Tokens ---
val SuccessGreen = Color(0xFF2A7456)
val SuccessGreenDark = Color(0xFF7AD0AA)
val WarningAmber = Color(0xFFA66A14)
val WarningAmberDark = Color(0xFFF0BA63)
val DangerRed = Color(0xFFA93232)
val InformationBlue = Color(0xFF2C5F7D)
val InformationBlueDark = Color(0xFF93C6E4)

// --- Text-on-Accent Tokens (WCAG AA/AAA) ---
val OnGoldText = Color(0xFF3D2B0B)
val OnChampagneText = Color(0xFF3B290A)
val SaffronContainerLight = Color(0xFFF7E2D2)
val SaffronDark = Color(0xFF7A3A12)
val SaffronContainerDark = Color(0xFF553221)
val GoldContainerDark = Color(0xFF4B3B1C)
val ErrorContainerLight = Color(0xFFFCE8E6)
val OnErrorContainerLight = Color(0xFF7A1C17)
val ErrorDark = Color(0xFFFFB4AB)
val OnErrorDark = Color(0xFF690005)
val ErrorContainerDark = Color(0xFF93000A)
val OnErrorContainerDark = Color(0xFFFFDAD6)

// --- Compatibility Aliases (preserves existing screen imports) ---
val Maroon = RoyalBurgundy
val DeepMaroon = DeepBurgundy
val MaroonLight = Color(0xFF7D2E49)
val MaroonSoft = Color(0xFF6D2B42)
val Saffron = MutedSaffron
val SaffronLight = SaffronGlow
val Gold = RoyalGold
val ChampagneGold = ChampagneSoft
val GoldLight = Color(0xFFF2E5C4)
val GoldDeep = Color(0xFF9A7734)
val GoldGlow = Color(0x33C9A45C)
val Ivory = WarmIvory
val IvoryDark = SandTint
val IvoryWarm = Color(0xFFF4EDE0)
val Charcoal = ObsidianCanvas

val WarmWhite = IvorySurface
val CreamBackground = WarmIvory
val CreamSurface = IvorySurface
val SurfaceLight = IvorySurface
val SurfaceDark = PlumElevated
val DarkSurface = ObsidianPlum
val OnSurfaceDark = CreamText
val MutedText = WarmSlate
val MutedTextDark = DustySilver

val PrimaryTextLight = InkEspresso
val SecondaryTextLight = WarmSlate
val PrimaryTextDark = CreamText
val SecondaryTextDark = DustySilver

val DisabledSurface = Color(0xFFE5DCD1)
val DisabledContent = Color(0xFF72656A)

val CardStrokeLight = HairlineSand
val CardStrokeDark = GoldHairline
val GlassBorderLight = HairlineSand
val GlassBorderDark = GoldHairline

val BurgundyBackground = ObsidianCanvas
val BurgundySurface = ObsidianPlum

// --- Isolated Admin Tokens (not used in member-facing flows) ---
val ObsidianBackground = Color(0xFF100B0E)
val ObsidianSurface = Color(0xFF1D1419)
val ObsidianElevated = Color(0xFF291B22)
val AdminElevatedSurface = ObsidianElevated
val AdminMutedText = Color(0xFFB9A8AC)
val AdminGold = Color(0xFFE0BD64)
val AdminGoldMuted = Color(0xFFAA914F)
