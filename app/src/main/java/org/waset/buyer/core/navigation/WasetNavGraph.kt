package org.waset.buyer.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.waset.buyer.R
import org.waset.buyer.WasetAppGraph
import org.waset.buyer.core.designsystem.component.WasetBottomNavBar
import org.waset.buyer.core.designsystem.component.WasetBottomNavItem
import org.waset.buyer.core.designsystem.component.WasetScaffold
import org.waset.buyer.core.settings.AppLanguage
import org.waset.buyer.core.settings.AppThemeMode
import org.waset.buyer.core.settings.UserPreferences
import org.waset.buyer.feature.cart.CartScreen
import org.waset.buyer.feature.categories.CategoriesScreen
import org.waset.buyer.feature.checkout.CheckoutScreen
import org.waset.buyer.feature.home.HomeScreen
import org.waset.buyer.feature.notifications.NotificationsScreen
import org.waset.buyer.feature.orders.OrdersScreen
import org.waset.buyer.feature.product.ProductDetailsScreen
import org.waset.buyer.feature.profile.ProfileSettingsScreen
import org.waset.buyer.feature.splash.SplashScreen

@Composable
fun WasetNavGraph(
    preferences: UserPreferences,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val bottomRoutes = listOf(
        WasetRoutes.Home,
        WasetRoutes.Categories,
        WasetRoutes.Cart,
        WasetRoutes.Orders,
        WasetRoutes.Profile,
    )
    val cartCount by WasetAppGraph.cartBadgeState.count.collectAsStateWithLifecycle()

    WasetScaffold(
        bottomBar = {
            if (currentRoute in bottomRoutes) {
                WasetBottomNavBar(
                    items = bottomNavItems(cartCount),
                    currentRoute = currentRoute,
                    onItemClick = { item ->
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = WasetRoutes.Splash,
            modifier = Modifier.padding(padding),
        ) {
            composable(WasetRoutes.Splash) {
                SplashScreen(
                    viewModel = viewModel(),
                    onFinished = {
                        navController.navigate(WasetRoutes.Home) {
                            popUpTo(WasetRoutes.Splash) { inclusive = true }
                        }
                    },
                )
            }
            composable(WasetRoutes.Home) {
                HomeScreen(
                    viewModel = viewModel(),
                    onProductClick = { product -> navController.navigate(WasetRoutes.productDetails(product.id)) },
                    onNotificationsClick = { navController.navigate(WasetRoutes.Notifications) },
                    onProfileClick = { navController.navigate(WasetRoutes.Profile) },
                )
            }
            composable(WasetRoutes.Categories) {
                CategoriesScreen(viewModel = viewModel())
            }
            composable(WasetRoutes.Cart) {
                CartScreen(
                    viewModel = viewModel(),
                    onCheckoutClick = { navController.navigate(WasetRoutes.Checkout) },
                    onContinueShopping = { navController.navigate(WasetRoutes.Home) },
                )
            }
            composable(WasetRoutes.Orders) {
                OrdersScreen(viewModel = viewModel())
            }
            composable(WasetRoutes.Profile) {
                ProfileSettingsScreen(
                    viewModel = viewModel(),
                    preferences = preferences,
                    onLanguageSelected = onLanguageSelected,
                    onThemeSelected = onThemeSelected,
                )
            }
            composable(WasetRoutes.Checkout) {
                CheckoutScreen(viewModel = viewModel(), onBackClick = { navController.popBackStack() })
            }
            composable(WasetRoutes.Notifications) {
                NotificationsScreen(viewModel = viewModel(), onBackClick = { navController.popBackStack() })
            }
            composable(
                route = WasetRoutes.ProductDetailsPattern,
                arguments = listOf(navArgument("productId") { type = NavType.LongType }),
            ) { entry ->
                ProductDetailsScreen(
                    productId = entry.arguments?.getLong("productId") ?: 1,
                    viewModel = viewModel(),
                    onBackClick = { navController.popBackStack() },
                )
            }
        }
    }
}

@Composable
private fun bottomNavItems(cartCount: Int): List<WasetBottomNavItem> = listOf(
    WasetBottomNavItem(WasetRoutes.Home, stringResource(R.string.home), Icons.Default.Home),
    WasetBottomNavItem(WasetRoutes.Categories, stringResource(R.string.categories), Icons.Default.Category),
    WasetBottomNavItem(WasetRoutes.Cart, stringResource(R.string.cart), Icons.Default.ShoppingCart, cartCount),
    WasetBottomNavItem(WasetRoutes.Orders, stringResource(R.string.orders), Icons.AutoMirrored.Filled.ReceiptLong),
    WasetBottomNavItem(WasetRoutes.Profile, stringResource(R.string.profile), Icons.Default.Person),
)
