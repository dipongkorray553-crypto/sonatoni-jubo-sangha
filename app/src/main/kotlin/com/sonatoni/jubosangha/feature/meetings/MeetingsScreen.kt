package com.sonatoni.jubosangha.feature.meetings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun MeetingsScreen(isBn: Boolean, onBack: () -> Unit) {
    val attendance = remember { mutableStateMapOf<String, Boolean>() }
    ScreenScaffold(title = if (isBn) "সভা ও উপস্থিতি" else "Meetings & Attendance", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) "আসন্ন সভা" else "Upcoming meetings") }
            items(PreviewData.meetings) { m ->
                val marked = attendance[m.id] == true
                InfoCard(if (isBn) m.titleBn else m.titleEn, "${m.date} • ${m.time}\n${m.location}\n${if (isBn) "আলোচ্যসূচি: " else "Agenda: "}${if (isBn) m.agendaBn else m.agendaEn}\n${if (marked) (if (isBn) "উপস্থিতি: চিহ্নিত (প্রিভিউ)" else "Attendance: marked (preview)") else (if (isBn) "উপস্থিতি: চিহ্নিত নয়" else "Attendance: not marked")}")
                Button(onClick = { attendance[m.id] = true }, enabled = !marked) { Text(if (marked) (if (isBn) "উপস্থিতি চিহ্নিত" else "Attendance marked") else (if (isBn) "উপস্থিতি চিহ্নিত করুন" else "Mark attendance")) }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
