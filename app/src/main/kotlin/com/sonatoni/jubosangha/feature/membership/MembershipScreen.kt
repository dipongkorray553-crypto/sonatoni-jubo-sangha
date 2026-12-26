package com.sonatoni.jubosangha.feature.membership

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.HowToReg
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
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
 * Root member hub for Membership status preview, application, directory, committee, and org info.
 * Contains no admin/approval links and renders no fake member ID or QR code.
 * Full Digital Membership Card polish is planned for Phase C4.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MembershipScreen(
    isBn: Boolean,
    onOpenApplication: () -> Unit,
    onOpenMembers: () -> Unit,
    onOpenCommittee: () -> Unit,
    onOpenPublicProfile: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (isBn) "সদস্যপদ" else "Membership",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (isBn) "কার্ড, আবেদন ও সদস্য পরিচিতি" else "Card, application and directory",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(
                horizontal = BrandSpacing.md,
                vertical = BrandSpacing.sm
            ),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            item {
                MembershipCardPlaceholder(isBn = isBn)
            }

            item {
                HonestStatusBanner(
                    title = if (isBn) "যাচাইকৃত সদস্যপদ তথ্য উপলব্ধ নয়" else "Verified membership unavailable",
                    body = if (isBn) {
                        "ডিজিটাল কার্ড, সদস্য আইডি ও আবেদনের অবস্থা কেবল বাস্তব ব্যাকএন্ড সংযোগের পর দেখানো হবে।"
                    } else {
                        "Digital membership card details, member ID and application status require a verified backend connection."
                    },
                    tone = StatusBannerTone.BackendRequired
                )
            }

            item { OrnamentalDivider() }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.HowToReg,
                    title = if (isBn) "সদস্যপদ আবেদন" else "Apply for Membership",
                    subtitle = if (isBn) "নতুন সদস্য হওয়ার আবেদন ফর্ম" else "Submit a new membership request",
                    onClick = onOpenApplication
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Group,
                    title = if (isBn) "সদস্য তালিকা" else "Member Directory",
                    subtitle = if (isBn) "নিবন্ধিত সদস্যদের পরিচিতি" else "Browse registered members",
                    onClick = onOpenMembers
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Badge,
                    title = if (isBn) "কমিটি" else "Committee",
                    subtitle = if (isBn) "কার্যনির্বাহী কমিটির তথ্য" else "Executive committee overview",
                    onClick = onOpenCommittee
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Business,
                    title = if (isBn) "সংগঠন পরিচিতি" else "Organization Profile",
                    subtitle = if (isBn) "আমাদের লক্ষ্য, উদ্দেশ্য ও কার্যক্রম" else "Mission, vision and activities",
                    onClick = onOpenPublicProfile
                )
            }
        }
    }
}

@Composable
private fun MembershipCardPlaceholder(isBn: Boolean) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.hero),
        color = DeepBurgundy,
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.65f)),
        shadowElevation = 4.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(DeepBurgundy, RoyalBurgundy)
                    )
                )
                .padding(BrandSpacing.lg)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(BrandSpacing.md)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
                ) {
                    SonatoniEmblem(
                        size = 48.dp,
                        showGoldRing = true,
                        contentDescription = if (isBn) "সোনাতনী যুব সংঘ" else "Sonatoni Youth Association"
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) "সোনাতনী যুব সংঘ" else "Sonatoni Youth Association",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = WarmIvory
                        )
                        Text(
                            text = if (isBn) "সদস্যপদ কার্ড" else "MEMBER CARD",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneSoft
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = if (isBn) "সদস্য আইডি" else "Member ID",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneSoft.copy(alpha = 0.85f)
                        )
                        Text(
                            text = "—",
                            style = MaterialTheme.typography.titleMedium,
                            color = WarmIvory
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = if (isBn) "অবস্থা" else "Status",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneSoft.copy(alpha = 0.85f)
                        )
                        Text(
                            text = if (isBn) "যাচাই বাকি" else "Pending backend",
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmIvory
                        )
                    }
                }
            }
        }
    }
}
