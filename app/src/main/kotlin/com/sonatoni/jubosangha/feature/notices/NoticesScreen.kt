package com.sonatoni.jubosangha.feature.notices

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
import com.sonatoni.jubosangha.core.ui.SimpleSearchField
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun NoticesScreen(isBn: Boolean, onBack: () -> Unit) {
    var q by remember { mutableStateOf("") }
    var cat by remember { mutableStateOf("All") }
    val cats = listOf("All","Meeting","Program","Finance")
    val list = PreviewData.notices.filter { (cat=="All" || it.category==cat) && (q.isBlank() || it.titleBn.contains(q,true) || it.titleEn.contains(q,true) || it.bodyEn.contains(q,true)) }
    ScreenScaffold(title = if (isBn) "নোটিশ ও ঘোষণা" else "Notices & Announcements", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SimpleSearchField(q, { q = it }, if (isBn) "নোটিশ খুঁজুন" else "Search notices") }
            item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { cats.forEach { c -> ActionChip(c, { cat = c }, selected = cat==c) } } }
            items(list) { n -> InfoCard((if (n.pinned) "📌 " else "") + if (isBn) n.titleBn else n.titleEn, "${n.date} • ${n.category}\n${if (isBn) n.bodyBn else n.bodyEn}") }
            if (list.isEmpty()) item { com.sonatoni.jubosangha.core.ui.EmptyState(if (isBn) "কোনো নোটিশ নেই" else "No notices found", if (isBn) "ফিল্টার পরিবর্তন করুন" else "Try another filter") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
