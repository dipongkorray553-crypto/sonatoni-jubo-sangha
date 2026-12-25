package com.sonatoni.jubosangha.feature.finance

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle

@Composable
fun ReceiptScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "ডিজিটাল রসিদ" else "Digital Receipt", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) "রসিদ প্রিভিউ" else "Receipt preview", if (isBn) "নমুনা রসিদ (প্রকৃত লেনদেন নয়)" else "Sample receipt (not a real transaction)") }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(if (isBn) "সোনাতনী যুব সংঘ" else "Sonatoni Youth Association", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(if (isBn) "ডিজিটাল রসিদ (প্রিভিউ)" else "Digital Receipt (Preview)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(4.dp))
                        Text(if (isBn) "রসিদ নং: RCP-2026-001" else "Receipt No: RCP-2026-001")
                        Text(if (isBn) "তারিখ: 2026-12-05" else "Date: 2026-12-05")
                        Text(if (isBn) "প্রদানকারী: স্থানীয় ব্যবসায়ী (প্রিভিউ)" else "Received from: Local Business (preview)")
                        Text(if (isBn) "বিবরণ: দান" else "Description: Donation")
                        Text(if (isBn) "পরিমাণ: ৳25,000" else "Amount: ৳25,000", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        Text(if (isBn) "পদ্ধতি: ব্যাংক" else "Method: Bank")
                        Text(if (isBn) "অবস্থা: নমুনা প্রিভিউ — Phase 6-এ বাস্তব রসিদ তৈরি হবে" else "Status: Sample preview — real receipt generation in Phase 6", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
