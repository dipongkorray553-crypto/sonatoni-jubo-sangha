package com.sonatoni.jubosangha.feature.notices

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun NoticesScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "নোটিশ" else "Notices", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
