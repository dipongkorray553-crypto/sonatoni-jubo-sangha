package com.sonatoni.jubosangha.feature.finance

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun ReceiptScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "ডিজিটাল রসিদ" else "Digital Receipt", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
