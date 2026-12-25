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
    onPrimaryContainer = Maroon,
    secondary = Saffron,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF7E2D2),
    onSecondaryContainer = SaffronDark,
    tertiary = Gold,
    onTertiary = Charcoal,
    background = Ivory,
    onBackground = Charcoal,
    surface = SurfaceLight,
    onSurface = Charcoal,
    surfaceVariant = IvoryDark,
    onSurfaceVariant = MutedText,
    outline = CardStrokeLight,
    error = DangerRed
)

private val DarkColors = darkColorScheme(
    primary = Gold,
    onPrimary = Charcoal,
    primaryContainer = MaroonLight,
    onPrimaryContainer = Ivory,
    secondary = SaffronLight,
    onSecondary = Charcoal,
    secondaryContainer = Color(0xFF5A3425),
    onSecondaryContainer = Ivory,
    tertiary = Gold,
    onTertiary = Charcoal,
    background = Charcoal,
    onBackground = OnSurfaceDark,
    surface = DarkSurface,
    onSurface = OnSurfaceDark,
    surfaceVariant = AdminElevatedSurface,
    onSurfaceVariant = AdminMutedText,
    outline = CardStrokeDark,
    error = Color(0xFFE07A7A)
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
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }
    MaterialTheme(colorScheme = colorScheme, typography = SonatoniTypography, content = content)
}

/** Dark premium companion identity for administrative surfaces; no separate Admin APK exists in this project. */
@Composable
fun SonatoniAdminTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, typography = SonatoniTypography, content = content)
}
