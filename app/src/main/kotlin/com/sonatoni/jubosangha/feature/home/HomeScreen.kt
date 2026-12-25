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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Event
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.Gold
import com.sonatoni.jubosangha.core.designsystem.Maroon
import com.sonatoni.jubosangha.core.designsystem.Saffron
import com.sonatoni.jubosangha.core.designsystem.SuccessGreen
import com.sonatoni.jubosangha.core.ui.ActionChip
import com.sonatoni.jubosangha.core.ui.HeroBanner
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.core.ui.StatCard
import com.sonatoni.jubosangha.data.preview.PreviewData
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
    val date = SimpleDateFormat("EEEE, dd MMMM yyyy", if (isBn) Locale("bn", "BD") else Locale.ENGLISH).format(Date())
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Column { Text(if (isBn) state.organizationNameBn else state.organizationNameEn, style = MaterialTheme.typography.titleLarge); Text(if (isBn) "প্রিমিয়াম সংগঠন ড্যাশবোর্ড" else "Premium organization dashboard", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant) } },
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
                PreviewBadge(isBn)
                Spacer(Modifier.height(8.dp))
                HeroBanner(
                    title = if (isBn) state.organizationNameBn else state.organizationNameEn,
                    subtitle = if (isBn) state.taglineBn else state.taglineEn,
                    badge = if (isBn) "আজ: $date" else "Today: $date"
                )
            }
            item {
                SectionTitle(if (isBn) "দ্রুত সংক্ষেপ" else "At a glance", if (isBn) "সংগঠনের মূল তথ্য এক নজরে" else "Key organization metrics")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard(if (isBn) "মোট সদস্য" else "Total members", state.totalMembers.toString(), Modifier.weight(1f), Maroon, Icons.Outlined.Groups, onOpenMembers)
                    StatCard(if (isBn) "সক্রিয় সদস্য" else "Active members", state.activeMembers.toString(), Modifier.weight(1f), SuccessGreen, Icons.Outlined.VerifiedUser, onOpenMembers)
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard(if (isBn) "অপেক্ষমাণ আবেদন" else "Pending applications", state.pendingApplications.toString(), Modifier.weight(1f), Saffron, Icons.Outlined.Campaign, onOpenApplications)
                    StatCard(if (isBn) "মোট দান" else "Total donations", "৳${state.totalDonations.toInt()}", Modifier.weight(1f), Gold, Icons.Outlined.AccountBalanceWallet, onOpenFinance)
                }
            }
            item {
                SectionTitle(if (isBn) "আর্থিক সারসংক্ষেপ" else "Financial summary", if (isBn) "প্রিভিউ মাসিক হিসাব" else "Preview monthly overview")
                InfoCard(
                    if (isBn) "মাসিক আয় / ব্যয়" else "Monthly income / expense",
                    if (isBn) "আয়: ৳${state.monthlyIncome.toInt()}   •   ব্যয়: ৳${state.monthlyExpense.toInt()}\nনিট: ৳${(state.monthlyIncome - state.monthlyExpense).toInt()}" else "Income: ৳${state.monthlyIncome.toInt()}   •   Expense: ৳${state.monthlyExpense.toInt()}\nNet: ৳${(state.monthlyIncome - state.monthlyExpense).toInt()}",
                    onClick = onOpenFinance
                )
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
            item { SectionTitle(if (isBn) "আসন্ন ইভেন্ট" else "Upcoming events") }
            items(PreviewData.events.filter { it.status == "Upcoming" }.take(2)) { ev ->
                InfoCard(if (isBn) ev.titleBn else ev.titleEn, "${ev.date} • ${ev.time} • ${ev.location}", onClick = onOpenEvents)
            }
            item { SectionTitle(if (isBn) "সর্বশেষ নোটিশ" else "Latest notices") }
            items(PreviewData.notices.take(2)) { n ->
                InfoCard(if (isBn) n.titleBn else n.titleEn, "${n.date} • ${n.category}", onClick = onOpenNotices)
            }
            item { SectionTitle(if (isBn) "সাম্প্রতিক কার্যক্রম" else "Recent activities") }
            items(PreviewData.activities.take(3)) { a ->
                InfoCard(if (isBn) a.titleBn else a.titleEn, a.time)
            }
            item {
                SectionTitle(if (isBn) "কমিটি হাইলাইট" else "Committee highlights")
                InfoCard(
                    if (isBn) "কার্যনির্বাহী কমিটি" else "Executive committee",
                    if (isBn) "সভাপতি: রফিকুল ইসলাম • সাধারণ সম্পাদক: নাসরিন আক্তার • কোষাধ্যক্ষ: কামাল হোসেন" else "President: Rafiqul Islam • General Secretary: Nasrin Akter • Treasurer: Kamal Hossain",
                    onClick = onOpenPublicProfile
                )
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
