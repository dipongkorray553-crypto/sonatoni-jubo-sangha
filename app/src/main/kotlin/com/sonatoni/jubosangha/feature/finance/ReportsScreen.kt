package com.sonatoni.jubosangha.feature.finance

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun ReportsScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "আর্থিক রিপোর্ট" else "Financial Reports", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
