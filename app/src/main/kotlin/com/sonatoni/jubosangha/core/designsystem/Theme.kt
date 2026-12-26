package com.sonatoni.jubosangha.core.designsystem

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = RoyalBurgundy,
    onPrimary = Color.White,
    primaryContainer = RoseParchment,
    onPrimaryContainer = DeepBurgundy,

    secondary = MutedSaffron,
    onSecondary = Color.White,
    secondaryContainer = SaffronContainerLight,
    onSecondaryContainer = SaffronDark,

    tertiary = ChampagneSoft,
    onTertiary = OnChampagneText,
    tertiaryContainer = GoldLight,
    onTertiaryContainer = OnGoldText,

    background = WarmIvory,
    onBackground = InkEspresso,

    surface = IvorySurface,
    onSurface = InkEspresso,
    surfaceVariant = SandTint,
    onSurfaceVariant = WarmSlate,

    outline = HairlineSand,
    outlineVariant = HairlineSand.copy(alpha = 0.7f),

    error = DangerRed,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,

    scrim = Color(0x80000000)
)

private val DarkColors = darkColorScheme(
    primary = ChampagneSoft,
    onPrimary = ObsidianCanvas,
    primaryContainer = BurgundyElevated,
    onPrimaryContainer = CreamText,

    secondary = SaffronGlow,
    onSecondary = ObsidianCanvas,
    secondaryContainer = SaffronContainerDark,
    onSecondaryContainer = CreamText,

    tertiary = RoyalGold,
    onTertiary = ObsidianCanvas,
    tertiaryContainer = GoldContainerDark,
    onTertiaryContainer = GoldLight,

    background = ObsidianCanvas,
    onBackground = CreamText,

    surface = ObsidianPlum,
    onSurface = CreamText,
    surfaceVariant = PlumElevated,
    onSurfaceVariant = DustySilver,

    outline = GoldHairline,
    outlineVariant = GoldHairline.copy(alpha = 0.7f),

    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,

    scrim = Color(0x99000000)
)

/**
 * Isolated administrative theme (Obsidian Black + Royal Gold).
 * Not applied to member-facing flows.
 */
private val AdminColors = darkColorScheme(
    primary = AdminGold,
    onPrimary = ObsidianBackground,
    primaryContainer = ObsidianElevated,
    onPrimaryContainer = WarmWhite,

    secondary = AdminGoldMuted,
    onSecondary = ObsidianBackground,
    secondaryContainer = ObsidianSurface,
    onSecondaryContainer = WarmWhite,

    tertiary = ChampagneGold,
    onTertiary = ObsidianBackground,
    tertiaryContainer = GoldContainerDark,
    onTertiaryContainer = GoldLight,

    background = ObsidianBackground,
    onBackground = WarmWhite,

    surface = ObsidianSurface,
    onSurface = WarmWhite,
    surfaceVariant = ObsidianElevated,
    onSurfaceVariant = AdminMutedText,

    outline = AdminGoldMuted,
    outlineVariant = Color(0xFF39352D),

    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,

    scrim = Color(0xCC000000)
)

@Composable
fun SonatoniJuboSanghaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    useBengali: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    val typography = remember(useBengali) { sonatoniTypography(isBengali = useBengali) }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = SonatoniShapes,
        content = content
    )
}

/**
 * Dedicated Admin theme preserved for future separate admin app/module.
 */
@Composable
fun SonatoniAdminTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AdminColors,
        typography = SonatoniTypography,
        shapes = SonatoniShapes,
        content = content
    )
}
