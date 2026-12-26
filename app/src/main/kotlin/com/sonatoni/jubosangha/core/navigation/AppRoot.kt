
package com.sonatoni.jubosangha.core.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ListAlt
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sonatoni.jubosangha.feature.auth.AdminLoginScreen
import com.sonatoni.jubosangha.feature.auth.MemberLoginScreen
import com.sonatoni.jubosangha.feature.auth.MemberRegistrationScreen
import com.sonatoni.jubosangha.feature.auth.UnauthorizedAdminScreen
import com.sonatoni.jubosangha.feature.applications.MembershipApplicationScreen
import com.sonatoni.jubosangha.feature.committee.CommitteeScreen
import com.sonatoni.jubosangha.feature.events.EventDetailsScreen
import com.sonatoni.jubosangha.feature.events.EventsScreen
import com.sonatoni.jubosangha.feature.finance.DonationsScreen
import com.sonatoni.jubosangha.feature.finance.FinanceScreen
import com.sonatoni.jubosangha.feature.finance.IncomeExpenseScreen
import com.sonatoni.jubosangha.feature.finance.ReceiptScreen
import com.sonatoni.jubosangha.feature.finance.ReportsScreen
import com.sonatoni.jubosangha.feature.gallery.GalleryScreen
import com.sonatoni.jubosangha.feature.home.HomeScreen
import com.sonatoni.jubosangha.feature.home.HomeViewModel
import com.sonatoni.jubosangha.feature.meetings.MeetingsScreen
import com.sonatoni.jubosangha.feature.members.MemberDetailsScreen
import com.sonatoni.jubosangha.feature.members.MembersScreen
import com.sonatoni.jubosangha.feature.more.MoreScreen
import com.sonatoni.jubosangha.feature.notices.NoticesScreen
import com.sonatoni.jubosangha.feature.notifications.NotificationsScreen
import com.sonatoni.jubosangha.feature.profile.ProfileScreen
import com.sonatoni.jubosangha.feature.profile.PublicProfileScreen
import com.sonatoni.jubosangha.feature.settings.SettingsScreen

data class BottomItem(
    val route: String,
    val labelBn: String,
    val labelEn: String,
    val icon: ImageVector
)

