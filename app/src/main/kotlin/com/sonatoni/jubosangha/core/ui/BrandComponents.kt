package com.sonatoni.jubosangha.core.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.R
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.designsystem.RoyalGold
import com.sonatoni.jubosangha.core.designsystem.WarmIvory

/**
 * Circular-clipped brand emblem using the existing `sonatoni_main_emblem` drawable.
 *
 * Applies a subtle inset scale (`1.06f`) inside [CircleShape] so outer RGB crop/compression
 * artifacts and the right border sliver present in the source PNG are cleanly hidden.
 */
@Composable
fun SonatoniEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    showGoldRing: Boolean = true,
    contentDescription: String? = null
) {
    val ringModifier = if (showGoldRing) {
        Modifier
            .border(
                width = if (size >= 64.dp) 1.5.dp else 1.dp,
                color = RoyalGold.copy(alpha = 0.85f),
                shape = CircleShape
            )
            .padding(if (size >= 64.dp) 3.dp else 2.dp)
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(WarmIvory)
            .then(ringModifier),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.sonatoni_main_emblem),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .graphicsLayer {
                    scaleX = 1.06f
                    scaleY = 1.06f
                }
        )
    }
}

/**
 * Subtle cultural hairline divider with a centered diamond motif.
 * Uses flat [RoyalGold] without heavy shadows or gradients.
 */
@Composable
fun OrnamentalDivider(
    modifier: Modifier = Modifier,
    color: Color = RoyalGold.copy(alpha = 0.55f)
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(12.dp)
    ) {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        val diamondHalfWidth = 5.dp.toPx()
        val diamondHalfHeight = 4.dp.toPx()
        val gap = 12.dp.toPx()
        val stroke = 1.dp.toPx()

        drawLine(
            color = color,
            start = Offset(0f, centerY),
            end = Offset((centerX - gap).coerceAtLeast(0f), centerY),
            strokeWidth = stroke
        )
        drawLine(
            color = color,
            start = Offset((centerX + gap).coerceAtMost(size.width), centerY),
            end = Offset(size.width, centerY),
            strokeWidth = stroke
        )

        val diamond = Path().apply {
            moveTo(centerX, centerY - diamondHalfHeight)
            lineTo(centerX + diamondHalfWidth, centerY)
            lineTo(centerX, centerY + diamondHalfHeight)
            lineTo(centerX - diamondHalfWidth, centerY)
            close()
        }
        drawPath(path = diamond, color = color)
    }
}

enum class StatusBannerTone {
    BackendRequired,
    Offline,
    Cached,
    Info,
    Error
}

/**
 * Unified, calm status banner for honest data/connectivity states.
 * Uses semantic theme colors and guarantees a 48dp minimum touch target on actions.
 */
@Composable
fun HonestStatusBanner(
    title: String,
    body: String,
    modifier: Modifier = Modifier,
    tone: StatusBannerTone = StatusBannerTone.BackendRequired,
    icon: ImageVector? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    val colorScheme = MaterialTheme.colorScheme
    val resolvedIcon = icon ?: when (tone) {
        StatusBannerTone.BackendRequired -> Icons.Outlined.CloudOff
        StatusBannerTone.Offline -> Icons.Outlined.WifiOff
        StatusBannerTone.Cached -> Icons.Outlined.History
        StatusBannerTone.Info -> Icons.Outlined.Info
        StatusBannerTone.Error -> Icons.Outlined.ErrorOutline
    }

    val containerColor = when (tone) {
        StatusBannerTone.Error -> colorScheme.errorContainer.copy(alpha = 0.65f)
        StatusBannerTone.BackendRequired,
        StatusBannerTone.Offline,
        StatusBannerTone.Cached -> colorScheme.surfaceVariant.copy(alpha = 0.65f)
        StatusBannerTone.Info -> colorScheme.primaryContainer.copy(alpha = 0.5f)
    }

    val accentColor = when (tone) {
        StatusBannerTone.Error -> colorScheme.error
        StatusBannerTone.Info -> colorScheme.primary
        StatusBannerTone.BackendRequired,
        StatusBannerTone.Offline,
        StatusBannerTone.Cached -> colorScheme.primary
    }

    val borderColor = when (tone) {
        StatusBannerTone.Error -> colorScheme.error.copy(alpha = 0.35f)
        StatusBannerTone.Info -> colorScheme.primary.copy(alpha = 0.25f)
        StatusBannerTone.BackendRequired,
        StatusBannerTone.Offline,
        StatusBannerTone.Cached -> colorScheme.outline.copy(alpha = 0.85f)
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.medium),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BrandSpacing.md),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.xs)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(BrandShape.small))
                        .background(accentColor.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = resolvedIcon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(BrandSpacing.xxs)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = if (tone == StatusBannerTone.Error) {
                            colorScheme.onErrorContainer
                        } else {
                            colorScheme.onSurface
                        }
                    )
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (tone == StatusBannerTone.Error) {
                            colorScheme.onErrorContainer.copy(alpha = 0.9f)
                        } else {
                            colorScheme.onSurfaceVariant
                        }
                    )
                }
            }

            if (actionLabel != null && onAction != null) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    TextButton(
                        onClick = onAction,
                        modifier = Modifier.heightIn(min = BrandTouchTarget.minimum)
                    ) {
                        Text(
                            text = actionLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = accentColor
                        )
                    }
                }
            }
        }
    }
}

/**
 * Editorial empty state with generous whitespace, tonal icon circle, centered copy,
 * and an optional action button respecting the 48dp minimum touch target.
 */
@Composable
fun BrandEmptyState(
    icon: ImageVector,
    title: String,
    body: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.large),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BrandSpacing.xl, vertical = BrandSpacing.xxl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(30.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            if (actionLabel != null && onAction != null) {
                Button(
                    onClick = onAction,
                    modifier = Modifier
                        .padding(top = BrandSpacing.xxs)
                        .heightIn(min = BrandTouchTarget.minimum)
                ) {
                    Text(
                        text = actionLabel,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

/**
 * Clean editorial navigation row with tonal icon container, title/subtitle, optional trailing
 * content, and guaranteed >= 48dp touch target.
 */
@Composable
fun MemberSectionListRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: @Composable (() -> Unit)? = null
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = BrandTouchTarget.minimum),
        shape = RoundedCornerShape(BrandShape.medium),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BrandSpacing.md, vertical = BrandSpacing.sm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(BrandShape.small))
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (trailing != null) {
                trailing()
            } else {
                Icon(
                    imageVector = androidx.compose.material.icons.Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
