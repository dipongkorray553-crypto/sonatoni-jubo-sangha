package com.sonatoni.jubosangha.feature.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.navigation.Routes
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.core.ui.StatCard
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun AdminDashboardScreen(isBn: Boolean, onBack: () -> Unit, onOpen: (String) -> Unit) {
    ScreenScaffold(title = if (isBn) "এডমিন ড্যাশবোর্ড" else "Admin Dashboard", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) "প্রশাসনিক সারসংক্ষেপ" else "Admin overview") }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard(if (isBn) "অপেক্ষমাণ আবেদন" else "Pending", PreviewData.pendingApplications.toString(), Modifier.weight(1f), onClick = { onOpen(Routes.APPLICATION_APPROVAL) })
                    StatCard(if (isBn) "সদস্য" else "Members", PreviewData.totalMembers.toString(), Modifier.weight(1f), onClick = { onOpen(Routes.MEMBERS) })
                }
            }
            item { SectionTitle(if (isBn) "দ্রুত ব্যবস্থাপনা" else "Quick management") }
            item { InfoCard(if (isBn) "আবেদন অনুমোদন" else "Application approval", if (isBn) "সদস্য আবেদন পর্যালোচনা" else "Review membership applications", onClick = { onOpen(Routes.APPLICATION_APPROVAL) }) }
            item { InfoCard(if (isBn) "কমিটি ব্যবস্থাপনা" else "Committee management", if (isBn) "ভূমিকা ও দায়িত্ব" else "Roles and responsibilities", onClick = { onOpen(Routes.COMMITTEE) }) }
            item { InfoCard(if (isBn) "নোটিশ প্রকাশ" else "Notices", if (isBn) "নোটিশ তালিকা/ব্যবস্থাপনা" else "Notice list/management", onClick = { onOpen(Routes.NOTICES) }) }
            item { InfoCard(if (isBn) "আর্থিক রিপোর্ট" else "Financial reports", if (isBn) "আয়-ব্যয় সারসংক্ষেপ" else "Income/expense summary", onClick = { onOpen(Routes.REPORTS) }) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
