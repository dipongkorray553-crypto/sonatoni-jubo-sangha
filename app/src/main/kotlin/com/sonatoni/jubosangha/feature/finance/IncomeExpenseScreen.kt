package com.sonatoni.jubosangha.feature.finance

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun IncomeExpenseScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "আয়-ব্যয়" else "Income and Expense", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
