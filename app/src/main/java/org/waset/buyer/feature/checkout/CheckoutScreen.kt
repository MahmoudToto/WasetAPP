package org.waset.buyer.feature.checkout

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
import org.waset.buyer.core.designsystem.component.WasetAddressSelector
import org.waset.buyer.core.designsystem.component.WasetCheckoutSellerGroup
import org.waset.buyer.core.designsystem.component.WasetConfirmOrderButton
import org.waset.buyer.core.designsystem.component.WasetInfoWarningBar
import org.waset.buyer.core.designsystem.component.WasetOrderSummaryCard
import org.waset.buyer.core.designsystem.component.WasetPaymentMethodCard
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetTopAppBar
import org.waset.buyer.core.designsystem.theme.WasetSpacing

@Composable
fun CheckoutScreen(
    viewModel: CheckoutViewModel,
    onBackClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        WasetTopAppBar(title = stringResource(R.string.checkout), onNavigationClick = onBackClick)
        WasetScreenContainer(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = WasetSpacing.screen),
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.lg),
                contentPadding = PaddingValues(bottom = WasetSpacing.xxl),
            ) {
                item { WasetAddressSelector(address = uiState.address, onAddressClick = {}) }
                item {
                    WasetInfoWarningBar(message = stringResource(R.string.checkout_info))
                }
                items(uiState.paymentMethods) { method ->
                    WasetPaymentMethodCard(
                        method = method,
                        selected = method == uiState.selectedPaymentMethod,
                        onClick = { viewModel.selectPaymentMethod(method) },
                    )
                }
                items(uiState.groups) { group ->
                    WasetCheckoutSellerGroup(group = group)
                }
                item { WasetOrderSummaryCard(summary = uiState.summary) }
                item {
                    WasetConfirmOrderButton(
                        enabled = uiState.summary.canCheckout && !uiState.isSubmitting,
                        onClick = viewModel::confirmOrder,
                    )
                }
            }
        }
    }
}
