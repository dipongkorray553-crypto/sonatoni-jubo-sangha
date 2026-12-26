package com.sonatoni.jubosangha.feature.notifications

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun NotificationsScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "নোটিফিকেশন" else "Notifications", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
