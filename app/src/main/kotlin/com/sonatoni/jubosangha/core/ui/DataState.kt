package com.sonatoni.jubosangha.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoadingState(isBn: Boolean) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            CircularProgressIndicator()
            Text(if (isBn) "তথ্য লোড হচ্ছে…" else "Loading data…", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun BackendRequiredState(isBn: Boolean) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(if (isBn) "তথ্য উৎস সংযুক্ত নয়" else "Data source not configured", style = MaterialTheme.typography.titleMedium)
            Text(if (isBn) "বাস্তব ব্যাকএন্ড/API সংযুক্ত না হওয়া পর্যন্ত এই তথ্য উপলব্ধ নয়।" else "This data is unavailable until a real backend/API is configured.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun DataErrorState(isBn: Boolean, message: String = "") {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(if (isBn) "তথ্য লোড করা যায়নি" else "Data unavailable", style = MaterialTheme.typography.titleMedium)
            Text(if (isBn) "ব্যাকএন্ড/API অ্যাক্সেস করতে সমস্যা হয়েছে। পুরোনো বা কল্পিত তথ্য দেখানো হচ্ছে না।" else "The backend/API could not be accessed. No stale or fabricated data is shown.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (message.isNotBlank()) Text(message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
        }
    }
}
