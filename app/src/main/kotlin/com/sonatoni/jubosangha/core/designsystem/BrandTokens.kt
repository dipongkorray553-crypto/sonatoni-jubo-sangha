package com.sonatoni.jubosangha.core.designsystem

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Shared spacing, shape, elevation, motion and touch-target tokens for Sonatoni surfaces. */
object BrandSpacing {
    val xxs: Dp = 4.dp
    val xs: Dp = 8.dp
    val sm: Dp = 12.dp
    val md: Dp = 16.dp
    val lg: Dp = 20.dp
    val xl: Dp = 24.dp
    val xxl: Dp = 32.dp
    val xxxl: Dp = 48.dp
}

object BrandShape {
    val small: Dp = 12.dp
    val medium: Dp = 16.dp
    val large: Dp = 20.dp
    val hero: Dp = 20.dp
    val pill: Dp = 999.dp
}

val SonatoniShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(BrandShape.small),
    medium = RoundedCornerShape(BrandShape.medium),
    large = RoundedCornerShape(BrandShape.large),
    extraLarge = RoundedCornerShape(24.dp)
)

object BrandElevation {
    val flat: Dp = 0.dp
    val low: Dp = 1.dp
    val medium: Dp = 4.dp
    val high: Dp = 8.dp
}

object BrandTouchTarget {
    val minimum: Dp = 48.dp
}

object BrandMotion {
    const val ENTER_DURATION_MS = 200
    const val EXIT_DURATION_MS = 160
}
