package com.sonatoni.jubosangha.feature.finance

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun FinanceScreen(isBn: Boolean, onBack: () -> Unit, onDonations: () -> Unit, onIncomeExpense: () -> Unit, onReceipt: () -> Unit, onReports: () -> Unit) {
    ScreenScaffold(title = if (isBn) "হিসাব" else "Finance", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
