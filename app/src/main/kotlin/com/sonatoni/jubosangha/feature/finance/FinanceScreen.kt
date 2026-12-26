package com.sonatoni.jubosangha.feature.finance

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.ArrowUpward
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.PremiumEmptyState
import com.sonatoni.jubosangha.core.ui.PremiumHeader
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionHeader

@Composable
fun FinanceScreen(isBn: Boolean, onBack: () -> Unit) {
    var period by remember { mutableStateOf(if (isBn) "এই মাস" else "This month") }

    ScreenScaffold(title = if (isBn) "আর্থিক ব্যবস্থাপনা" else "Financial management", onBack = onBack) {
        LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                PremiumHeader(
                    eyebrow = if (isBn) "অর্থ বিভাগ" else "Finance desk",
                    title = if (isBn) "সামগ্রিক আর্থিক অবস্থা" else "Financial overview",
                    subtitle = if (isBn) "শুধু যাচাইকৃত লেনদেন থেকে হিসাব আসবে" else "Totals are calculated only from verified transactions"
                )
            }

            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val periods = if (isBn) listOf("এই মাস", "গত মাস", "সার্বক্ষণিক") else listOf("This month", "Last month", "All time")
                    periods.forEach { label ->
                        FilterChip(selected = period == label, onClick = { period = label }, label = { Text(label) })
                    }
                }
            }

            item {
                Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF210D15)), elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)) {
                    Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF210D15), Color(0xFF411B2A)))).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(if (isBn) "নেট ব্যালেন্স" else "Net balance", style = MaterialTheme.typography.labelLarge, color = Color(0xFFB9A8AC))
                                Text(if (isBn) "তথ্য পাওয়া যায়নি" else "Data unavailable", style = MaterialTheme.typography.headlineSmall, color = Color(0xFFF8F1E5), fontWeight = FontWeight.Bold)
                            }
                            Surface(color = Color(0xFFD4AF37).copy(alpha = 0.14f), shape = RoundedCornerShape(999.dp)) {
                                Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Outlined.CalendarMonth, contentDescription = null, tint = Color(0xFFD4AF37), modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(5.dp))
                                    Text(period, style = MaterialTheme.typography.labelSmall, color = Color(0xFFD4AF37))
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            FinancialMetric(if (isBn) "আয়" else "Income", Icons.Outlined.ArrowDownward, Color(0xFFD4AF37), Modifier.weight(1f), isBn)
                            FinancialMetric(if (isBn) "ব্যয়" else "Expense", Icons.Outlined.ArrowUpward, Color(0xFFD9895A), Modifier.weight(1f), isBn)
                        }
                    }
                }
            }

            item {
                SectionHeader(if (isBn) "লেনদেন প্রবাহ" else "Cash flow", if (isBn) "চিত্র, ব্যাকএন্ড ডাটার পর দেখাবে" else "Chart appears after verified data is available", if (isBn) "তথ্য নেই" else "UNAVAILABLE")
                Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
                    Column(Modifier.fillMaxWidth().height(190.dp).padding(18.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(82.dp).clip(RoundedCornerShape(22.dp)).background(Color(0xFFD4AF37).copy(alpha = 0.10f)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Outlined.BarChart, contentDescription = null, tint = Color(0xFF591D2B), modifier = Modifier.size(38.dp))
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(if (isBn) "চার্টের জন্য ডাটা নেই" else "Chart data unavailable", style = MaterialTheme.typography.titleSmall)
                        Text(if (isBn) "কোনো কল্পিত গ্রাফ আঁকা হয়নি" else "No fabricated chart or values", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            item {
                SectionHeader(if (isBn) "ক্যাটাগরি বিভাজন" else "Category breakdown", if (isBn) "আয় ও ব্যয়ের ক্যাটাগরি" else "Income and expense categories")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    CategoryTile(if (isBn) "আয় ক্যাটাগরি" else "Income categories", Icons.Outlined.ArrowDownward, Modifier.weight(1f), isBn)
                    CategoryTile(if (isBn) "ব্যয় ক্যাটাগরি" else "Expense categories", Icons.Outlined.ArrowUpward, Modifier.weight(1f), isBn)
                }
            }

            item {
                SectionHeader(if (isBn) "সাম্প্রতিক লেনদেন" else "Recent transactions", trailing = if (isBn) "সর্বশেষ ০" else "LATEST 0")
                PremiumEmptyState(
                    icon = Icons.Outlined.ReceiptLong,
                    title = if (isBn) "কোনো লেনদেন পাওয়া যায়নি" else "No transactions available",
                    body = if (isBn) "বাস্তব ব্যাকএন্ড ও যাচাইকৃত হিসাব সংযুক্ত না হওয়া পর্যন্ত লেনদেন তালিকা শূন্য থাকবে।" else "The transaction ledger will remain empty until a verified backend is connected.",
                    actionLabel = null
                )
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun FinancialMetric(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier, isBn: Boolean) {
    Surface(modifier = modifier, shape = RoundedCornerShape(16.dp), color = Color.White.copy(alpha = 0.07f)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = RoundedCornerShape(12.dp), color = color.copy(alpha = 0.16f)) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.padding(8.dp).size(18.dp))
            }
            Spacer(Modifier.width(8.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = Color(0xFFB9A8AC))
                Text(if (isBn) "পাওয়া যায়নি" else "Unavailable", style = MaterialTheme.typography.labelLarge, color = Color(0xFFF8F1E5), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun CategoryTile(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, isBn: Boolean) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(icon, contentDescription = null, tint = Color(0xFF591D2B), modifier = Modifier.size(24.dp))
            Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text(if (isBn) "ক্যাটাগরি ডাটা নেই" else "No category data", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
