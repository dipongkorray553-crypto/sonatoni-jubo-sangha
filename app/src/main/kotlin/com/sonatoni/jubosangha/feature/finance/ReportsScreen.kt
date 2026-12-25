package com.sonatoni.jubosangha.feature.finance

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.Maroon
import com.sonatoni.jubosangha.core.designsystem.Saffron
import com.sonatoni.jubosangha.core.designsystem.SuccessGreen
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun ReportsScreen(isBn: Boolean, onBack: () -> Unit) {
    val income = PreviewData.totalIncome
    val expense = PreviewData.totalExpense
    val max = maxOf(income, expense, 1.0)
    ScreenScaffold(title = if (isBn) "আর্থিক রিপোর্ট" else "Financial Analytics & Reports", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) "মাসিক সারসংক্ষেপ" else "Monthly summary", if (isBn) "প্রিভিউ ডাটা ভিত্তিক" else "Based on preview data") }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(if (isBn) "আয় বনাম ব্যয়" else "Income vs Expense", style = MaterialTheme.typography.titleMedium)
                        BarRow(if (isBn) "আয়" else "Income", income, max, SuccessGreen)
                        BarRow(if (isBn) "ব্যয়" else "Expense", expense, max, Maroon)
                        BarRow(if (isBn) "নিট" else "Net", PreviewData.netBalance, max, Saffron)
                    }
                }
            }
            item {
                SectionTitle(if (isBn) "রিপোর্ট নোট" else "Report notes")
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Text(
                        if (isBn) "এই চার্ট ও রিপোর্ট প্রিভিউ ডাটার উপর ভিত্তি করে। Phase 6-এ বাস্তব লেনদেন, ফিল্টার, এক্সপোর্ট এবং যাচাইকৃত আর্থিক রিপোর্ট যুক্ত হবে।"
                        else "This chart and report are based on preview data. Real transactions, filters, exports, and verified financial reports will be added in Phase 6.",
                        modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun BarRow(label: String, value: Double, max: Double, color: androidx.compose.ui.graphics.Color) {
    val fraction = (value / max).toFloat().coerceIn(0.05f, 1f)
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text("৳${value.toInt()}", style = MaterialTheme.typography.labelLarge)
        }
        Spacer(Modifier.height(6.dp))
        Box(Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(999.dp)).background(MaterialTheme.colorScheme.surfaceVariant)) {
            Box(Modifier.fillMaxWidth(fraction).height(10.dp).clip(RoundedCornerShape(999.dp)).background(color))
        }
    }
}
