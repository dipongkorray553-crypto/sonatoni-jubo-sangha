package com.sonatoni.jubosangha.feature.activities

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.MemberSectionListRow
import com.sonatoni.jubosangha.core.ui.OrnamentalDivider
import com.sonatoni.jubosangha.core.ui.StatusBannerTone

/**
 * Root member hub unifying Events, Meetings, and Gallery without a nested Scaffold.
 * Full visual redesign of child feeds is scheduled for Phase C5/C6.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivitiesScreen(
    isBn: Boolean,
    onOpenEvents: () -> Unit,
    onOpenMeetings: () -> Unit,
    onOpenGallery: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (isBn) "কার্যক্রম" else "Activities",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (isBn) "ইভেন্ট, সভা ও মিডিয়া" else "Events, meetings and media",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(
                horizontal = BrandSpacing.md,
                vertical = BrandSpacing.sm
            ),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            item {
                HonestStatusBanner(
                    title = if (isBn) "লাইভ সময়সূচি সংযুক্ত নয়" else "Live schedule not connected",
                    body = if (isBn) {
                        "প্রকৃত ব্যাকএন্ড সংযুক্ত হলে আসন্ন অনুষ্ঠান, সভার তথ্য ও ছবি এখানে প্রদর্শিত হবে।"
                    } else {
                        "Upcoming events, meeting schedules and gallery media will appear here once a backend is connected."
                    },
                    tone = StatusBannerTone.BackendRequired
                )
            }

            item { OrnamentalDivider() }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.CalendarMonth,
                    title = if (isBn) "ইভেন্ট ও অনুষ্ঠান" else "Events & Programs",
                    subtitle = if (isBn) "সাংস্কৃতিক ও সামাজিক আয়োজন" else "Cultural and social gatherings",
                    onClick = onOpenEvents
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.Groups,
                    title = if (isBn) "সভা ও আলোচনা" else "Meetings & Discussions",
                    subtitle = if (isBn) "সভার সময়সূচি ও আলোচ্য বিষয়" else "Schedules and meeting agendas",
                    onClick = onOpenMeetings
                )
            }

            item {
                MemberSectionListRow(
                    icon = Icons.Outlined.PhotoLibrary,
                    title = if (isBn) "গ্যালারি" else "Gallery",
                    subtitle = if (isBn) "কার্যক্রমের ছবি ও মিডিয়া" else "Photos and activity media",
                    onClick = onOpenGallery
                )
            }
        }
    }
}
