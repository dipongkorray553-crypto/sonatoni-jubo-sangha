package com.sonatoni.jubosangha.feature.applications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.PreviewBadge
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionTitle

@Composable
fun MembershipApplicationScreen(isBn: Boolean, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf<String?>(null) }
    ScreenScaffold(title = if (isBn) "সদস্য আবেদন" else "Membership Application", onBack = onBack) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { PreviewBadge(isBn); Spacer(Modifier.height(8.dp)); SectionTitle(if (isBn) "আবেদন ফর্ম" else "Application form", if (isBn) "প্রিভিউ ফর্ম — সাবমিশন লোকাল ভ্যালিডেশন দেখায়" else "Preview form — submission shows local validation") }
            item { OutlinedTextField(name, { name = it }, label = { Text(if (isBn) "পূর্ণ নাম" else "Full name") }, modifier = androidx.compose.foundation.layout.fillMaxWidth()) }
            item { OutlinedTextField(phone, { phone = it }, label = { Text(if (isBn) "মোবাইল নম্বর" else "Phone number") }, modifier = androidx.compose.foundation.layout.fillMaxWidth()) }
            item { OutlinedTextField(area, { area = it }, label = { Text(if (isBn) "এলাকা" else "Area") }, modifier = androidx.compose.foundation.layout.fillMaxWidth()) }
            item {
                Button(onClick = {
                    msg = when {
                        name.isBlank() || phone.isBlank() || area.isBlank() -> if (isBn) "সব ঘর পূরণ করুন।" else "Please fill all fields."
                        phone.length < 11 -> if (isBn) "সঠিক মোবাইল নম্বর দিন।" else "Enter a valid phone number."
                        else -> if (isBn) "আবেদন প্রস্তুত (প্রিভিউ)। ব্যাকএন্ড যুক্ত হলে সংরক্ষিত হবে।" else "Application ready (preview). Will be saved when backend is connected."
                    }
                }) { Text(if (isBn) "আবেদন জমা দিন" else "Submit application") }
            }
            if (msg != null) item { Text(msg!!, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyMedium) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

