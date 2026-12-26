
package com.sonatoni.jubosangha.core.designsystem

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Maroon,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF2D9DE),
    onPrimaryContainer = DeepMaroon,

    secondary = Saffron,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF7E2D2),
    onSecondaryContainer = SaffronDark,

    tertiary = ChampagneGold,
    onTertiary = Charcoal,
    tertiaryContainer = Color(0xFFF4E6BD),
    onTertiaryContainer = Color(0xFF59420F),

    background = CreamBackground,
    onBackground = PrimaryTextLight,

    surface = CreamSurface,
    onSurface = PrimaryTextLight,
    surfaceVariant = IvoryDark,
    onSurfaceVariant = SecondaryTextLight,

    outline = CardStrokeLight,
    outlineVariant = GlassBorderLight,

    error = DangerRed,
    onError = Color.White,
    errorContainer = Color(0xFFFCE8E6),
    onErrorContainer = Color(0xFF8C1D18),

    scrim = Color(0x80000000)
)

private val DarkColors = darkColorScheme(
    primary = ChampagneGold,
    onPrimary = ObsidianBackground,
    primaryContainer = BurgundyElevated,
    onPrimaryContainer = WarmWhite,

    secondary = SaffronLight,
    onSecondary = ObsidianBackground,
    secondaryContainer = Color(0xFF5A3425),
    onSecondaryContainer = WarmWhite,

    tertiary = GoldLight,
    onTertiary = ObsidianBackground,
    tertiaryContainer = Color(0xFF51401F),
    onTertiaryContainer = Color(0xFFFFE8AE),

    background = BurgundyBackground,
    onBackground = PrimaryTextDark,

    surface = BurgundySurface,
    onSurface = PrimaryTextDark,
    surfaceVariant = BurgundyElevated,
    onSurfaceVariant = SecondaryTextDark,

    outline = CardStrokeDark,
    outlineVariant = GlassBorderDark,

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),

    scrim = Color(0x99000000)
)

/**
 * Separate premium administrative identity.
 * Obsidian Black + Royal Gold.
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
    tertiaryContainer = Color(0xFF51401F),
    onTertiaryContainer = Color(0xFFFFE8AE),

    background = ObsidianBackground,
    onBackground = WarmWhite,

    surface = ObsidianSurface,
    onSurface = WarmWhite,
    surfaceVariant = ObsidianElevated,
    onSurfaceVariant = AdminMutedText,

    outline = AdminGoldMuted,
    outlineVariant = Color(0xFF39352D),

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),

    scrim = Color(0xCC000000)
)

@Composable
fun SonatoniJuboSanghaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current

            if (darkTheme) {
                dynamicDarkColorScheme(context)
            } else {
                dynamicLightColorScheme(context)
            }
        }

        darkTheme -> DarkColors

        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = SonatoniTypography,
        content = content
    )
}

/**
 * Dedicated Admin theme.
 * Uses Obsidian Black + Royal Gold independently
 * from the public/member theme.
 */
@Composable
fun SonatoniAdminTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AdminColors,
        typography = SonatoniTypography,
        content = content
    )
}
