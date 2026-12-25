package com.sonatoni.jubosangha.feature.finance

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.ActionChip
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun IncomeExpenseScreen(isBn: Boolean, onBack: () -> Unit) {
    var filter by remember { mutableStateOf("All") }
    val list = PreviewData.transactions.filter { filter == "All" || it.type == filter }
    ScreenScaffold(title = if (isBn) "আয় ও ব্যয়" else "Income & Expense", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf("All","IN","OUT").forEach { f -> ActionChip(if (isBn) when(f){ "All"->"সব"; "IN"->"আয়"; else->"ব্যয়"} else f, { filter = f }, selected = filter==f) } } }
            items(list) { t -> InfoCard((if (t.type=="IN") "+ " else "- ") + "৳${t.amount.toInt()} • " + (if (isBn) t.titleBn else t.titleEn), "${t.date} • ${t.category} • ${t.method}") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
