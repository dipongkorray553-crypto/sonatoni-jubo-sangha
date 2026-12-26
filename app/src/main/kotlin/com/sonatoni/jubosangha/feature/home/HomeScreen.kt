package com.sonatoni.jubosangha.feature.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Groups2
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sonatoni.jubosangha.core.designsystem.BrandElevation
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.designsystem.ChampagneSoft
import com.sonatoni.jubosangha.core.designsystem.DeepBurgundy
import com.sonatoni.jubosangha.core.designsystem.RoyalBurgundy
import com.sonatoni.jubosangha.core.designsystem.RoyalGold
import com.sonatoni.jubosangha.core.designsystem.WarmIvory
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.MemberSectionListRow
import com.sonatoni.jubosangha.core.ui.OrnamentalDivider
import com.sonatoni.jubosangha.core.ui.SonatoniEmblem
import com.sonatoni.jubosangha.core.ui.StatusBannerTone

/**
 * Phase C3 redesigned Home screen: modern Hindu cultural heritage aesthetic aligned with
 * Phase C1 BrandTokens and Phase C2 five-tab navigation shell.
 *
 * Uses no nested Scaffold, no duplicate system-bar padding, and no fake/demo data.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: HomeUiState,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenMembers: () -> Unit,
    onOpenNotices: () -> Unit,
    onOpenEvents: () -> Unit,
    onOpenFinance: () -> Unit,
    onOpenMeetings: () -> Unit,
    onOpenGallery: () -> Unit,
    onOpenMembership: () -> Unit,
    onOpenPublicProfile: () -> Unit
) {
    val language = state.language
    val isBn = language == AppLanguage.BN

    val navigateForKey: (HomeDestinationKey) -> Unit = { key ->
        when (key) {
            HomeDestinationKey.MEMBERSHIP -> onOpenMembership()
            HomeDestinationKey.NOTICES -> onOpenNotices()
            HomeDestinationKey.EVENTS -> onOpenEvents()
            HomeDestinationKey.MEMBERS -> onOpenMembers()
            HomeDestinationKey.MEETINGS -> onOpenMeetings()
            HomeDestinationKey.GALLERY -> onOpenGallery()
            HomeDestinationKey.FINANCE -> onOpenFinance()
            HomeDestinationKey.PUBLIC_PROFILE -> onOpenPublicProfile()
            HomeDestinationKey.PROFILE -> onOpenProfile()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HomeTopBar(
            organizationName = if (isBn) state.organizationNameBn else state.organizationNameEn,
            isBn = isBn,
            darkTheme = state.darkTheme,
            onToggleLanguage = onToggleLanguage,
            onToggleTheme = onToggleTheme,
            onOpenNotifications = onOpenNotifications,
            onOpenProfile = onOpenProfile
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(
                start = BrandSpacing.md,
                end = BrandSpacing.md,
                top = BrandSpacing.xs,
                bottom = BrandSpacing.xxl
            ),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.lg)
        ) {
            // 1. Premium cultural heritage hero & welcome identity
            item {
                HomeHeritageHero(
                    organizationName = if (isBn) state.organizationNameBn else state.organizationNameEn,
                    tagline = if (isBn) state.taglineBn else state.taglineEn,
                    isBn = isBn,
                    onOpenMembership = onOpenMembership
                )
            }

            // 2. Honest organization snapshot strip (no fake counts)
            item {
                HomeSnapshotStrip(
                    language = language,
                    isBn = isBn
                )
            }

            // 3. Subtle ornamental section break
            item {
                OrnamentalDivider()
            }

            // 4. Primary quick-access destinations (responsive 2x2 editorial grid)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
                    HomeSectionHeading(
                        title = if (isBn) "প্রধান সেবা" else "Quick Access",
                        subtitle = if (isBn) {
                            "প্রয়োজনীয় সদস্য সেবাগুলো এক নজরে"
                        } else {
                            "Essential member destinations"
                        }
                    )

                    val rows = homePrimaryQuickActions.chunked(2)
                    rows.forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
                        ) {
                            rowItems.forEach { action ->
                                HomeQuickAccessCard(
                                    icon = iconForHomeDestination(action.key),
                                    title = action.localizedTitle(language),
                                    subtitle = action.localizedSubtitle(language),
                                    onClick = { navigateForKey(action.key) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (rowItems.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // 5. Notices preview (honest backend-required state)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
                    HomeSectionHeading(
                        title = if (isBn) "সর্বশেষ নোটিশ" else "Notices Preview",
                        subtitle = if (isBn) {
                            "সংগঠনের গুরুত্বপূর্ণ ঘোষণা ও বিজ্ঞপ্তি"
                        } else {
                            "Official announcements and updates"
                        },
                        actionLabel = if (isBn) "সব দেখুন" else "View all",
                        onAction = onOpenNotices
                    )

                    HonestStatusBanner(
                        title = if (isBn) {
                            "নোটিশ এখনো লাইভ নয়"
                        } else {
                            "Notices are not connected yet"
                        },
                        body = if (isBn) {
                            "ব্যাকএন্ড সংযুক্ত হলে সংগঠনের প্রকাশিত নোটিশগুলো এখানে প্রদর্শিত হবে। কোনো নমুনা বা কাল্পনিক ঘোষণা দেখানো হচ্ছে না।"
                        } else {
                            "Published organization notices will appear here once a verified backend is connected. No sample announcements are shown."
                        },
                        tone = StatusBannerTone.BackendRequired,
                        icon = Icons.Outlined.Campaign,
                        actionLabel = if (isBn) "নোটিশ বোর্ড খুলুন" else "Open Notice Board",
                        onAction = onOpenNotices
                    )
                }
            }

            // 6. Activities preview (honest empty / backend-required state)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
                    HomeSectionHeading(
                        title = if (isBn) "কার্যক্রম ও আসন্ন অনুষ্ঠান" else "Activities Preview",
                        subtitle = if (isBn) {
                            "ইভেন্ট, সভা ও সাংস্কৃতিক আয়োজন"
                        } else {
                            "Events, meetings and cultural gatherings"
                        },
                        actionLabel = if (isBn) "সব দেখুন" else "View all",
                        onAction = onOpenEvents
                    )

                    HomeActivitiesPreviewCard(
                        isBn = isBn,
                        onOpenEvents = onOpenEvents,
                        onOpenMeetings = onOpenMeetings
                    )
                }
            }

            // 7. Explore more (refined editorial list rows reusing Phase C2 component)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
                    HomeSectionHeading(
                        title = if (isBn) "আরও জানুন" else "Explore More",
                        subtitle = if (isBn) {
                            "সংগঠনের সভা, মিডিয়া, হিসাব ও পরিচিতি"
                        } else {
                            "Meetings, media, transparency and heritage"
                        }
                    )

                    homeSecondaryLinks.forEach { link ->
                        MemberSectionListRow(
                            icon = iconForHomeDestination(link.key),
                            title = link.localizedTitle(language),
                            subtitle = link.localizedSubtitle(language),
                            onClick = { navigateForKey(link.key) }
                        )
                    }
                }
            }

            // 8. Quiet cultural heritage footer
            item {
                HomeHeritageFooter(
                    organizationName = if (isBn) state.organizationNameBn else state.organizationNameEn,
                    tagline = if (isBn) state.taglineBn else state.taglineEn
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeTopBar(
    organizationName: String,
    isBn: Boolean,
    darkTheme: Boolean,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
                ) {
                    SonatoniEmblem(
                        size = 36.dp,
                        showGoldRing = true,
                        contentDescription = organizationName
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            text = organizationName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isBn) "সদস্য পোর্টাল" else "Member Portal",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            },
            actions = {
                IconButton(
                    onClick = onToggleLanguage,
                    modifier = Modifier.size(BrandTouchTarget.minimum)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Language,
                        contentDescription = if (isBn) "ভাষা পরিবর্তন করুন" else "Switch language",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = onToggleTheme,
                    modifier = Modifier.size(BrandTouchTarget.minimum)
                ) {
                    Icon(
                        imageVector = if (darkTheme) {
                            Icons.Outlined.LightMode
                        } else {
                            Icons.Outlined.DarkMode
                        },
                        contentDescription = if (isBn) {
                            if (darkTheme) "লাইট থিম" else "ডার্ক থিম"
                        } else {
                            if (darkTheme) "Light theme" else "Dark theme"
                        },
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = onOpenNotifications,
                    modifier = Modifier.size(BrandTouchTarget.minimum)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = if (isBn) "নোটিফিকেশন" else "Notifications",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = onOpenProfile,
                    modifier = Modifier.size(BrandTouchTarget.minimum)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = if (isBn) "প্রোফাইল" else "Profile",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        )
    }
}

@Composable
private fun HomeHeritageHero(
    organizationName: String,
    tagline: String,
    isBn: Boolean,
    onOpenMembership: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.hero),
        color = DeepBurgundy,
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.6f)),
        shadowElevation = BrandElevation.medium
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(DeepBurgundy, RoyalBurgundy)
                    )
                )
        ) {
            // Subtle architectural heritage motif (corner gold hairlines)
            HeritageCornerMotif(
                modifier = Modifier.matchParentSize(),
                color = RoyalGold.copy(alpha = 0.22f)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = BrandSpacing.lg, vertical = BrandSpacing.xl),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
            ) {
                SonatoniEmblem(
                    size = 64.dp,
                    showGoldRing = true,
                    contentDescription = organizationName
                )

                Text(
                    text = tagline,
                    style = MaterialTheme.typography.labelMedium,
                    color = ChampagneSoft,
                    letterSpacing = if (isBn) 0.4.sp else 1.4.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = organizationName,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = WarmIvory,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = if (isBn) {
                        "সুস্বাগতম। একতা, সেবা ও সংস্কৃতির বন্ধনে আমরা একসাথে।"
                    } else {
                        "Welcome. Together through unity, service and culture."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmIvory.copy(alpha = 0.88f),
                    textAlign = TextAlign.Center,
                    lineHeight = if (isBn) 22.sp else 20.sp
                )

                Spacer(modifier = Modifier.height(BrandSpacing.xxs))

                // Honest connection status chip (calm, restrained)
                Surface(
                    shape = RoundedCornerShape(BrandShape.pill),
                    color = Color.Black.copy(alpha = 0.22f),
                    border = BorderStroke(1.dp, ChampagneSoft.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(
                            horizontal = BrandSpacing.sm,
                            vertical = 6.dp
                        ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CloudOff,
                            contentDescription = null,
                            tint = ChampagneSoft,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isBn) {
                                "লাইভ সার্ভার সংযুক্ত নয়"
                            } else {
                                "Backend not connected"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneSoft,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Subtle action entry to Membership hub
                OutlinedButton(
                    onClick = onOpenMembership,
                    modifier = Modifier
                        .padding(top = BrandSpacing.xxs)
                        .heightIn(min = BrandTouchTarget.minimum),
                    shape = RoundedCornerShape(BrandShape.pill),
                    border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.8f))
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Badge,
                        contentDescription = null,
                        tint = ChampagneSoft,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(BrandSpacing.xs))
                    Text(
                        text = if (isBn) "সদস্যপদ ও কার্ড" else "Membership & Card",
                        style = MaterialTheme.typography.labelLarge,
                        color = WarmIvory
                    )
                }
            }
        }
    }
}

@Composable
private fun HeritageCornerMotif(
    modifier: Modifier = Modifier,
    color: Color
) {
    Canvas(modifier = modifier) {
        val inset = 12.dp.toPx()
        val arm = 22.dp.toPx()
        val stroke = 1.dp.toPx()

        // Top-left L accent
        drawLine(color, Offset(inset, inset), Offset(inset + arm, inset), strokeWidth = stroke)
        drawLine(color, Offset(inset, inset), Offset(inset, inset + arm), strokeWidth = stroke)

        // Top-right L accent
        drawLine(
            color,
            Offset(size.width - inset - arm, inset),
            Offset(size.width - inset, inset),
            strokeWidth = stroke
        )
        drawLine(
            color,
            Offset(size.width - inset, inset),
            Offset(size.width - inset, inset + arm),
            strokeWidth = stroke
        )

        // Bottom-left L accent
        drawLine(
            color,
            Offset(inset, size.height - inset),
            Offset(inset + arm, size.height - inset),
            strokeWidth = stroke
        )
        drawLine(
            color,
            Offset(inset, size.height - inset - arm),
            Offset(inset, size.height - inset),
            strokeWidth = stroke
        )

        // Bottom-right L accent
        drawLine(
            color,
            Offset(size.width - inset - arm, size.height - inset),
            Offset(size.width - inset, size.height - inset),
            strokeWidth = stroke
        )
        drawLine(
            color,
            Offset(size.width - inset, size.height - inset - arm),
            Offset(size.width - inset, size.height - inset),
            strokeWidth = stroke
        )

        // Faint top centered diamond accent
        val cx = size.width / 2f
        val dy = inset + 2.dp.toPx()
        val d = 4.dp.toPx()
        val diamond = Path().apply {
            moveTo(cx, dy - d)
            lineTo(cx + d, dy)
            lineTo(cx, dy + d)
            lineTo(cx - d, dy)
            close()
        }
        drawPath(diamond, color = color, style = Stroke(width = stroke))
    }
}

@Composable
private fun HomeSnapshotStrip(
    language: AppLanguage,
    isBn: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.medium),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
        tonalElevation = BrandElevation.flat
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BrandSpacing.md, vertical = BrandSpacing.sm),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.xs)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                homeSnapshotMetrics.forEachIndexed { index, metric ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = BrandSpacing.xxs),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = metric.placeholderValue,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = metric.localizedLabel(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center
                        )
                    }
                    if (index < homeSnapshotMetrics.lastIndex) {
                        VerticalDivider(
                            modifier = Modifier.height(32.dp),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
            )

            Text(
                text = if (isBn) {
                    "যাচাইকৃত ডাটা সংযোগের পর লাইভ পরিসংখ্যান প্রদর্শিত হবে।"
                } else {
                    "Live statistics will appear after a verified backend is connected."
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun HomeSectionHeading(
    title: String,
    subtitle: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (actionLabel != null && onAction != null) {
            TextButton(
                onClick = onAction,
                modifier = Modifier.heightIn(min = BrandTouchTarget.minimum)
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun HomeQuickAccessCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 104.dp),
        shape = RoundedCornerShape(BrandShape.medium),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
        tonalElevation = BrandElevation.flat
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BrandSpacing.md),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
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

                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                    modifier = Modifier.size(18.dp)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun HomeActivitiesPreviewCard(
    isBn: Boolean,
    onOpenEvents: () -> Unit,
    onOpenMeetings: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.large),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)),
        tonalElevation = BrandElevation.flat
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BrandSpacing.md),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarMonth,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(BrandSpacing.xxs)
                ) {
                    Text(
                        text = if (isBn) {
                            "কোনো আসন্ন কার্যক্রম তালিকাভুক্ত নেই"
                        } else {
                            "No upcoming activities listed"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isBn) {
                            "বাস্তব ইভেন্ট ও সভার সময়সূচি ব্যাকএন্ড থেকে যুক্ত হলে এখানে দেখা যাবে।"
                        } else {
                            "Verified events and meeting schedules will appear here when synced from the backend."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
            ) {
                OutlinedButton(
                    onClick = onOpenEvents,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = BrandTouchTarget.minimum),
                    shape = RoundedCornerShape(BrandShape.small),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = if (isBn) "ইভেন্ট" else "Events",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                OutlinedButton(
                    onClick = onOpenMeetings,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = BrandTouchTarget.minimum),
                    shape = RoundedCornerShape(BrandShape.small),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = if (isBn) "সভা" else "Meetings",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeHeritageFooter(
    organizationName: String,
    tagline: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = BrandSpacing.xs),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(BrandSpacing.xs)
    ) {
        OrnamentalDivider(color = RoyalGold.copy(alpha = 0.45f))
        Text(
            text = organizationName,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Text(
            text = tagline,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            textAlign = TextAlign.Center
        )
    }
}

private fun iconForHomeDestination(key: HomeDestinationKey): ImageVector = when (key) {
    HomeDestinationKey.MEMBERSHIP -> Icons.Outlined.Badge
    HomeDestinationKey.NOTICES -> Icons.Outlined.Campaign
    HomeDestinationKey.EVENTS -> Icons.Outlined.CalendarMonth
    HomeDestinationKey.MEMBERS -> Icons.Outlined.Groups2
    HomeDestinationKey.MEETINGS -> Icons.Outlined.Groups
    HomeDestinationKey.GALLERY -> Icons.Outlined.PhotoLibrary
    HomeDestinationKey.FINANCE -> Icons.Outlined.AccountBalanceWallet
    HomeDestinationKey.PUBLIC_PROFILE -> Icons.Outlined.Business
    HomeDestinationKey.PROFILE -> Icons.Outlined.Person
}
