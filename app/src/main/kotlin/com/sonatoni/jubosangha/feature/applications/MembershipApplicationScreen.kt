package com.sonatoni.jubosangha.feature.applications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.designsystem.BrandSpacing
import com.sonatoni.jubosangha.core.designsystem.BrandTouchTarget
import com.sonatoni.jubosangha.core.ui.HonestStatusBanner
import com.sonatoni.jubosangha.core.ui.StatusBannerTone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MembershipApplicationScreen(isBn: Boolean, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var occupation by remember { mutableStateOf("") }
    var motivation by remember { mutableStateOf("") }
    var consent by remember { mutableStateOf(false) }
    var submittedAttempt by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    val nameError = submittedAttempt && name.isBlank()
    val phoneError = submittedAttempt && !isValidPhone(phone)
    val addressError = submittedAttempt && address.isBlank()
    val consentError = submittedAttempt && !consent

    fun validateAndReport(): String = when {
        name.isBlank() || phone.isBlank() || address.isBlank() || !consent ->
            if (isBn) "প্রয়োজনীয় তথ্য পূরণ করুন এবং স্বীকৃতি দিন।" else "Complete required fields and provide consent."
        !isValidPhone(phone) -> if (isBn) "সঠিক মোবাইল নম্বর দিন।" else "Enter a valid phone number."
        email.isNotBlank() && !email.contains("@") -> if (isBn) "সঠিক ইমেইল দিন বা ফাঁকা রাখুন।" else "Enter a valid email or leave it blank."
        else -> if (isBn)
            "আবেদন জমা হয়নি। বাস্তব ব্যাকএন্ড/API এখনও সংযুক্ত নয়।"
        else
            "Application not submitted. A real backend/API is not configured."
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(if (isBn) "সদস্য আবেদন" else "Membership Application", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Text(if (isBn) "নতুন সদস্য অনুরোধ" else "New member request", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            navigationIcon = {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(BrandTouchTarget.minimum)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = if (isBn) "ফিরে যান" else "Back"
                    )
                }
            },
            windowInsets = WindowInsets(0, 0, 0, 0),
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
        )

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = BrandSpacing.md, vertical = BrandSpacing.sm),
            verticalArrangement = Arrangement.spacedBy(BrandSpacing.sm)
        ) {
            item {
                HonestStatusBanner(
                    title = if (isBn) "আবেদন জমা ব্যাকএন্ড নির্ভর" else "Submission requires backend",
                    body = if (isBn)
                        "পূর্ণ নাম, মোবাইল ও ঠিকানা আবশ্যক। তথ্য যাচাই ও গ্রহণ এই অ্যাপের ব্যাকএন্ডে করা হবে।"
                    else
                        "Full name, phone and address are required. Verification and review require a backend service.",
                    tone = StatusBannerTone.BackendRequired
                )
            }

            item { Text(if (isBn) "ব্যক্তিগত তথ্য" else "Personal details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
            item { ApplicationField(name, { name = it }, if (isBn) "পূর্ণ নাম *" else "Full name *", nameError, if (isBn) "নাম লিখুন" else "Enter your name") }
            item { ApplicationField(phone, { phone = it }, if (isBn) "মোবাইল নম্বর *" else "Phone number *", phoneError, if (isBn) "১১ ডিজিটের মোবাইল নম্বর" else "11-digit mobile number", KeyboardType.Phone) }
            item { ApplicationField(email, { email = it }, if (isBn) "ইমেইল (ঐচ্ছিক)" else "Email (optional)", submittedAttempt && email.isNotBlank() && !email.contains("@"), if (isBn) "example@email.com" else "example@email.com", KeyboardType.Email) }

            item { Text(if (isBn) "ঠিকানা ও পরিচয়" else "Address and profile", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
            item { ApplicationField(address, { address = it }, if (isBn) "স্থায়ী/বর্তমান ঠিকানা *" else "Address *", addressError, if (isBn) "গ্রাম/রাস্তা, এলাকা, জেলা" else "Street, area and district") }
            item { ApplicationField(occupation, { occupation = it }, if (isBn) "পেশা (ঐচ্ছিক)" else "Occupation (optional)", false, if (isBn) "পেশা লিখুন" else "Enter occupation") }
            item { ApplicationField(motivation, { motivation = it }, if (isBn) "যোগদানের উদ্দেশ্য (ঐচ্ছিক)" else "Reason for joining (optional)", false, if (isBn) "সংক্ষেপে লিখুন" else "Write briefly", KeyboardType.Text, 4) }

            item {
                Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f), shape = androidx.compose.foundation.shape.RoundedCornerShape(com.sonatoni.jubosangha.core.designsystem.BrandShape.medium)) {
                    Column(Modifier.padding(BrandSpacing.sm)) {
                        Row(verticalAlignment = Alignment.Top, modifier = Modifier.fillMaxWidth()) {
                            Checkbox(checked = consent, onCheckedChange = { consent = it })
                            Text(if (isBn) "প্রদত্ত তথ্য যাচাই ও যোগাযোগের জন্য ব্যবহৃত হবে।" else "I confirm this information may be used for membership review and communication.", modifier = Modifier.padding(top = BrandSpacing.sm), style = MaterialTheme.typography.bodySmall)
                        }
                        if (consentError) Text(if (isBn) "জমা দিতে সম্মতি প্রয়োজন।" else "Consent is required.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                Button(onClick = { submittedAttempt = true; message = validateAndReport() }, modifier = Modifier.fillMaxWidth().heightIn(min = BrandTouchTarget.minimum)) {
                    Text(if (isBn) "জমা অনুরোধ দেখুন" else "Review submission")
                }
            }
            item {
                message?.let {
                    HonestStatusBanner(title = if (isBn) "আবেদন অবস্থা" else "Submission status", body = it, tone = StatusBannerTone.Error)
                }
            }
        }
    }
}

@Composable
private fun ApplicationField(value: String, onValueChange: (String) -> Unit, label: String, isError: Boolean, placeholder: String, keyboardType: KeyboardType = KeyboardType.Text, minLines: Int = 1) {
    OutlinedTextField(value = value, onValueChange = onValueChange, modifier = Modifier.fillMaxWidth(), label = { Text(label) }, placeholder = { Text(placeholder) }, isError = isError, keyboardOptions = KeyboardOptions(keyboardType = keyboardType), singleLine = minLines == 1, minLines = minLines)
}

private fun isValidPhone(phone: String): Boolean = phone.filter(Char::isDigit).length in 10..14
