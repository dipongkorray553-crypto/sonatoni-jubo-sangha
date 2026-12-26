package com.sonatoni.jubosangha.core.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sonatoni.jubosangha.core.designsystem.BrandMotion
import com.sonatoni.jubosangha.feature.activities.ActivitiesScreen
import com.sonatoni.jubosangha.feature.applications.MembershipApplicationScreen
import com.sonatoni.jubosangha.feature.auth.MemberLoginScreen
import com.sonatoni.jubosangha.feature.auth.MemberRegistrationScreen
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
import com.sonatoni.jubosangha.feature.membership.MembershipScreen
import com.sonatoni.jubosangha.feature.more.MoreScreen
import com.sonatoni.jubosangha.feature.notices.NoticeDetailsScreen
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

private fun iconForDestination(route: String): ImageVector = when (route) {
    Routes.HOME -> Icons.Outlined.Home
    Routes.NOTICES -> Icons.Outlined.Campaign
    Routes.ACTIVITIES -> Icons.Outlined.CalendarMonth
    Routes.MEMBERSHIP -> Icons.Outlined.Badge
    Routes.PROFILE -> Icons.Outlined.Person
    else -> Icons.Outlined.Home
}

private fun NavHostController.navigateToRootTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun AppRoot(homeViewModel: HomeViewModel = viewModel()) {
    val nav = rememberNavController()
    val state by homeViewModel.uiState.collectAsState()
    val isBn = state.language.code == "bn"

    val items = memberBottomDestinations.map { destination ->
        BottomItem(
            route = destination.route,
            labelBn = destination.labelBn,
            labelEn = destination.labelEn,
            icon = iconForDestination(destination.route)
        )
    }

    val backStack by nav.currentBackStackEntryAsState()
    val current = backStack?.destination?.route
    val showBottomBar = shouldShowBottomBar(current)
    val selectedTab = activeRootTabForRoute(current)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    tonalElevation = 0.dp
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        NavigationBar(
                            modifier = Modifier.fillMaxWidth(),
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            tonalElevation = 0.dp,
                            windowInsets = NavigationBarDefaults.windowInsets
                        ) {
                            items.forEach { item ->
                                val selected = selectedTab == item.route
                                val label = if (isBn) item.labelBn else item.labelEn

                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { nav.navigateToRootTab(item.route) },
                                    icon = {
                                        Icon(
                                            imageVector = item.icon,
                                            contentDescription = label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelMedium,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    alwaysShowLabel = true,
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = Routes.HOME,
            modifier = Modifier
                .padding(padding)
                .consumeWindowInsets(padding),
            enterTransition = {
                fadeIn(animationSpec = tween(BrandMotion.ENTER_DURATION_MS))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(BrandMotion.EXIT_DURATION_MS))
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(BrandMotion.ENTER_DURATION_MS))
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(BrandMotion.EXIT_DURATION_MS))
            }
        ) {
            // --- Five primary Public + Member root destinations ---
            composable(Routes.HOME) {
                HomeScreen(
                    state = state,
                    onToggleLanguage = homeViewModel::toggleLanguage,
                    onToggleTheme = homeViewModel::toggleTheme,
                    onOpenNotifications = {
                        nav.navigate(Routes.NOTIFICATIONS)
                    },
                    onOpenProfile = {
                        nav.navigateToRootTab(Routes.PROFILE)
                    },
                    onOpenMembers = {
                        nav.navigate(Routes.MEMBERS)
                    },
                    onOpenNotices = {
                        nav.navigateToRootTab(Routes.NOTICES)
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
                    onOpenMembership = {
                        nav.navigateToRootTab(Routes.MEMBERSHIP)
                    },
                    onOpenPublicProfile = {
                        nav.navigate(Routes.PUBLIC_PROFILE)
                    }
                )
            }

            composable(Routes.NOTICES) {
                NoticesScreen(
                    isBn = isBn,
                    onBack = null,
                    onOpenNotice = { nav.navigate(Routes.noticeDetails(it)) }
                )
            }

            composable(
                Routes.NOTICE_DETAILS,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) {
                NoticeDetailsScreen(
                    isBn = isBn,
                    id = it.arguments?.getString("id") ?: "",
                    onBack = { nav.popBackStack() }
                )
            }

            composable(Routes.ACTIVITIES) {
                ActivitiesScreen(
                    isBn = isBn,
                    onOpenEvents = { nav.navigate(Routes.EVENTS) },
                    onOpenMeetings = { nav.navigate(Routes.MEETINGS) },
                    onOpenGallery = { nav.navigate(Routes.GALLERY) }
                )
            }

            composable(Routes.MEMBERSHIP) {
                MembershipScreen(
                    isBn = isBn,
                    onOpenApplication = { nav.navigate(Routes.MEMBERSHIP_APPLICATION) },
                    onOpenMembers = { nav.navigate(Routes.MEMBERS) },
                    onOpenCommittee = { nav.navigate(Routes.COMMITTEE) },
                    onOpenPublicProfile = { nav.navigate(Routes.PUBLIC_PROFILE) }
                )
            }

            composable(Routes.PROFILE) {
                ProfileScreen(
                    isBn = isBn,
                    onBack = null,
                    onOpenSettings = { nav.navigate(Routes.SETTINGS) },
                    onOpenNotifications = { nav.navigate(Routes.NOTIFICATIONS) },
                    onOpenDonations = { nav.navigate(Routes.DONATIONS) },
                    onOpenFinance = { nav.navigate(Routes.FINANCE) },
                    onOpenPublicProfile = { nav.navigate(Routes.PUBLIC_PROFILE) },
                    onOpenGallery = { nav.navigate(Routes.GALLERY) },
                    onOpenMore = { nav.navigate(Routes.MORE) },
                    onOpenMemberLogin = { nav.navigate(Routes.MEMBER_LOGIN) },
                    onOpenMemberRegister = { nav.navigate(Routes.MEMBER_REGISTER) }
                )
            }

            // --- Pushed member-facing sub-screens (bottom navigation hidden) ---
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
                MoreScreen(
                    isBn = isBn,
                    onOpen = { nav.navigate(it) },
                    onBack = { nav.popBackStack() }
                )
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

            composable(Routes.COMMITTEE) {
                CommitteeScreen(isBn, onBack = { nav.popBackStack() })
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

            // Admin & admission approval destinations are intentionally detached from this
            // Public + Member NavHost (belong to a separate future Admin application).
        }
    }
}
