package com.sonatoni.jubosangha.feature.applications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
            item { SectionTitle(if (isBn) "আবেদন ফর্ম" else "Application form", if (isBn) "ব্যাকএন্ড সংযুক্ত না হলে আবেদন সংরক্ষণ করা যাবে না" else "The application cannot be saved without a backend") }
            item { OutlinedTextField(name, { name = it }, label = { Text(if (isBn) "পূর্ণ নাম" else "Full name") }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(phone, { phone = it }, label = { Text(if (isBn) "মোবাইল নম্বর" else "Phone number") }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(area, { area = it }, label = { Text(if (isBn) "এলাকা" else "Area") }, modifier = Modifier.fillMaxWidth()) }
            item {
                Button(onClick = {
                    msg = when {
                        name.isBlank() || phone.isBlank() || area.isBlank() -> if (isBn) "সব ঘর পূরণ করুন।" else "Please fill all fields."
                        phone.length < 11 -> if (isBn) "সঠিক মোবাইল নম্বর দিন।" else "Enter a valid phone number."
                        else -> if (isBn) "আবেদন সফলভাবে জমা দেওয়া হয়নি — ব্যাকএন্ড সংযুক্ত নয়।" else "Application not submitted — backend is not configured."
                    }
                }) { Text(if (isBn) "আবেদন জমা দিন" else "Submit application") }
            }
            if (msg != null) item { Text(msg!!, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyMedium) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

