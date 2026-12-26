package com.sonatoni.jubosangha.feature.notices

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.ui.BrandEmptyState
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.StatusBannerTone
import com.sonatoni.jubosangha.feature.content.C5ContentLogic
import com.sonatoni.jubosangha.feature.content.NoticeCategory
import com.sonatoni.jubosangha.feature.content.NoticeItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoticesScreen(isBn: Boolean, onBack: (() -> Unit)? = null, onOpenNotice: (String) -> Unit = {}) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(NoticeCategory.ALL) }
    val categories = NoticeCategory.entries
    val notices: List<NoticeItem> = emptyList()
    val filtered = C5ContentLogic.filterNotices(notices, searchQuery, selectedCategory, isBn)

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "নোটিশ বোর্ড" else "Notice Board", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "প্রকাশিত ঘোষণা ও আপডেট" else "Published announcements and updates", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            navigationIcon = {
                if (onBack != null) {
                    IconButton(onClick = onBack, modifier = Modifier.size(BrandTouchTarget.minimum)) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = if (isBn) "ফিরে যান" else "Back")
                    }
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
                    title = if (isBn) "সাধারণ নোটিশের তথ্য সংযুক্ত নয়" else "Notice feed not connected",
                    body = if (isBn)
                        "প্রকৃত নোটিশ, তারিখ এবং বিষয়বস্তু ব্যাকএন্ড/API সংযোগের পর দেখা যাবে।"
                    else
                        "Real notices, dates and content will appear after a backend/API connection.",
                    tone = StatusBannerTone.BackendRequired
                )
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(BrandShape.medium),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Outlined.Search, null) },
                    placeholder = { Text(if (isBn) "নোটিশ খুঁজুন" else "Search notices") }
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(BrandSpacing.xs)) {
                    categories.forEach { category ->
                        item {
                            FilterChip(
                                selected = selectedCategory == category,
                                onClick = { selectedCategory = category },
                                label = { Text(C5ContentLogic.noticeCategoryLabel(category, isBn)) }
                            )
                        }
                    }
                }
            }

            item {
                if (filtered.isEmpty()) {
                    BrandEmptyState(
                        icon = Icons.Outlined.Campaign,
                        title = if (isBn) "কোনো নোটিশ উপলব্ধ নয়" else "No notices available",
                        body = if (isBn)
                            "নোটিশ সার্ভার বা API থেকে আসার অপেক্ষায়। কোনো কল্পিত ঘোষণা বা তারিখ দেখানো হচ্ছে না।"
                        else
                            "Waiting for the notice source. No sample announcements or invented dates are shown."
                    )
                }
            }
        }
    }
}
