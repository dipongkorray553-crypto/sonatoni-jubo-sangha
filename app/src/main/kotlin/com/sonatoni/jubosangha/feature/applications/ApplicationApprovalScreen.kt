package com.sonatoni.jubosangha.feature.applications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun ApplicationApprovalScreen(isBn: Boolean, onBack: () -> Unit) {
    val decisions = remember { mutableStateMapOf<String, String>() }
    val pending = PreviewData.members.filter { it.status == "Pending" }
    ScreenScaffold(title = if (isBn) "আবেদন অনুমোদন" else "Application Approval", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            if (pending.isEmpty()) item { com.sonatoni.jubosangha.core.ui.EmptyState(if (isBn) "কোনো অপেক্ষমাণ আবেদন নেই" else "No pending applications", if (isBn) "নতুন আবেদন এলে এখানে দেখাবে।" else "New applications will appear here.") }
            items(pending) { m ->
                val decision = decisions[m.id]
                InfoCard(if (isBn) m.nameBn else m.nameEn, "${m.phone} • ${m.area}\n${if (isBn) "অবস্থা" else "Status"}: ${decision ?: (if (isBn) "অপেক্ষমাণ (প্রিভিউ)" else "Pending (preview)")}")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { decisions[m.id] = if (isBn) "অনুমোদিত (প্রিভিউ)" else "Approved (preview)" }, enabled = decision == null) { Text(if (isBn) "অনুমোদন" else "Approve") }
                    OutlinedButton(onClick = { decisions[m.id] = if (isBn) "বাতিল (প্রিভিউ)" else "Rejected (preview)" }, enabled = decision == null) { Text(if (isBn) "বাতিল" else "Reject") }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
