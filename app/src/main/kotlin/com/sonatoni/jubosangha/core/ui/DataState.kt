package com.sonatoni.jubosangha.core.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing

@Composable
fun LoadingState(isBn: Boolean) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(BrandShape.medium),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BrandSpacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = 3.dp
            )
            Text(
                text = if (isBn) "তথ্য লোড হচ্ছে…" else "Loading data…",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun BackendRequiredState(isBn: Boolean) {
    HonestStatusBanner(
        title = if (isBn) "তথ্য উৎস সংযুক্ত নয়" else "Data source not configured",
        body = if (isBn) {
            "বাস্তব ব্যাকএন্ড/API সংযুক্ত না হওয়া পর্যন্ত এই তথ্য উপলব্ধ নয়।"
        } else {
            "This data is unavailable until a real backend/API is configured."
        },
        tone = StatusBannerTone.BackendRequired
    )
}

@Composable
fun DataErrorState(isBn: Boolean, message: String = "") {
    val baseBody = if (isBn) {
        "ব্যাকএন্ড/API অ্যাক্সেস করতে সমস্যা হয়েছে। পুরোনো বা কল্পিত তথ্য দেখানো হচ্ছে না।"
    } else {
        "The backend/API could not be accessed. No stale or fabricated data is shown."
    }
    HonestStatusBanner(
        title = if (isBn) "তথ্য লোড করা যায়নি" else "Data unavailable",
        body = if (message.isNotBlank()) "$baseBody\n$message" else baseBody,
        tone = StatusBannerTone.Error
    )
}
