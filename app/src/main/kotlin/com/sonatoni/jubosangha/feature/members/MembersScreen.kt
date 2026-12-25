package com.sonatoni.jubosangha.feature.members

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.core.ui.SimpleSearchField
import com.sonatoni.jubosangha.core.ui.StatCard
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun MembersScreen(isBn: Boolean, onBack: () -> Unit, onMember: (String) -> Unit, onApply: () -> Unit) {
    var q by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    val list = PreviewData.members.filter { m ->
        (filter == "All" || m.status == filter) &&
        (q.isBlank() || m.nameBn.contains(q, true) || m.nameEn.contains(q, true) || m.phone.contains(q))
    }
    ScreenScaffold(title = if (isBn) "সদস্য তালিকা" else "Member Directory", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard(if (isBn) "মোট" else "Total", PreviewData.totalMembers.toString(), Modifier.weight(1f))
                    StatCard(if (isBn) "সক্রিয়" else "Active", PreviewData.activeMembers.toString(), Modifier.weight(1f))
                    StatCard(if (isBn) "অপেক্ষমাণ" else "Pending", PreviewData.pendingApplications.toString(), Modifier.weight(1f))
                }
            }
            item { SimpleSearchField(q, { q = it }, if (isBn) "নাম বা ফোন দিয়ে খুঁজুন" else "Search by name or phone") }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All","Active","Pending","Inactive").forEach { f ->
                        ActionChip(if (isBn) when(f){ "All"->"সব"; "Active"->"সক্রিয়"; "Pending"->"অপেক্ষমাণ"; else->"নিষ্ক্রিয়"} else f, { filter = f }, selected = filter == f)
                    }
                }
            }
            item { androidx.compose.material3.OutlinedButton(onClick = onApply) { Text(if (isBn) "+ সদস্য আবেদন" else "+ Membership application") } }
            items(list) { m ->
                InfoCard(
                    if (isBn) m.nameBn else m.nameEn,
                    "${m.role} • ${m.phone}\n${if (isBn) "এলাকা" else "Area"}: ${m.area} • ${m.status}",
                    onClick = { onMember(m.id) }
                )
            }
            if (list.isEmpty()) item { com.sonatoni.jubosangha.core.ui.EmptyState(if (isBn) "কোনো সদস্য পাওয়া যায়নি" else "No members found", if (isBn) "সার্চ বা ফিল্টার পরিবর্তন করুন।" else "Try changing search or filter.") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
