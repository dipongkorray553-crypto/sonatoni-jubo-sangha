package com.sonatoni.jubosangha.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.Gold
import com.sonatoni.jubosangha.core.designsystem.Maroon
import com.sonatoni.jubosangha.core.designsystem.Saffron
import com.sonatoni.jubosangha.core.designsystem.SuccessGreen
import com.sonatoni.jubosangha.core.ui.ActionChip
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.HeroBanner
import com.sonatoni.jubosangha.core.ui.SectionTitle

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
    onOpenApplications: () -> Unit,
    onOpenPublicProfile: () -> Unit
) {
    val isBn = state.language == AppLanguage.BN
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(if (isBn) state.organizationNameBn else state.organizationNameEn, style = MaterialTheme.typography.titleLarge)
                        Text(if (isBn) "প্রিমিয়াম সংগঠন ড্যাশবোর্ড" else "Premium organization dashboard", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                actions = {
                    IconButton(onClick = onToggleLanguage) { Icon(Icons.Outlined.Language, contentDescription = "Language") }
                    IconButton(onClick = onToggleTheme) { Icon(if (state.darkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode, contentDescription = "Theme") }
                    IconButton(onClick = onOpenNotifications) { Icon(Icons.Outlined.Notifications, contentDescription = "Notifications") }
                    IconButton(onClick = onOpenProfile) { Icon(Icons.Outlined.Person, contentDescription = "Profile") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                HeroBanner(
                    title = if (isBn) state.organizationNameBn else state.organizationNameEn,
                    subtitle = if (isBn) state.taglineBn else state.taglineEn,
                    badge = if (isBn) "ব্যাকএন্ড সংযোগ প্রয়োজন" else "Backend connection required"
                )
            }

            item {
                SectionTitle(if (isBn) "দ্রুত সংক্ষেপ" else "At a glance")
                BackendRequiredState(isBn)
            }

            item {
                SectionTitle(if (isBn) "দ্রুত অ্যাকশন" else "Quick actions")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    ActionChip(if (isBn) "সদস্য" else "Members", onOpenMembers)
                    ActionChip(if (isBn) "নোটিশ" else "Notices", onOpenNotices)
                    ActionChip(if (isBn) "ইভেন্ট" else "Events", onOpenEvents)
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    ActionChip(if (isBn) "সভা" else "Meetings", onOpenMeetings)
                    ActionChip(if (isBn) "গ্যালারি" else "Gallery", onOpenGallery)
                    ActionChip(if (isBn) "প্রোফাইল" else "Org profile", onOpenPublicProfile)
                }
            }

            item {
                SectionTitle(if (isBn) "আসন্ন ইভেন্ট" else "Upcoming events")
                BackendRequiredState(isBn)
            }

            item {
                SectionTitle(if (isBn) "সর্বশেষ নোটিশ" else "Latest notices")
                BackendRequiredState(isBn)
            }

            item {
                SectionTitle(if (isBn) "সাম্প্রতিক কার্যক্রম" else "Recent activities")
                BackendRequiredState(isBn)
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
