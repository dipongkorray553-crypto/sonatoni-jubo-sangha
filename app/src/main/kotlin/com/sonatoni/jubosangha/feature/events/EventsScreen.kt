package com.sonatoni.jubosangha.feature.events

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.ui.BrandEmptyState
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.StatusBannerTone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventsScreen(isBn: Boolean, onBack: () -> Unit, onOpenEvent: (String) -> Unit = {}) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "ইভেন্ট ও অনুষ্ঠান" else "Events & Programs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "উদযাপন, সেবা ও সাংস্কৃতিক আয়োজন" else "Celebrations, service and cultural programs", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            navigationIcon = {
                IconButton(onClick = onBack, modifier = Modifier.size(BrandTouchTarget.minimum)) {
                    Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = if (isBn) "ফিরে যান" else "Back")
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
        )

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = BrandSpacing.md, vertical = BrandSpacing.sm),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            item {
                HonestStatusBanner(
                    title = if (isBn) "ইভেন্ট সময়সূচি সংযুক্ত নয়" else "Event schedule not connected",
                    body = if (isBn)
                        "প্রকৃত তারিখ, সময়, স্থান ও ইভেন্টের বিবরণ পাওয়া না গেলে কোনো কল্পিত আয়োজন দেখানো হবে না।"
                    else
                        "No sample events are shown until verified date, time, venue and description data are available.",
                    tone = StatusBannerTone.BackendRequired
                )
            }
            item {
                BrandEmptyState(
                    icon = Icons.Outlined.EventAvailable,
                    title = if (isBn) "এখনো কোনো ইভেন্ট উপলব্ধ নয়" else "No events available",
                    body = if (isBn)
                        "নতুন ইভেন্ট প্রকাশিত হলে এখানে সময়সূচি ও বিস্তারিত তথ্য দেখা যাবে।"
                    else
                        "Published event schedules and details will appear here when available."
                )
            }
        }
    }
}
