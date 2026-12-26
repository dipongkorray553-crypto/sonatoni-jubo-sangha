package com.sonatoni.jubosangha.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Groups2
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Info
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
import com.sonatoni.jubosangha.core.ui.OrganizationHero
import com.sonatoni.jubosangha.core.ui.PremiumEmptyState
import com.sonatoni.jubosangha.core.ui.PremiumHeader
import com.sonatoni.jubosangha.core.ui.QuickActionTile
import com.sonatoni.jubosangha.core.ui.SectionHeader
import com.sonatoni.jubosangha.core.ui.StatisticTile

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
    val unavailable = if (isBn) "পাওয়া যায়নি" else "Unavailable"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(if (isBn) "সোনাতনী যুব সংঘ" else "Sonatoni Youth Association", style = MaterialTheme.typography.titleMedium)
                        Text(if (isBn) "সদস্য পোর্টাল" else "Member portal", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                actions = {
                    IconButton(onClick = onToggleLanguage, modifier = Modifier.size(48.dp)) { Icon(Icons.Outlined.Language, contentDescription = "Language") }
                    IconButton(onClick = onToggleTheme, modifier = Modifier.size(48.dp)) { Icon(if (state.darkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode, contentDescription = "Theme") }
                    IconButton(onClick = onOpenNotifications, modifier = Modifier.size(48.dp)) { Icon(Icons.Outlined.Notifications, contentDescription = "Notifications") }
                    IconButton(onClick = onOpenProfile, modifier = Modifier.size(48.dp)) { Icon(Icons.Outlined.Person, contentDescription = "Profile") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                PremiumHeader(
                    eyebrow = if (isBn) "দৈনিক সংক্ষেপ" else "Daily overview",
                    title = if (isBn) "আপনাকে শুভেচ্ছা" else "Welcome",
                    subtitle = if (isBn) "তথ্যগুলো প্রকৃত ডাটা সংযোগের পর এখানে আসবে" else "Live organization information will appear after data connection",
                    trailing = null
                )
            }

            item {
                OrganizationHero(
                    titleBn = state.organizationNameBn,
                    titleEn = state.organizationNameEn,
                    isBn = isBn,
                    badge = if (isBn) "কোনো সার্ভার সংযুক্ত নয়" else "No server connected"
                )
            }

            item {
                SectionHeader(if (isBn) "প্রাতিষ্ঠানিক পরিসংখ্যান" else "Organization statistics", if (isBn) "প্রকৃত ডাটাসেটের পর পরিসংখ্যান" else "Statistics require a verified data source", if (isBn) "লাইভ নয়" else "NOT LIVE")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatisticTile(if (isBn) "মোট সদস্য" else "Total members", Icons.Outlined.Groups, Maroon, unavailable, Modifier.weight(1f), onOpenMembers)
                    StatisticTile(if (isBn) "সক্রিয় সদস্য" else "Active members", Icons.Outlined.VerifiedUser, SuccessGreen, unavailable, Modifier.weight(1f), onOpenMembers)
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatisticTile(if (isBn) "অপেক্ষমাণ আবেদন" else "Pending applications", Icons.Outlined.Campaign, Saffron, unavailable, Modifier.weight(1f), onOpenApplications)
                    StatisticTile(if (isBn) "মোট অনুদান" else "Total donations", Icons.Outlined.AccountBalanceWallet, Gold, unavailable, Modifier.weight(1f), onOpenFinance)
                }
            }

            item {
                SectionHeader(if (isBn) "দ্রুত কার্যক্রম" else "Quick actions", if (isBn) "প্রয়োজনীয় সেকশনগুলোয় যাত্রা" else "Navigate to essential areas")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile(if (isBn) "সদস্য" else "Members", if (isBn) "তালিকা" else "Directory", Icons.Outlined.Groups2, Maroon, onOpenMembers, Modifier.weight(1f))
                    QuickActionTile(if (isBn) "নোটিশ" else "Notices", if (isBn) "ঘোষণা" else "Updates", Icons.Outlined.Campaign, Saffron, onOpenNotices, Modifier.weight(1f))
                    QuickActionTile(if (isBn) "ইভেন্ট" else "Events", if (isBn) "ক্যালেন্ডার" else "Calendar", Icons.Outlined.CalendarMonth, Gold, onOpenEvents, Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickActionTile(if (isBn) "সভা" else "Meetings", if (isBn) "সময়সূচি" else "Schedule", Icons.Outlined.Groups, SuccessGreen, onOpenMeetings, Modifier.weight(1f))
                    QuickActionTile(if (isBn) "গ্যালারি" else "Gallery", if (isBn) "মিডিয়া" else "Media", Icons.Outlined.PhotoLibrary, Saffron, onOpenGallery, Modifier.weight(1f))
                    QuickActionTile(if (isBn) "প্রোফাইল" else "Profile", if (isBn) "সংগঠন" else "Organization", Icons.Outlined.Business, Maroon, onOpenPublicProfile, Modifier.weight(1f))
                }
            }

            item {
                SectionHeader(if (isBn) "আর্থিক সারসংক্ষেপ" else "Financial overview", if (isBn) "ব্যাকএন্ড প্রত্যয়িত লেনদেন প্রয়োজন" else "Verified transactions required")
                QuickActionTile(if (isBn) "আয় • ব্যয় • নিট" else "Income • Expense • Net", unavailable, Icons.Outlined.AccountBalanceWallet, Gold, onOpenFinance, Modifier.fillMaxWidth())
            }

            item {
                SectionHeader(if (isBn) "আসন্ন ইভেন্ট" else "Upcoming events")
                PremiumEmptyState(Icons.Outlined.CalendarMonth, if (isBn) "কোনো ইভেন্ট ডাটা নেই" else "No event data", if (isBn) "প্রকৃত ইভেন্ট ব্যাকএন্ডে পৌঁছালে এখানে দেখাবে।" else "Verified events will appear here after backend connection.")
            }

            item {
                SectionHeader(if (isBn) "সর্বশেষ নোটিশ" else "Latest notices")
                PremiumEmptyState(Icons.Outlined.Info, if (isBn) "কোনো নোটিশ ডাটা নেই" else "No notices available", if (isBn) "প্রকাশিত নোটিশ ডাটাবেসে আসলেই এখানে দেখাবে।" else "Published notices from a real data source will appear here.")
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
