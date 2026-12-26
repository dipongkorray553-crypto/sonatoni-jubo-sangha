
package com.sonatoni.jubosangha.feature.finance

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun IncomeExpenseScreen(
    isBn: Boolean,
    onBack: () -> Unit
) {
    ScreenScaffold(
        title = if (isBn) "আয় ও ব্যয়" else "Income & Expenses",
        onBack = onBack
    ) {
        BackendRequiredState(
            title = if (isBn) "আর্থিক হিসাব" else "Financial Records",
            message = if (isBn)
                "আয় ও ব্যয়ের হিসাব দেখতে এবং পরিচালনা করতে ব্যাকএন্ড সংযোগ প্রয়োজন।"
            else
                "Backend connection is required to view and manage income and expense records."
        )
    }
}
