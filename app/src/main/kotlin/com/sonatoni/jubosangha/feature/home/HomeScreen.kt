
package com.sonatoni.jubosangha.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Groups2
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.R
import com.sonatoni.jubosangha.core.designsystem.Gold
import com.sonatoni.jubosangha.core.designsystem.Maroon
import com.sonatoni.jubosangha.core.designsystem.Saffron
import com.sonatoni.jubosangha.core.designsystem.SuccessGreen
import com.sonatoni.jubosangha.core.ui.OrganizationHero
import com.sonatoni.jubosangha.core.ui.PremiumEmptyState
import com.sonatoni.jubosangha.core.ui.PremiumHeader
import com.sonatoni.jubosangha.core.ui.QuickActionTile
import com.sonatoni.jubosangha.core.ui.SectionHeader
import com.sonatoni.jubosangha.core.ui.StatisticTile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: HomeUiState,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenMembers: () -> Unit,
    onOpenNotices: () -> Unit,
    onOpenEvents: () -> Unit,
    onOpenFinance: () -> Unit,
    onOpenMeetings: () -> Unit,
    onOpenGallery: () -> Unit,
    onOpenApplications: () -> Unit,
    onOpenPublicProfile: () -> Unit
) {
    val isBn = state.language == AppLanguage.BN
    val unavailable = if (isBn) "পাওয়া যায়নি" else "Unavailable"

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(
                                id = R.drawable.sonatoni_main_emblem
                            ),
                            contentDescription = if (isBn)
                                "সোনাতনী যুব সংঘের লোগো"
                            else
                                "Sonatoni Youth Association Logo",
                            modifier = Modifier.size(44.dp),
                            contentScale = ContentScale.Fit
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Column(
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = if (isBn) "সোনাতনী যুব সংঘ"
                                else "Sonatoni Youth Association",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Text(
                                text = if (isBn) "সদস্য পোর্টাল"
                                else "MEMBER PORTAL",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleLanguage,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            Icons.Outlined.Language,
                            contentDescription = "Language"
                        )
                    }

                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = if (state.darkTheme)
                                Icons.Outlined.LightMode
                            else
                                Icons.Outlined.DarkMode,
                            contentDescription = "Theme"
                        )
                    }

                    IconButton(
                        onClick = onOpenNotifications,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            Icons.Outlined.Notifications,
                            contentDescription = "Notifications"
                        )
                    }

                    IconButton(
                        onClick = onOpenProfile,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            Icons.Outlined.Person,
                            contentDescription = "Profile"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 18.dp,
                end = 18.dp,
                top = 12.dp,
                bottom = 30.dp
            ),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {

            // Welcome section
            item {
                PremiumHeader(
                    eyebrow = "UNITY • SERVICE • CULTURE",
                    title = if (isBn) "আপনাকে স্বাগতম"
                    else "Welcome",
                    subtitle = if (isBn)
                        "একতা, সেবা ও সংস্কৃতির বন্ধনে আমরা একসাথে।"
                    else
                        "Together through unity, service and culture.",
                    trailing = null
                )
            }

            // Organization identity
            item {
                OrganizationHero(
                    titleBn = state.organizationNameBn,
                    titleEn = state.organizationNameEn,
                    isBn = isBn,
                    badge = if (isBn)
                        "সার্ভার সংযুক্ত নয়"
                    else
                        "SERVER NOT CONNECTED"
                )
            }

            // Statistics
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "সংগঠনের পরিসংখ্যান"
                        else "Organization Statistics",
                        subtitle = if (isBn)
                            "যাচাইকৃত ডাটা সংযোগের পর তথ্য দেখানো হবে"
                        else
                            "Verified organization data will appear here",
                        trailing = if (isBn) "লাইভ নয়" else "NOT LIVE"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatisticTile(
                            label = if (isBn) "মোট সদস্য" else "Total Members",
                            icon = Icons.Outlined.Groups,
                            accent = Maroon,
                            unavailable = unavailable,
                            modifier = Modifier.weight(1f),
                            onClick = onOpenMembers
                        )

                        StatisticTile(
                            label = if (isBn) "সক্রিয় সদস্য" else "Active Members",
                            icon = Icons.Outlined.VerifiedUser,
                            accent = SuccessGreen,
                            unavailable = unavailable,
                            modifier = Modifier.weight(1f),
                            onClick = onOpenMembers
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatisticTile(
                            label = if (isBn) "অপেক্ষমাণ আবেদন" else "Pending Applications",
                            icon = Icons.Outlined.Campaign,
                            accent = Saffron,
                            unavailable = unavailable,
                            modifier = Modifier.weight(1f),
                            onClick = onOpenApplications
                        )

                        StatisticTile(
                            label = if (isBn) "মোট অনুদান" else "Total Donations",
                            icon = Icons.Outlined.AccountBalanceWallet,
                            accent = Gold,
                            unavailable = unavailable,
                            modifier = Modifier.weight(1f),
                            onClick = onOpenFinance
                        )
                    }
                }
            }

            // Quick navigation
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "দ্রুত কার্যক্রম"
                        else "Quick Actions",
                        subtitle = if (isBn)
                            "প্রয়োজনীয় সেবাগুলো এক জায়গায়"
                        else
                            "Essential organization services"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionTile(
                            title = if (isBn) "সদস্য" else "Members",
                            subtitle = if (isBn) "সদস্য তালিকা" else "Directory",
                            icon = Icons.Outlined.Groups2,
                            accent = Maroon,
                            onClick = onOpenMembers,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "নোটিশ" else "Notices",
                            subtitle = if (isBn) "ঘোষণা" else "Updates",
                            icon = Icons.Outlined.Campaign,
                            accent = Saffron,
                            onClick = onOpenNotices,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "ইভেন্ট" else "Events",
                            subtitle = if (isBn) "ক্যালেন্ডার" else "Calendar",
                            icon = Icons.Outlined.CalendarMonth,
                            accent = Gold,
                            onClick = onOpenEvents,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionTile(
                            title = if (isBn) "সভা" else "Meetings",
                            subtitle = if (isBn) "সময়সূচি" else "Schedule",
                            icon = Icons.Outlined.Groups,
                            accent = SuccessGreen,
                            onClick = onOpenMeetings,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "গ্যালারি" else "Gallery",
                            subtitle = if (isBn) "ছবি ও মিডিয়া" else "Media",
                            icon = Icons.Outlined.PhotoLibrary,
                            accent = Saffron,
                            onClick = onOpenGallery,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "প্রোফাইল" else "Profile",
                            subtitle = if (isBn) "সংগঠন পরিচিতি" else "Organization",
                            icon = Icons.Outlined.Business,
                            accent = Maroon,
                            onClick = onOpenPublicProfile,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Finance overview
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "আর্থিক ব্যবস্থাপনা"
                        else "Financial Management",
                        subtitle = if (isBn)
                            "আয়, ব্যয় ও অনুদানের হিসাব"
                        else
                            "Income, expenses and donations"
                    )

                    QuickActionTile(
                        title = if (isBn) "আর্থিক সারসংক্ষেপ"
                        else "Financial Overview",
                        subtitle = if (isBn)
                            "প্রকৃত লেনদেনের তথ্য সংযুক্ত হলে দেখা যাবে"
                        else
                            "Verified transaction data required",
                        icon = Icons.Outlined.AccountBalanceWallet,
                        accent = Gold,
                        onClick = onOpenFinance,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Events
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "আসন্ন ইভেন্ট"
                        else "Upcoming Events",
                        subtitle = if (isBn)
                            "সংগঠনের কার্যক্রম ও অনুষ্ঠান"
                        else
                            "Organization activities and programs"
                    )

                    PremiumEmptyState(
                        icon = Icons.Outlined.CalendarMonth,
                        title = if (isBn)
                            "এখনো কোনো ইভেন্ট নেই"
                        else
                            "No Events Available",
                        body = if (isBn)
                            "প্রকৃত ইভেন্টের তথ্য সংযুক্ত হলে এখানে প্রদর্শিত হবে।"
                        else
                            "Verified event information will appear here after data connection."
                    )
                }
            }

            // Notices
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "সর্বশেষ নোটিশ"
                        else "Latest Notices",
                        subtitle = if (isBn)
                            "সংগঠনের গুরুত্বপূর্ণ ঘোষণা"
                        else
                            "Important organization announcements"
                    )

                    PremiumEmptyState(
                        icon = Icons.Outlined.Info,
                        title = if (isBn)
                            "এখনো কোনো নোটিশ নেই"
                        else
                            "No Notices Available",
                        body = if (isBn)
                            "প্রকাশিত নোটিশ ডাটাবেসে যুক্ত হলে এখানে দেখা যাবে।"
                        else
                            "Published notices will appear here after backend connection."
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
        )
                    }
                }
            }

            // Quick navigation
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "দ্রুত কার্যক্রম"
                        else "Quick Actions",
                        subtitle = if (isBn)
                            "প্রয়োজনীয় সেবাগুলো এক জায়গায়"
                        else
                            "Essential organization services"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionTile(
                            title = if (isBn) "সদস্য" else "Members",
                            subtitle = if (isBn) "সদস্য তালিকা" else "Directory",
                            icon = Icons.Outlined.Groups2,
                            accent = Maroon,
                            onClick = onOpenMembers,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "নোটিশ" else "Notices",
                            subtitle = if (isBn) "ঘোষণা" else "Updates",
                            icon = Icons.Outlined.Campaign,
                            accent = Saffron,
                            onClick = onOpenNotices,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "ইভেন্ট" else "Events",
                            subtitle = if (isBn) "ক্যালেন্ডার" else "Calendar",
                            icon = Icons.Outlined.CalendarMonth,
                            accent = Gold,
                            onClick = onOpenEvents,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionTile(
                            title = if (isBn) "সভা" else "Meetings",
                            subtitle = if (isBn) "সময়সূচি" else "Schedule",
                            icon = Icons.Outlined.Groups,
                            accent = SuccessGreen,
                            onClick = onOpenMeetings,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "গ্যালারি" else "Gallery",
                            subtitle = if (isBn) "ছবি ও মিডিয়া" else "Media",
                            icon = Icons.Outlined.PhotoLibrary,
                            accent = Saffron,
                            onClick = onOpenGallery,
                            modifier = Modifier.weight(1f)
                        )

                        QuickActionTile(
                            title = if (isBn) "প্রোফাইল" else "Profile",
                            subtitle = if (isBn) "সংগঠন পরিচিতি" else "Organization",
                            icon = Icons.Outlined.Business,
                            accent = Maroon,
                            onClick = onOpenPublicProfile,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Finance overview
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "আর্থিক ব্যবস্থাপনা"
                        else "Financial Management",
                        subtitle = if (isBn)
                            "আয়, ব্যয় ও অনুদানের হিসাব"
                        else
                            "Income, expenses and donations"
                    )

                    QuickActionTile(
                        title = if (isBn) "আর্থিক সারসংক্ষেপ"
                        else "Financial Overview",
                        subtitle = if (isBn)
                            "প্রকৃত লেনদেনের তথ্য সংযুক্ত হলে দেখা যাবে"
                        else
                            "Verified transaction data required",
                        icon = Icons.Outlined.AccountBalanceWallet,
                        accent = Gold,
                        onClick = onOpenFinance,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Events
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "আসন্ন ইভেন্ট"
                        else "Upcoming Events",
                        subtitle = if (isBn)
                            "সংগঠনের কার্যক্রম ও অনুষ্ঠান"
                        else
                            "Organization activities and programs"
                    )

                    PremiumEmptyState(
                        icon = Icons.Outlined.CalendarMonth,
                        title = if (isBn)
                            "এখনো কোনো ইভেন্ট নেই"
                        else
                            "No Events Available",
                        body = if (isBn)
                            "প্রকৃত ইভেন্টের তথ্য সংযুক্ত হলে এখানে প্রদর্শিত হবে।"
                        else
                            "Verified event information will appear here after data connection."
                    )
                }
            }

            // Notices
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SectionHeader(
                        title = if (isBn) "সর্বশেষ নোটিশ"
                        else "Latest Notices",
                        subtitle = if (isBn)
                            "সংগঠনের গুরুত্বপূর্ণ ঘোষণা"
                        else
                            "Important organization announcements"
                    )

                    PremiumEmptyState(
                        icon = Icons.Outlined.Info,
                        title = if (isBn)
                            "এখনো কোনো নোটিশ নেই"
                        else
                            "No Notices Available",
                        body = if (isBn)
                            "প্রকাশিত নোটিশ ডাটাবেসে যুক্ত হলে এখানে দেখা যাবে।"
                        else
                            "Published notices will appear here after backend connection."
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
