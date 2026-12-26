package com.sonatoni.jubosangha.feature.more

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.navigation.Routes
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle

data class MoreItem(val titleBn: String, val titleEn: String, val bodyBn: String, val bodyEn: String, val route: String)

@Composable
fun MoreScreen(isBn: Boolean, onOpen: (String) -> Unit) {
    val items = listOf(
        MoreItem("সাংগঠনিক প্রোফাইল","Public Organization Profile","সংগঠন পরিচিতি, মিশন ও কমিটি","Organization info, mission and committee", Routes.PUBLIC_PROFILE),
        MoreItem("সদস্য লগইন","Member Login","সদস্য সাইন-ইন UI — ব্যাকএন্ড সংযুক্ত নয়","Member sign-in UI — backend not connected", Routes.MEMBER_LOGIN),
        MoreItem("অ্যাডমিন লগইন","Admin Login","নিরাপদ প্রশাসনিক লগইন UI — ব্যাকএন্ড সংযুক্ত নয়","Secure admin login UI — backend not connected", Routes.ADMIN_LOGIN),
        MoreItem("কমিটি ব্যবস্থাপনা","Committee Management","কমিটির ভূমিকা ও দায়িত্ব","Committee roles and responsibilities", Routes.COMMITTEE),
        MoreItem("নোটিশ ও ঘোষণা","Notices & Announcements","সকল নোটিশ ও আপডেট","All notices and updates", Routes.NOTICES),
        MoreItem("ইভেন্ট ব্যবস্থাপনা","Event Management","ইভেন্ট তালিকা ও নিবন্ধন","Event list and registration", Routes.EVENTS),
        MoreItem("সভা ও উপস্থিতি","Meetings & Attendance","সভা সময়সূচি ও উপস্থিতি","Meeting schedule and attendance", Routes.MEETINGS),
        MoreItem("দান ব্যবস্থাপনা","Donation Management","দান রেকর্ড ও সারসংক্ষেপ","Donation records and summary", Routes.DONATIONS),
        MoreItem("আয়-ব্যয়","Income & Expense","লেনদেন তালিকা ও ব্যালেন্স","Transaction list and balance", Routes.INCOME_EXPENSE),
        MoreItem("ডিজিটাল রসিদ","Digital Receipt","রসিদ প্রিভিউ/জেনারেশন","Receipt preview/generation", Routes.RECEIPT),
        MoreItem("আর্থিক রিপোর্ট","Financial Analytics & Reports","চার্ট ও রিপোর্ট সারাংশ","Charts and report summary", Routes.REPORTS),
        MoreItem("গ্যালারি ও মিডিয়া","Gallery & Media","ছবি ও মিডিয়া সংগ্রহ","Photo and media collection", Routes.GALLERY),
        MoreItem("নোটিফিকেশন","Notifications","আপডেট ও সতর্কতা","Updates and alerts", Routes.NOTIFICATIONS),
        MoreItem("প্রোফাইল","User Profile","ব্যবহারকারী প্রোফাইল","User profile", Routes.PROFILE),
        MoreItem("এডমিন ড্যাশবোর্ড","Admin Dashboard","প্রশাসনিক সারসংক্ষেপ","Administrative overview", Routes.ADMIN),
        MoreItem("সেটিংস","Settings","থিম, ভাষা ও অ্যাপ তথ্য","Theme, language and app info", Routes.SETTINGS)
    )
    ScreenScaffold(title = if (isBn) "সব মডিউল" else "All Modules") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); Text(if (isBn) "সংগঠনের সব স্ক্রিন ও মডিউল" else "All organization screens and modules", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            items(items) { item -> InfoCard(if (isBn) item.titleBn else item.titleEn, if (isBn) item.bodyBn else item.bodyEn, onClick = { onOpen(item.route) }) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
