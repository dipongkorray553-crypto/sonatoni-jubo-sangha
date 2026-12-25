package com.sonatoni.jubosangha.feature.finance

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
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
fun FinanceScreen(isBn: Boolean, onBack: () -> Unit, onDonations: () -> Unit, onIncomeExpense: () -> Unit, onReceipt: () -> Unit, onReports: () -> Unit) {
    ScreenScaffold(title = if (isBn) "আর্থিক ব্যবস্থাপনা" else "Finance Management", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard(if (isBn) "আয়" else "Income", "৳${PreviewData.totalIncome.toInt()}", Modifier.weight(1f))
                    StatCard(if (isBn) "ব্যয়" else "Expense", "৳${PreviewData.totalExpense.toInt()}", Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard(if (isBn) "নিট ব্যালেন্স" else "Net balance", "৳${PreviewData.netBalance.toInt()}", Modifier.weight(1f))
                    StatCard(if (isBn) "দান" else "Donations", "৳${PreviewData.totalDonations.toInt()}", Modifier.weight(1f))
                }
            }
            item { SectionTitle(if (isBn) "মডিউল" else "Modules") }
            item { InfoCard(if (isBn) "দান ব্যবস্থাপনা" else "Donation Management", if (isBn) "দান রেকর্ড ও দাতা তথ্য (প্রিভিউ)" else "Donation records and donor info (preview)", onClick = onDonations) }
            item { InfoCard(if (isBn) "আয়-ব্যয়" else "Income & Expense", if (isBn) "লেনদেন তালিকা ও ব্যালেন্স" else "Transaction list and balance", onClick = onIncomeExpense) }
            item { InfoCard(if (isBn) "ডিজিটাল রসিদ" else "Digital Receipt", if (isBn) "রসিদ প্রিভিউ" else "Receipt preview", onClick = onReceipt) }
            item { InfoCard(if (isBn) "আর্থিক রিপোর্ট" else "Financial Analytics & Reports", if (isBn) "চার্ট ও সারসংক্ষেপ" else "Charts and summary", onClick = onReports) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
