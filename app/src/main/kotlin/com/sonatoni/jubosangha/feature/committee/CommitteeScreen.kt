package com.sonatoni.jubosangha.feature.committee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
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
import com.sonatoni.jubosangha.core.ui.BackendRequiredState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommitteeScreen(isBn: Boolean, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "কমিটি" else "Committee", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "পদভিত্তিক নেতৃত্ব কাঠামো" else "Position-based leadership", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                Text(if (isBn) "সংগঠনের নেতৃত্ব" else "Organization Leadership", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            item {
                Text(
                    if (isBn) "পদ ও সদস্যের তথ্য ভবিষ্যতের API থেকে যাচাই করে দেখানো হবে।" else "Positions and verified member profiles will come from the future API.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            item { BackendRequiredState(isBn) }
        }
    }
}
