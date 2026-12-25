package com.sonatoni.jubosangha.feature.events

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
fun EventsScreen(isBn: Boolean, onBack: () -> Unit, onOpen: (String) -> Unit) {
    var filter by remember { mutableStateOf("All") }
    val filters = listOf("All","Upcoming","Completed")
    val list = PreviewData.events.filter { filter == "All" || it.status == filter }
    ScreenScaffold(title = if (isBn) "ইভেন্ট ব্যবস্থাপনা" else "Event Management", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { filters.forEach { f -> ActionChip(if (isBn) when(f){ "All"->"সব"; "Upcoming"->"আসন্ন"; else->"সম্পন্ন"} else f, { filter = f }, selected = filter==f) } } }
            items(list) { e -> InfoCard(if (isBn) e.titleBn else e.titleEn, "${e.date} • ${e.time}\n${e.location} • ${e.status}", onClick = { onOpen(e.id) }) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
