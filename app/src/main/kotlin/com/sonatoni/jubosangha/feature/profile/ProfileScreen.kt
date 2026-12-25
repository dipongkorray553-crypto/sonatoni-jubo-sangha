package com.sonatoni.jubosangha.feature.profile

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

@Composable
fun ProfileScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "প্রোফাইল" else "User Profile", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(72.dp).clip(CircleShape).background(Maroon), contentAlignment = Alignment.Center) {
                            Text("A", color = Gold, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(if (isBn) "অ্যাডমিন ব্যবহারকারী (প্রিভিউ)" else "Admin User (Preview)", style = MaterialTheme.typography.titleLarge)
                        Text(if (isBn) "ভূমিকা: প্রশাসক" else "Role: Admin", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { SectionTitle(if (isBn) "তথ্য" else "Information") }
            item { InfoCard(if (isBn) "মোবাইল" else "Phone", "01711-000000 (preview)") }
            item { InfoCard(if (isBn) "ইমেইল" else "Email", "admin@sonatoni.org (preview)") }
            item { InfoCard(if (isBn) "এলাকা" else "Area", if (isBn) "সোনাতনী" else "Sonatoni") }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
