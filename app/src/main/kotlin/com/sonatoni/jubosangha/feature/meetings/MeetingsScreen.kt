package com.sonatoni.jubosangha.feature.meetings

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
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LocationOn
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
import com.sonatoni.jubosangha.core.ui.BrandEmptyState
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.StatusBannerTone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeetingsScreen(isBn: Boolean, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "সভা ও আলোচনা" else "Meetings & Discussions", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "সময়সূচি, স্থান ও আলোচ্য বিষয়" else "Schedules, venues and agendas", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                    title = if (isBn) "সভার তথ্য সংযুক্ত নয়" else "Meeting records not connected",
                    body = if (isBn)
                        "সভার তারিখ, সময়, স্থান ও আলোচ্য বিষয় বাস্তব তথ্য পাওয়া গেলে প্রকাশ করা হবে।"
                    else
                        "Meeting dates, times, venues and agendas will appear when verified data is available.",
                    tone = StatusBannerTone.BackendRequired
                )
            }
            item {
                BrandEmptyState(
                    icon = Icons.Outlined.Groups,
                    title = if (isBn) "কোনো সভার নথি নেই" else "No meeting records",
                    body = if (isBn)
                        "কোনো সভার রেকর্ড বা সময়সূচি কল্পনা করা হয়নি।"
                    else
                        "No meeting record or schedule has been fabricated."
                )
            }
            item {
                Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(BrandShape.medium), color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.75f))) {
                    Column(Modifier.padding(BrandSpacing.md), verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
                        Text(if (isBn) "ভবিষ্যৎ সভার কাঠামো" else "Meeting detail structure", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        MeetingPlaceholder(Icons.Outlined.Schedule, if (isBn) "তারিখ ও সময়" else "Date and time")
                        MeetingPlaceholder(Icons.Outlined.LocationOn, if (isBn) "স্থান" else "Venue")
                    }
                }
            }
        }
    }
}

@Composable
private fun MeetingPlaceholder(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm)) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Text("—", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
