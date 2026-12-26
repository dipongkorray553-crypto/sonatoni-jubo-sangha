package com.sonatoni.jubosangha.feature.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun UnauthorizedAdminScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "অননুমোদিত অ্যাক্সেস" else "Unauthorized", onBack = onBack) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (isBn) "অ্যাডমিন সেশন যাচাই করা যায়নি" else "Admin session not verified", style = MaterialTheme.typography.titleMedium)
                Text(if (isBn) "নিরাপদ ব্যাকএন্ড ও সার্ভার-ভিত্তিক ভূমিকা যাচাই না থাকা পর্যন্ত এই প্রশাসনিক স্ক্রিন ব্লক থাকবে।" else "This administrative area remains blocked until a secure backend and server-verified role are available.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
