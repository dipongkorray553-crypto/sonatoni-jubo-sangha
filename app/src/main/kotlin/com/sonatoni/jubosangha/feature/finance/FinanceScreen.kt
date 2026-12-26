
package com.sonatoni.jubosangha.feature.finance

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.ArrowUpward
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.core.ui.PremiumEmptyState
import com.sonatoni.jubosangha.core.ui.PremiumHeader
import com.sonatoni.jubosangha.core.ui.ScreenScaffold
import com.sonatoni.jubosangha.core.ui.SectionHeader

@Composable
fun FinanceScreen(
    isBn: Boolean,
    onBack: () -> Unit,
    onOpenIncomeExpense: () -> Unit,
    onOpenReports: () -> Unit
) {
    val periods = if (isBn) {
        listOf("এই মাস", "গত মাস", "সার্বক্ষণিক")
    } else {
        listOf("This month", "Last month", "All time")
    }

    var period by remember(isBn) {
        mutableStateOf(periods.first())
    }

    val primary = MaterialTheme.colorScheme.primary
    val gold = MaterialTheme.colorScheme.tertiary
    val surface = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onSurface

    ScreenScaffold(
        title = if (isBn) "আর্থিক ব্যবস্থাপনা" else "Financial Management",
        onBack = onBack
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                horizontal = 18.dp,
                vertical = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            item {
                PremiumHeader(
                    eyebrow = if (isBn) "সংগঠনের অর্থ বিভাগ" else "PUBLIC FINANCE DESK",
                    title = if (isBn) "আর্থিক স্বচ্ছতা" else "Financial Transparency",
                    subtitle = if (isBn)
                        "সংগঠনের প্রকাশযোগ্য আয়, ব্যয় ও অনুদানের হিসাব"
                    else
                        "Public overview of organizational income, expenses and donations"
                )
            }

            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = primary.copy(alpha = 0.08f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            Icons.Outlined.Info,
                            contentDescription = null,
                            tint = primary
                        )

                        Text(
                            text = if (isBn)
                                "এই ড্যাশবোর্ডের প্রকাশযোগ্য তথ্য সবাই দেখতে পারবেন।"
                            else
                                "Public financial information is visible to everyone.",
                            style = MaterialTheme.typography.bodySmall,
                            color = textColor
                        )
                    }
                }
            }

            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "সময়কাল নির্বাচন" else "Select Period",
                        subtitle = if (isBn)
                            "যে সময়ের হিসাব দেখতে চান"
                        else
                            "Choose the reporting period"
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(periods) { label ->
                            FilterChip(
                                selected = period == label,
                                onClick = { period = label },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = primary
                    ),
                    elevation = CardDefaults.cardElevation(5.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        primary,
                                        primary.copy(alpha = 0.78f),
                                        MaterialTheme.colorScheme.secondary
                                    )
                                )
                            )
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                Text(
                                    if (isBn) "নেট ব্যালেন্স" else "Net Balance",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )

                                Text(
                                    if (isBn) "তথ্য পাওয়া যায়নি" else "Data Unavailable",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }

                            Surface(
                                color = gold.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(50.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(
                                        horizontal = 11.dp,
                                        vertical = 8.dp
                                    ),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        Icons.Outlined.CalendarMonth,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(16.dp)
                                    )

                                    Text(
                                        period,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FinancialMetric(
                                label = if (isBn) "মোট আয়" else "Total Income",
                                icon = Icons.Outlined.ArrowDownward,
                                modifier = Modifier.weight(1f),
                                isBn = isBn
                            )

                            FinancialMetric(
                                label = if (isBn) "মোট ব্যয়" else "Total Expense",
                                icon = Icons.Outlined.ArrowUpward,
                                modifier = Modifier.weight(1f),
                                isBn = isBn
                            )
                        }
                    }
                }
            }

            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "আর্থিক প্রবাহ" else "Financial Activity",
                        subtitle = if (isBn)
                            "আয় ও ব্যয়ের পরিসংখ্যান"
                        else
                            "Income and expense statistics",
                        trailing = if (isBn) "ডাটা নেই" else "NO DATA"
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = surface
                        ),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(65.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(gold.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Outlined.BarChart,
                                    contentDescription = null,
                                    tint = primary,
                                    modifier = Modifier.size(34.dp)
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            Text(
                                if (isBn) "চার্টের তথ্য এখনো নেই"
                                else "Chart Data Unavailable",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (isBn)
                                    "যাচাইকৃত আর্থিক তথ্য সংযুক্ত হলে চার্ট দেখা যাবে।"
                                else
                                    "Charts will appear after verified financial data is connected.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item {
                SectionHeader(
                    title = if (isBn) "আর্থিক ব্যবস্থাপনা" else "Financial Management",
                    subtitle = if (isBn)
                        "বিস্তারিত হিসাব ও রিপোর্ট দেখুন"
                    else
                        "Explore detailed records and reports"
                )
            }

            item {
                ActionCard(
                    title = if (isBn) "আয় ও ব্যয়ের হিসাব"
                    else "Income & Expense Records",
                    description = if (isBn)
                        "সংগঠনের আয়, ব্যয় এবং লেনদেনের বিস্তারিত দেখুন।"
                    else
                        "View organizational income, expenses and transaction details.",
                    icon = Icons.Outlined.AccountBalanceWallet,
                    buttonLabel = if (isBn) "হিসাব দেখুন" else "View Records",
                    onClick = onOpenIncomeExpense
                )
            }

            item {
                ActionCard(
                    title = if (isBn) "আর্থিক রিপোর্ট"
                    else "Financial Reports",
                    description = if (isBn)
                        "সংগঠনের আর্থিক প্রতিবেদন ও সারসংক্ষেপ দেখুন।"
                    else
                        "View organizational financial reports and summaries.",
                    icon = Icons.Outlined.Assessment,
                    buttonLabel = if (isBn) "রিপোর্ট দেখুন" else "View Reports",
                    onClick = onOpenReports
                )
            }

            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "সাম্প্রতিক লেনদেন"
                        else "Recent Transactions",
                        subtitle = if (isBn)
                            "প্রকাশযোগ্য যাচাইকৃত লেনদেন"
                        else
                            "Published verified transactions",
                        trailing = if (isBn) "তথ্য নেই" else "UNAVAILABLE"
                    )

                    PremiumEmptyState(
                        icon = Icons.Outlined.ReceiptLong,
                        title = if (isBn)
                            "কোনো লেনদেন পাওয়া যায়নি"
                        else
                            "No Transactions Available",
                        body = if (isBn)
                            "যাচাইকৃত লেনদেনের তথ্য সংযুক্ত হলে এখানে প্রকাশ করা হবে।"
                        else
                            "Verified and publishable transactions will appear here after backend connection.",
                        actionLabel = null
                    )
                }
            }

            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = surface
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            if (isBn) "তথ্যের গোপনীয়তা"
                            else "Financial Data Privacy",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = if (isBn)
                                "ব্যক্তিগত ও সংবেদনশীল আর্থিক তথ্য প্রকাশ করা হবে না। শুধুমাত্র অনুমোদিত প্রকাশযোগ্য হিসাব দেখানো হবে।"
                            else
                                "Personal and sensitive financial information will not be exposed. Only authorized public financial records will be displayed.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    description: String,
    icon: ImageVector,
    buttonLabel: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(15.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                ) {
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(12.dp).size(25.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(buttonLabel)
            }
        }
    }
}

@Composable
private fun FinancialMetric(
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    isBn: Boolean
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(
                if (isBn) "ডাটা পাওয়া যায়নি" else "Unavailable",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
