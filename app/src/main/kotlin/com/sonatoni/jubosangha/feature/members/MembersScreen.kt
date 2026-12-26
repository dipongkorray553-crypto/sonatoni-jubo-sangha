package com.sonatoni.jubosangha.feature.members

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ActionChip
import com.sonatoni.jubosangha.core.ui.InfoCard
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle
import com.sonatoni.jubosangha.core.ui.SimpleSearchField
import com.sonatoni.jubosangha.core.ui.StatCard

@Composable
fun MembersScreen(isBn: Boolean, onBack: () -> Unit, onMember: (String) -> Unit, onApply: () -> Unit) {
    ScreenScaffold(title = if (isBn) "সদস্য তালিকা" else "Member Directory", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
