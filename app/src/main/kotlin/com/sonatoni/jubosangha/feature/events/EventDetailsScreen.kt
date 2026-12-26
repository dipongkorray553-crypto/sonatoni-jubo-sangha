package com.sonatoni.jubosangha.feature.events

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.StatusBannerTone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventDetailsScreen(isBn: Boolean, id: String, onBack: () -> Unit) {
    val unavailable = if (isBn) "তথ্য উপলব্ধ নয়" else "Unavailable"
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text(if (isBn) "ইভেন্ট বিবরণ" else "Event Details", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold) },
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
                    title = if (isBn) "ইভেন্টের তথ্য এখনও পাওয়া যায়নি" else "Event information unavailable",
                    body = if (isBn)
                        "সঠিক ইভেন্ট ডাটা আসা পর্যন্ত তারিখ, সময়, স্থান ও organiser-এর তথ্য কল্পনা করা হবে না।"
                    else
                        "Until verified event data is available, dates, time, venue and organizer details remain unavailable.",
                    tone = StatusBannerTone.BackendRequired
                )
            }
            item {
                Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(BrandShape.large), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f))) {
                    Column(Modifier.padding(BrandSpacing.md), verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
                        Text(if (isBn) "ইভেন্টের শিরোনাম" else "Event title", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        EventField(Icons.Outlined.Category, if (isBn) "বিভাগ" else "Category", unavailable)
                        EventField(Icons.Outlined.Schedule, if (isBn) "তারিখ ও সময়" else "Date and time", unavailable)
                        EventField(Icons.Outlined.LocationOn, if (isBn) "স্থান" else "Venue", unavailable)
                        EventField(Icons.Outlined.Person, if (isBn) "আয়োজক" else "Organizer", unavailable)
                        EventField(Icons.Outlined.Description, if (isBn) "বিবরণ" else "Description", unavailable)
                    }
                }
            }
        }
    }
}

@Composable
private fun EventField(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
