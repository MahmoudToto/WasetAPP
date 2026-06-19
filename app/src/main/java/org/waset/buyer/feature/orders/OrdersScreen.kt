package org.waset.buyer.feature.orders

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetEmptyState
import org.waset.buyer.core.designsystem.component.WasetPullToRefreshBox
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetTopAppBar

@Composable
fun OrdersScreen(
    viewModel: OrdersViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        WasetTopAppBar(title = stringResource(R.string.orders))
        WasetScreenContainer(modifier = Modifier.weight(1f)) {
            WasetPullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = viewModel::refresh,
            ) {
                WasetEmptyState(
                    title = stringResource(R.string.orders_placeholder_title),
                    message = stringResource(R.string.checkout_info),
                )
            }
        }
    }
}
