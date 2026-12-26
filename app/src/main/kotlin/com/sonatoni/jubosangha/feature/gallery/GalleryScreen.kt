package com.sonatoni.jubosangha.feature.gallery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(isBn: Boolean, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "গ্যালারি" else "Gallery", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "কার্যক্রমের সত্য ছবি ও মিডিয়া" else "Verified activity photos and media", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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

        Surface(modifier = Modifier.weight(1f).fillMaxWidth(), color = MaterialTheme.colorScheme.background) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 150.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = BrandSpacing.md, vertical = BrandSpacing.sm),
                horizontalArrangement = Arrangement.spacedBy(BrandSpacing.sm),
                verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
            ) {
                item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                    BrandEmptyState(
                        icon = Icons.Outlined.PhotoLibrary,
                        title = if (isBn) "কোনো ছবি উপলব্ধ নয়" else "No photos available",
                        body = if (isBn)
                            "বাস্তব ব্যাকএন্ড/API সংযুক্ত না হলে কোনো ছবি বা placeholder কল্পিত ছবি হিসেবে দেখানো হয় না।"
                        else
                            "No images or placeholders are presented as real organization photos without a backend/API source."
                    )
                }
            }
        }
    }
}
