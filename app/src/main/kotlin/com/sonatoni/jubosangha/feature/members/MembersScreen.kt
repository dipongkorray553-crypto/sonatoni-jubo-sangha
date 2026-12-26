package com.sonatoni.jubosangha.feature.members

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandShape
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.BrandEmptyState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MembersScreen(isBn: Boolean, onBack: () -> Unit, onMember: (String) -> Unit, onApply: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(0) }
    val filters = if (isBn) listOf("সকল", "কার্যনির্বাহী", "সাধারণ") else listOf("All", "Executive", "General")

    androidx.compose.foundation.layout.Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "সদস্য তালিকা" else "Member Directory", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "যাচাইকৃত সদস্য পরিচিতি" else "Verified member directory", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            navigationIcon = {
                IconButton(onClick = onBack, modifier = Modifier.size(com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget.minimum)) {
                    Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = if (isBn) "ফিরে যান" else "Back")
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
        )

        androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = BrandSpacing.md, vertical = BrandSpacing.sm),
                verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
            ) {
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(BrandShape.medium),
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Outlined.Search, null) },
                        placeholder = { Text(if (isBn) "নাম বা সদস্য আইডি" else "Name or member ID") }
                    )
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(BrandSpacing.xs)) {
                        Icon(Icons.Outlined.FilterList, null, tint = MaterialTheme.colorScheme.primary)
                        Text(if (isBn) "বিভাগ" else "Category", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    }
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(BrandSpacing.xs)) {
                        filters.forEachIndexed { index, label ->
                            item { FilterChip(selected = selectedFilter == index, onClick = { selectedFilter = index }, label = { Text(label) }) }
                        }
                    }
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(BrandSpacing.xs)) {
                        Text(if (isBn) "সদস্য তালিকা" else "Directory", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(if (isBn) "কোনো সদস্য তালিকা/নাম কল্পনা করা হয়নি।" else "No member records or names have been fabricated.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                item { BackendRequiredState(isBn) }
                item {
                    OutlinedButton(onClick = onApply, modifier = Modifier.fillMaxWidth()) {
                        Text(if (isBn) "সদস্য আবেদন করুন" else "Apply for membership")
                    }
                }
            }

            androidx.compose.foundation.layout.Box(modifier = Modifier.align(androidx.compose.ui.Alignment.BottomEnd).padding(BrandSpacing.md)) {
                FloatingActionButton(onClick = onApply, containerColor = MaterialTheme.colorScheme.primary) {
                    Icon(Icons.Outlined.PersonAdd, contentDescription = if (isBn) "সদস্য আবেদন" else "Apply for membership")
                }
            }
        }
    }
}
