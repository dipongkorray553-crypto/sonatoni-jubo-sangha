package com.sonatoni.jubosangha.feature.notifications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.data.preview.PreviewData

@Composable
fun NotificationsScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "নোটিফিকেশন" else "Notifications", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)) }
            items(PreviewData.notifications) { n ->
                InfoCard(if (isBn) n.titleBn else n.titleEn, (if (isBn) n.bodyBn else n.bodyEn) + "\n" + n.time)
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
