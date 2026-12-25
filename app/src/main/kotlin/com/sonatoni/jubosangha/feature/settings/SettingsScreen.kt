package com.sonatoni.jubosangha.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle

@Composable
fun SettingsScreen(isBn: Boolean, darkTheme: Boolean, onBack: () -> Unit, onToggleTheme: () -> Unit, onToggleLanguage: () -> Unit) {
    ScreenScaffold(title = if (isBn) "সেটিংস" else "Settings", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            item {
                SectionTitle(if (isBn) "অ্যাপ পছন্দ" else "App preferences")
                SettingSwitch(if (isBn) "ডার্ক থিম" else "Dark theme", if (isBn) "গাঢ়/হালকা মোড পরিবর্তন" else "Switch dark/light mode", darkTheme, onToggleTheme)
                Spacer(Modifier.height(10.dp))
                SettingSwitch(if (isBn) "English ভাষা" else "English language", if (isBn) "বাংলা/English পরিবর্তন" else "Switch Bengali/English", !isBn, onToggleLanguage)
            }
            item {
                SectionTitle(if (isBn) "অ্যাপ তথ্য" else "App info")
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    androidx.compose.foundation.layout.Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Sonatoni Youth Association / সোনাতনী যুব সংঘ", style = MaterialTheme.typography.titleMedium)
                        Text(if (isBn) "ভার্সন: 1.1.0-phase1 (UI উন্নয়ন চলমান)" else "Version: 1.1.0-phase1 (UI development in progress)", style = MaterialTheme.typography.bodyMedium)
                        Text(if (isBn) "প্যাকেজ: com.sonatoni.jubosangha" else "Package: com.sonatoni.jubosangha", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun SettingSwitch(title: String, subtitle: String, checked: Boolean, onChecked: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            androidx.compose.foundation.layout.Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(checked = checked, onCheckedChange = { onChecked() })
        }
    }
}
