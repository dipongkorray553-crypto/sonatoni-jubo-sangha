package com.sonatoni.jubosangha.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.MemberSectionListRow
import com.sonatoni.jubosangha.core.ui.OrnamentalDivider

/**
 * Root member Profile destination without a nested Scaffold.
 * Keeps honest backend-required state while exposing all member-facing shortcuts
 * so no destination becomes unreachable after removing legacy bottom tabs.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    isBn: Boolean,
    onBack: (() -> Unit)? = null,
    onOpenSettings: () -> Unit = {},
    onOpenNotifications: () -> Unit = {},
    onOpenDonations: () -> Unit = {},
    onOpenFinance: () -> Unit = {},
    onOpenPublicProfile: () -> Unit = {},
    onOpenGallery: () -> Unit = {},
    onOpenMore: () -> Unit = {},
    onOpenMemberLogin: () -> Unit = {},
    onOpenMemberRegister: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (isBn) "প্রোফাইল" else "Profile",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (isBn) "অ্যাকাউন্ট ও অ্যাপ সেবা" else "Account and app services",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            navigationIcon = {
                if (onBack != null) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(BrandTouchTarget.minimum)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = if (isBn) "ফিরে যান" else "Back"
                        )
                    }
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
                BackendRequiredState(isBn)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
                ) {
                    Button(
                        onClick = onOpenMemberLogin,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = BrandTouchTarget.minimum)
                    ) {
                        Text(
                            text = if (isBn) "লগইন" else "Login",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    OutlinedButton(
                        onClick = onOpenMemberRegister,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = BrandTouchTarget.minimum)
                    ) {
                        Text(
                            text = if (isBn) "নিবন্ধন" else "Register",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }

            item { OrnamentalDivider() }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Notifications,
                    title = if (isBn) "নোটিফিকেশন" else "Notifications",
                    subtitle = if (isBn) "ঘোষণা ও আপডেট বার্তা" else "Announcements and updates",
                    onClick = onOpenNotifications
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.VolunteerActivism,
                    title = if (isBn) "অনুদান" else "Donations",
                    subtitle = if (isBn) "স্বেচ্ছামূলক সহযোগিতা ও তথ্য" else "Voluntary support and info",
                    onClick = onOpenDonations
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.AccountBalanceWallet,
                    title = if (isBn) "আর্থিক স্বচ্ছতা" else "Financial Transparency",
                    subtitle = if (isBn) "আয়, ব্যয় ও প্রকাশযোগ্য রিপোর্ট" else "Income, expense and public reports",
                    onClick = onOpenFinance
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.PhotoLibrary,
                    title = if (isBn) "গ্যালারি" else "Gallery",
                    subtitle = if (isBn) "সংগঠনের ছবি ও মিডিয়া" else "Photos and media",
                    onClick = onOpenGallery
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Business,
                    title = if (isBn) "সংগঠন পরিচিতি" else "Organization Profile",
                    subtitle = if (isBn) "মিশন, ভিশন ও কার্যক্রম" else "Mission, vision and activities",
                    onClick = onOpenPublicProfile
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Settings,
                    title = if (isBn) "সেটিংস" else "Settings",
                    subtitle = if (isBn) "ভাষা ও থিম পছন্দ" else "Language and theme preferences",
                    onClick = onOpenSettings
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.GridView,
                    title = if (isBn) "সব মডিউল" else "All Modules",
                    subtitle = if (isBn) "অন্যান্য সদস্য সেবা ও রসিদ" else "Additional member services and receipts",
                    onClick = onOpenMore
                )
            }
        }
    }
}
