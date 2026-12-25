package com.sonatoni.jubosangha.feature.members

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.Gold
import com.sonatoni.jubosangha.core.designsystem.Maroon
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun MemberDetailsScreen(isBn: Boolean, id: String, onBack: () -> Unit) {
    val m = PreviewData.members.find { it.id == id }
    ScreenScaffold(title = if (isBn) "সদস্য প্রোফাইল" else "Member Profile", onBack = onBack) {
        if (m == null) {
            com.sonatoni.jubosangha.core.ui.EmptyState(if (isBn) "সদস্য পাওয়া যায়নি" else "Member not found", id)
            return@ScreenScaffold
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(72.dp).clip(CircleShape).background(Maroon), contentAlignment = Alignment.Center) {
                            Text((if (isBn) m.nameBn else m.nameEn).take(1), color = Gold, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(if (isBn) m.nameBn else m.nameEn, style = MaterialTheme.typography.titleLarge)
                        Text(m.role, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(m.status, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            item { SectionTitle(if (isBn) "ব্যক্তিগত তথ্য" else "Details") }
            item { InfoCard(if (isBn) "ফোন" else "Phone", m.phone) }
            item { InfoCard(if (isBn) "এলাকা" else "Area", m.area) }
            item { InfoCard(if (isBn) "রক্তের গ্রুপ" else "Blood group", m.bloodGroup) }
            item { InfoCard(if (isBn) "যোগদানের তারিখ" else "Joined", m.joined) }
            item { InfoCard(if (isBn) "সদস্য আইডি" else "Member ID", m.id) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