@Composable
fun AppRoot(homeViewModel: HomeViewModel = viewModel()) {
    val nav = rememberNavController()
    val state by homeViewModel.uiState.collectAsState()
    val isBn = state.language.code == "bn"

    val items = listOf(
        BottomItem(Routes.HOME, "হোম", "Home", Icons.Outlined.Home),
        BottomItem(Routes.MEMBERS, "সদস্য", "Members", Icons.Outlined.People),
        BottomItem(
            Routes.FINANCE,
            "হিসাব",
            "Finance",
            Icons.Outlined.AccountBalanceWallet
        ),
        BottomItem(Routes.MORE, "আরও", "More", Icons.Outlined.GridView)
    )

    val backStack by nav.currentBackStackEntryAsState()
    val current = backStack?.destination?.route

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                shape = RoundedCornerShape(26.dp),
                color = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
                shadowElevation = 12.dp,
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
                )
            ) {
                NavigationBar(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    tonalElevation = 0.dp
                ) {
                    items.forEach { item ->
                        val selected =
                            current == item.route ||
                                (
                                    item.route == Routes.FINANCE &&
                                        current == Routes.INCOME_EXPENSE
                                )

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                nav.navigate(item.route) {
                                    popUpTo(
                                        nav.graph.findStartDestination().id
                                    ) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.labelEn
                                )
                            },
                            label = {
                                Text(
                                    text = if (isBn) item.labelBn else item.labelEn,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            alwaysShowLabel = true,
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor =
                                    MaterialTheme.colorScheme.primary,
                                selectedTextColor =
                                    MaterialTheme.colorScheme.primary,
                                unselectedIconColor =
                                    MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor =
                                    MaterialTheme.colorScheme.onSurfaceVariant,
                                indicatorColor =
                                    MaterialTheme.colorScheme.primary.copy(
                                        alpha = 0.13f
                                    )
                            )
                        )
                    }
                }
            }
        }
    ) { padding ->

        NavHost(
            navController = nav,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(padding)
        ) {

            composable(Routes.HOME) {
                HomeScreen(
                    state = state,
                    onToggleLanguage = homeViewModel::toggleLanguage,
                    onToggleTheme = homeViewModel::toggleTheme,
                    onOpenNotifications = {
                        nav.navigate(Routes.NOTIFICATIONS)
                    },
                    onOpenProfile = {
                        nav.navigate(Routes.PROFILE)
                    },
                    onOpenMembers = {
                        nav.navigate(Routes.MEMBERS)
                    },
                    onOpenNotices = {
                        nav.navigate(Routes.NOTICES)
                    },
                    onOpenEvents = {
                        nav.navigate(Routes.EVENTS)
                    },
                    onOpenFinance = {
                        nav.navigate(Routes.FINANCE)
                    },
                    onOpenMeetings = {
                        nav.navigate(Routes.MEETINGS)
                    },
                    onOpenGallery = {
                        nav.navigate(Routes.GALLERY)
                    },
                    onOpenApplications = {
                        nav.navigate(Routes.APPLICATION_APPROVAL)
                    },
                    onOpenPublicProfile = {
                        nav.navigate(Routes.PUBLIC_PROFILE)
                    }
                )
            }

            composable(Routes.MEMBERS) {
                MembersScreen(
                    isBn,
                    onBack = { nav.popBackStack() },
                    onMember = { nav.navigate(Routes.memberDetails(it)) },
                    onApply = { nav.navigate(Routes.MEMBERSHIP_APPLICATION) }
                )
            }

            composable(Routes.FINANCE) {
                FinanceScreen(
                    isBn,
                    onBack = { nav.popBackStack() },
                    onOpenIncomeExpense = { nav.navigate(Routes.INCOME_EXPENSE) },
                    onOpenReports = { nav.navigate(Routes.REPORTS) }
                )
            }

            composable(Routes.MORE) {
                MoreScreen(isBn, onOpen = { nav.navigate(it) })
            }

            composable(Routes.PUBLIC_PROFILE) {
                PublicProfileScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(
                Routes.MEMBER_DETAILS,
                arguments = listOf(
                    navArgument("id") { type = NavType.StringType }
                )
            ) {
                MemberDetailsScreen(
                    isBn,
                    it.arguments?.getString("id") ?: "",
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.MEMBERSHIP_APPLICATION) {
                MembershipApplicationScreen(
                    isBn,
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.APPLICATION_APPROVAL) {
                UnauthorizedAdminScreen(
                    isBn,
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.COMMITTEE) {
                CommitteeScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.NOTICES) {
                NoticesScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.EVENTS) {
                EventsScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(
                Routes.EVENT_DETAILS,
                arguments = listOf(
                    navArgument("id") { type = NavType.StringType }
                )
            ) {
                EventDetailsScreen(
                    isBn,
                    it.arguments?.getString("id") ?: "",
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.MEETINGS) {
                MeetingsScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.DONATIONS) {
                DonationsScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.INCOME_EXPENSE) {
                IncomeExpenseScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.RECEIPT) {
                ReceiptScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.REPORTS) {
                ReportsScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.GALLERY) {
                GalleryScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.NOTIFICATIONS) {
                NotificationsScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.PROFILE) {
                ProfileScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.ADMIN) {
                UnauthorizedAdminScreen(isBn, onBack = { nav.popBackStack() })
            }

            composable(Routes.SETTINGS) {
                SettingsScreen(
                    isBn,
                    darkTheme = state.darkTheme,
                    onBack = { nav.popBackStack() },
                    onToggleTheme = homeViewModel::toggleTheme,
                    onToggleLanguage = homeViewModel::toggleLanguage
                )
            }

            composable(Routes.MEMBER_LOGIN) {
                MemberLoginScreen(
                    isBn,
                    onLoginUnavailable = {},
                    onRegister = { nav.navigate(Routes.MEMBER_REGISTER) },
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.MEMBER_REGISTER) {
                MemberRegistrationScreen(
                    isBn,
                    onRegisterUnavailable = {},
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.ADMIN_LOGIN) {
                AdminLoginScreen(
                    isBn,
                    onLoginUnavailable = {},
                    onBack = { nav.popBackStack() }
                )
            }
        }
    }
}
