package com.sonatoni.jubosangha.feature.more

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.HowToReg
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material.icons.outlined.MonetizationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.navigation.Routes
import com.sonatoni.jubosangha.core.ui.PremiumHeader
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

private data class ModuleItem(val titleBn: String, val titleEn: String, val route: String, val icon: ImageVector, val accent: Color)

@Composable
fun MoreScreen(
    isBn: Boolean,
    onOpen: (String) -> Unit,
    onBack: (() -> Unit)? = null
) {
    val organization = listOf(
        ModuleItem("সদস্য", "Members", Routes.MEMBERS, Icons.Outlined.Groups, Color(0xFF591D2B)),
        ModuleItem("সদস্য আবেদন", "Applications", Routes.MEMBERSHIP_APPLICATION, Icons.Outlined.HowToReg, Color(0xFFB85C27)),
        ModuleItem("নোটিশ", "Notices", Routes.NOTICES, Icons.Outlined.Article, Color(0xFFD4AF37)),
        ModuleItem("ইভেন্ট", "Events", Routes.EVENTS, Icons.Outlined.CalendarMonth, Color(0xFF7C2638)),
        ModuleItem("সভা", "Meetings", Routes.MEETINGS, Icons.Outlined.Group, Color(0xFF376A89))
    )
    val finance = listOf(
        ModuleItem("দান", "Donations", Routes.DONATIONS, Icons.Outlined.VolunteerActivism, Color(0xFFB85C27)),
        ModuleItem("আয়-ব্যয়", "Income & expense", Routes.INCOME_EXPENSE, Icons.Outlined.MonetizationOn, Color(0xFF591D2B)),
        ModuleItem("ডিজিটাল রসিদ", "Receipts", Routes.RECEIPT, Icons.Outlined.ReceiptLong, Color(0xFFD4AF37)),
        ModuleItem("আর্থিক রিপোর্ট", "Reports", Routes.REPORTS, Icons.Outlined.BarChart, Color(0xFF376A89))
    )
    val media = listOf(
        ModuleItem("গ্যালারি", "Gallery", Routes.GALLERY, Icons.Outlined.Image, Color(0xFFB85C27)),
        ModuleItem("নোটিফিকেশন", "Notifications", Routes.NOTIFICATIONS, Icons.Outlined.Notifications, Color(0xFFD4AF37))
    )
    val account = listOf(
        ModuleItem("প্রোফাইল", "Profile", Routes.PROFILE, Icons.Outlined.Person, Color(0xFF591D2B)),
        ModuleItem("সেটিংস", "Settings", Routes.SETTINGS, Icons.Outlined.Settings, Color(0xFF376A89))
    )

    ScreenScaffold(title = if (isBn) "সব মডিউল" else "Modules", onBack = onBack) {
        LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                PremiumHeader(
                    eyebrow = if (isBn) "কর্মস্থল" else "Workspace",
                    title = if (isBn) "সংগঠনের সকল সেবা" else "Organization modules",
                    subtitle = if (isBn) "ক্যাটাগরি অনুযায়ী দ্রুত নেভিগেশন" else "Navigate by organized categories"
                )
            }
            item { ModuleCategory(isBn, if (isBn) "সংগঠন" else "Organization", organization, onOpen) }
            item { ModuleCategory(isBn, if (isBn) "অর্থ ও হিসাব" else "Finance", finance, onOpen) }
            item { ModuleCategory(isBn, if (isBn) "মিডিয়া ও যোগাযোগ" else "Media & communication", media, onOpen) }
            item { ModuleCategory(isBn, if (isBn) "অ্যাকাউন্ট" else "Account", account, onOpen) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun ModuleCategory(isBn: Boolean, title: String, items: List<ModuleItem>, onOpen: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        val chunked = items.chunked(2)
        chunked.forEach { pair ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { item ->
                    ModuleTile(item = item, title = if (isBn) item.titleBn else item.titleEn, onClick = { onOpen(item.route) }, modifier = Modifier.weight(1f))
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ModuleTile(item: ModuleItem, title: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.height(112.dp), onClick = onClick, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.Top) {
            androidx.compose.foundation.layout.Box(modifier = Modifier.size(42.dp).background(item.accent.copy(alpha = 0.14f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                Icon(item.icon, contentDescription = null, tint = item.accent, modifier = Modifier.size(21.dp))
            }
            Spacer(Modifier.width(10.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        }
    }
}
