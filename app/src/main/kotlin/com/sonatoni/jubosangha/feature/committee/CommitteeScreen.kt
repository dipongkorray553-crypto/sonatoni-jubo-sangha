package com.sonatoni.jubosangha.feature.committee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun CommitteeScreen(isBn: Boolean, onBack: () -> Unit) {
    val committee = PreviewData.members.filter { it.role != "সদস্য" }
    ScreenScaffold(title = if (isBn) "কমিটি ব্যবস্থাপনা" else "Committee Management", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) "কার্যনির্বাহী কমিটি" else "Executive committee", if (isBn) "ভূমিকা ও দায়িত্ব (প্রিভিউ)" else "Roles and responsibilities (preview)") }
            items(committee) { m ->
                InfoCard(if (isBn) m.nameBn else m.nameEn, "${m.role}\n${m.phone} • ${m.area}")
            }
            item { SectionTitle(if (isBn) "দায়িত্ব নীতি" else "Role policy") }
            item { InfoCard(if (isBn) "ভূমিকা-ভিত্তিক অ্যাক্সেস" else "Role-based access", if (isBn) "অ্যাডমিন, কোষাধ্যক্ষ, সম্পাদক ও সাধারণ সদস্যের ভিন্ন অনুমতি Phase 3-এ যুক্ত হবে।" else "Admin, Treasurer, Secretary and Member permissions will be added in Phase 3.") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
