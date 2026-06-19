package org.waset.buyer.feature.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetCartSellerGroupCard
import org.waset.buyer.core.designsystem.component.WasetCheckoutBottomBar
import org.waset.buyer.core.designsystem.component.WasetEmptyState
import org.waset.buyer.core.designsystem.component.WasetOrderSummaryCard
import org.waset.buyer.core.designsystem.component.WasetPullToRefreshBox
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetTopAppBar
import org.waset.buyer.core.designsystem.theme.WasetSpacing

@Composable
fun CartScreen(
    viewModel: CartViewModel,
    onCheckoutClick: () -> Unit,
    onContinueShopping: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        WasetTopAppBar(title = stringResource(R.string.cart))
        WasetScreenContainer(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = WasetSpacing.screen),
        ) {
            WasetPullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = viewModel::refresh,
            ) {
                if (uiState.groups.isEmpty()) {
                    WasetEmptyState(
                        title = stringResource(R.string.empty_cart_title),
                        message = stringResource(R.string.empty_cart_message),
                        actionText = stringResource(R.string.continue_shopping),
                        onActionClick = onContinueShopping,
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(WasetSpacing.lg),
                        contentPadding = PaddingValues(bottom = WasetSpacing.xxl),
                    ) {
                        items(uiState.groups) { group ->
                            WasetCartSellerGroupCard(
                                group = group,
                                onIncrease = viewModel::increase,
                                onDecrease = viewModel::decrease,
                                onRemove = viewModel::remove,
                                onCouponChange = { coupon -> viewModel.updateCoupon(group.seller.id, coupon) },
                                onApplyCoupon = {},
                            )
                        }
                        item { WasetOrderSummaryCard(summary = uiState.summary) }
                    }
                }
            }
        }
        if (uiState.groups.isNotEmpty()) {
            WasetCheckoutBottomBar(summary = uiState.summary, onCheckoutClick = onCheckoutClick)
        }
    }
}
