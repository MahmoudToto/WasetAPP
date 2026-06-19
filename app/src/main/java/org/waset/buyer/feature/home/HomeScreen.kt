package org.waset.buyer.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetCategoryCard
import org.waset.buyer.core.designsystem.component.WasetEmptyState
import org.waset.buyer.core.designsystem.component.WasetErrorState
import org.waset.buyer.core.designsystem.component.WasetFullScreenLoading
import org.waset.buyer.core.designsystem.component.WasetIconButton
import org.waset.buyer.core.designsystem.component.WasetOfferBanner
import org.waset.buyer.core.designsystem.component.WasetProductCard
import org.waset.buyer.core.designsystem.component.WasetPullToRefreshBox
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetSearchBar
import org.waset.buyer.core.designsystem.component.WasetSectionHeader
import org.waset.buyer.core.designsystem.component.WasetSellerCard
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.HomeSectionType
import org.waset.buyer.domain.model.Product

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onProductClick: (Product) -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarMessage = uiState.snackbarMessage?.let { message -> homeSnackbarText(message) }

    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage != null) {
            snackbarHostState.showSnackbar(snackbarMessage)
            viewModel.consumeSnackbar()
        }
    }

    WasetScreenContainer(contentPadding = PaddingValues(WasetSpacing.screen)) {
        Box(modifier = Modifier.fillMaxSize()) {
            WasetPullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = viewModel::refresh,
                modifier = Modifier.fillMaxSize(),
            ) {
                when {
                    uiState.isLoading -> WasetFullScreenLoading()
                    uiState.errorMessage != null && uiState.sections.isEmpty() -> {
                        WasetErrorState(
                            message = uiState.errorMessage.orEmpty(),
                            modifier = Modifier.align(Alignment.Center),
                            onRetry = viewModel::retry,
                        )
                    }
                    uiState.isEmpty -> {
                        WasetEmptyState(
                            title = stringResource(R.string.home_empty_title),
                            message = stringResource(R.string.home_empty_message),
                            modifier = Modifier.align(Alignment.Center),
                            actionText = stringResource(R.string.refresh),
                            onActionClick = viewModel::refresh,
                        )
                    }
                    else -> HomeContent(
                        uiState = uiState,
                        onSearchChanged = viewModel::onSearchChanged,
                        onProductClick = onProductClick,
                        onNotificationsClick = onNotificationsClick,
                        onProfileClick = onProfileClick,
                        onAddToCart = viewModel::addToCart,
                    )
                }
            }
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }
    }
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onSearchChanged: (String) -> Unit,
    onProductClick: (Product) -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit,
    onAddToCart: (Product) -> Unit,
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(WasetSpacing.xl),
    ) {
        item {
            HomeHeader(
                unreadCount = uiState.unreadNotifications,
                onNotificationsClick = onNotificationsClick,
                onProfileClick = onProfileClick,
            )
        }
        item {
            WasetSearchBar(
                value = uiState.searchQuery,
                onValueChange = onSearchChanged,
                placeholder = stringResource(R.string.search_hint),
            )
        }
        items(uiState.sections) { section ->
            HomeSection(
                section = section,
                onProductClick = onProductClick,
                isAdding = { productId -> productId in uiState.addingProductIds },
                onAddToCart = onAddToCart,
            )
        }
    }
}

@Composable
private fun HomeHeader(
    unreadCount: Int,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(
                text = stringResource(R.string.deliver_to),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = stringResource(R.string.sample_address),
                style = MaterialTheme.typography.titleMedium,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm)) {
            WasetIconButton(
                icon = Icons.Default.Notifications,
                contentDescription = stringResource(R.string.notifications),
                onClick = onNotificationsClick,
                badgeCount = unreadCount,
            )
            WasetIconButton(
                icon = Icons.Default.Person,
                contentDescription = stringResource(R.string.profile),
                onClick = onProfileClick,
            )
        }
    }
}

@Composable
private fun HomeSection(
    section: HomeSection,
    onProductClick: (Product) -> Unit,
    isAdding: (Long) -> Boolean,
    onAddToCart: (Product) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
        val title = sectionTitle(section)
        if (title.isNotBlank()) {
            WasetSectionHeader(title = title, onSeeAllClick = {})
        }
        when {
            section.type == HomeSectionType.Banners || section.banners.isNotEmpty() -> BannerRow(section)
            section.type == HomeSectionType.Categories || section.categories.isNotEmpty() -> CategoryRow(section)
            section.type == HomeSectionType.NearbySellers ||
                section.type == HomeSectionType.Sellers ||
                section.sellers.isNotEmpty() -> SellerRow(section)
            else -> ProductRow(
                section = section,
                onProductClick = onProductClick,
                isAdding = isAdding,
                onAddToCart = onAddToCart,
            )
        }
    }
}

@Composable
private fun BannerRow(section: HomeSection) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
        items(section.banners) { banner ->
            WasetOfferBanner(
                title = banner.title,
                subtitle = banner.subtitle,
                imageUrl = banner.imageUrl,
                modifier = Modifier.fillParentMaxWidth(),
            )
        }
    }
}

@Composable
private fun CategoryRow(section: HomeSection) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
        items(section.categories) { category ->
            WasetCategoryCard(category = category, onClick = {})
        }
    }
}

@Composable
private fun SellerRow(section: HomeSection) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
        items(section.sellers) { seller ->
            WasetSellerCard(seller = seller, onClick = {})
        }
    }
}

@Composable
private fun ProductRow(
    section: HomeSection,
    onProductClick: (Product) -> Unit,
    isAdding: (Long) -> Boolean,
    onAddToCart: (Product) -> Unit,
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
        items(section.products) { product ->
            WasetProductCard(
                product = product,
                onClick = { onProductClick(product) },
                onAddClick = { onAddToCart(product) },
                onFavoriteClick = {},
                isAdding = isAdding(product.id),
            )
        }
    }
}

@Composable
private fun sectionTitle(section: HomeSection): String {
    if (section.title.isNotBlank()) return section.title
    return when (section.type) {
        HomeSectionType.Offers -> stringResource(R.string.offers)
        HomeSectionType.BestSellers -> stringResource(R.string.best_sellers)
        HomeSectionType.NearbySellers,
        HomeSectionType.Sellers,
        -> stringResource(R.string.nearby_sellers)
        HomeSectionType.NewArrivals -> stringResource(R.string.new_arrivals)
        HomeSectionType.Categories -> stringResource(R.string.categories)
        else -> ""
    }
}

@Composable
private fun homeSnackbarText(message: HomeSnackbarMessage): String = when (message) {
    HomeSnackbarMessage.AddedToCart -> stringResource(R.string.add_to_cart_success)
    HomeSnackbarMessage.AddToCartFailed -> stringResource(R.string.add_to_cart_failed)
    HomeSnackbarMessage.CartBadgeRefreshFailed -> stringResource(R.string.cart_badge_refresh_failed)
}
