package com.sonatoni.admin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.core.common.AppConfig
import com.sonatoni.core.designsystem.Charcoal
import com.sonatoni.core.designsystem.Gold
import com.sonatoni.core.designsystem.Maroon
import com.sonatoni.core.designsystem.SonatoniTheme

class AdminMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { SonatoniTheme { AdminFoundationScreen() } }
    }
}

@Composable
fun AdminFoundationScreen() {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(24.dp))
            Card(shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(containerColor = Charcoal), modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Charcoal, Maroon))).padding(24.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(Modifier.size(52.dp).clip(CircleShape).background(Gold), contentAlignment = Alignment.Center) {
                            Text("স", color = Maroon, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                        }
                        Text("সোনাতনী যুব সংঘ", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                        Text("Sonatoni Admin App", style = MaterialTheme.typography.titleMedium, color = Color(0xFFF6E7D8))
                        Text("Package: ${AppConfig.ADMIN_APP_ID}", style = MaterialTheme.typography.labelMedium, color = Gold)
                    }
                }
            }
            InfoCard("Foundation status", "Separate Admin app module is configured. Shared core modules are connected.")
            InfoCard("Security (planned)", "RBAC + Supabase RLS will be enforced server-side. No admin password/service-role key is hardcoded.")
            InfoCard("Next", "Phase 3.4 will implement admin management after backend/auth foundation.")
        }
    }
}

@Composable
private fun InfoCard(title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
