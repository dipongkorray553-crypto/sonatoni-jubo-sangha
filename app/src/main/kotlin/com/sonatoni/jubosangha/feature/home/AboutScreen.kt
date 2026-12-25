package com.sonatoni.jubosangha.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    language: AppLanguage,
    onBack: () -> Unit
) {
    val isBn = language == AppLanguage.BN
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isBn) "সোনাতনী যুব সংঘ সম্পর্কে" else "About Sonatoni Jubo Sangha") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = if (isBn) "ফিরে যান" else "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isBn) "সোনাতনী যুব সংঘ" else "Sonatoni Jubo Sangha",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isBn)
                            "সোনাতনী যুব সংঘ একটি কমিউনিটি সংগঠন অ্যাপের ভিত্তি। এই প্রথম ধাপে Kotlin, Jetpack Compose, Material 3, নেভিগেশন এবং দ্বিভাষিক রিসোর্স সাপোর্ট যাচাই করা হয়েছে।"
                        else
                            "Sonatoni Jubo Sangha is a community organization app foundation. This Phase 1 build verifies Kotlin, Jetpack Compose, Material 3, navigation, and bilingual resource support.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(if (isBn) "ভিত্তি অবস্থা" else "Foundation Status", style = MaterialTheme.typography.titleMedium)
                    Text(if (isBn) "• Kotlin + Compose সক্রিয়" else "• Kotlin + Compose active")
                    Text(if (isBn) "• Material 3 থিম" else "• Material 3 theme")
                    Text(if (isBn) "• বাংলা/English রিসোর্স" else "• Bengali/English resources")
                    Text(if (isBn) "• নেভিগেশন কাঠামো" else "• Navigation structure")
                }
            }
        }
    }
}
