package com.sonatoni.jubosangha.feature.finance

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
import com.sonatoni.jubosangha.core.ui.StatCard
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun DonationsScreen(isBn: Boolean, onBack: () -> Unit) {
    val donations = PreviewData.transactions.filter { it.category == "Donation" || it.type == "IN" }
    ScreenScaffold(title = if (isBn) "দান ব্যবস্থাপনা" else "Donation Management", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); StatCard(if (isBn) "মোট প্রাপ্তি (প্রিভিউ)" else "Total received (preview)", "৳${donations.sumOf { it.amount }.toInt()}") }
            item { SectionTitle(if (isBn) "দান/প্রাপ্তির তালিকা" else "Donations / receipts") }
            items(donations) { t -> InfoCard(if (isBn) t.titleBn else t.titleEn, "৳${t.amount.toInt()} • ${t.date} • ${t.method}\n${t.category}") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
