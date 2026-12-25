package com.sonatoni.jubosangha.feature.events

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun EventDetailsScreen(isBn: Boolean, id: String, onBack: () -> Unit) {
    val e = PreviewData.events.find { it.id == id }
    var registered by remember { mutableStateOf(false) }
    ScreenScaffold(title = if (isBn) "ইভেন্ট বিস্তারিত" else "Event Details", onBack = onBack) {
        if (e == null) { com.sonatoni.jubosangha.core.ui.EmptyState(if (isBn) "ইভেন্ট পাওয়া যায়নি" else "Event not found", id); return@ScreenScaffold }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) e.titleBn else e.titleEn, e.status) }
            item { InfoCard(if (isBn) "তারিখ ও সময়" else "Date & time", "${e.date} • ${e.time}") }
            item { InfoCard(if (isBn) "স্থান" else "Location", e.location) }
            item { InfoCard(if (isBn) "বিবরণ" else "Description", if (isBn) e.descriptionBn else e.descriptionEn) }
            item {
                Button(onClick = { registered = true }, enabled = !registered && e.status != "Completed") {
                    Text(when { e.status == "Completed" -> if (isBn) "ইভেন্ট সম্পন্ন" else "Event completed"; registered -> if (isBn) "নিবন্ধন সম্পন্ন (প্রিভিউ)" else "Registered (preview)"; else -> if (isBn) "ইভেন্টে নিবন্ধন করুন" else "Register for event" })
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
