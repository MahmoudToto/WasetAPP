package org.waset.buyer.feature.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetBadge
import org.waset.buyer.core.designsystem.component.WasetBadgeTone
import org.waset.buyer.core.designsystem.component.WasetCompactProductCard
import org.waset.buyer.core.designsystem.component.WasetInfoWarningBar
import org.waset.buyer.core.designsystem.component.WasetPriceText
import org.waset.buyer.core.designsystem.component.WasetProductImageCarousel
import org.waset.buyer.core.designsystem.component.WasetQuantityStepper
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetSellerHeaderCard
import org.waset.buyer.core.designsystem.component.WasetTopAppBar
import org.waset.buyer.core.designsystem.component.WasetOldPriceText
import org.waset.buyer.core.designsystem.component.WasetPrimaryButton
import org.waset.buyer.core.designsystem.theme.WasetElevation
import org.waset.buyer.core.designsystem.theme.WasetSpacing

@Composable
fun ProductDetailsScreen(
    productId: Long,
    viewModel: ProductDetailsViewModel,
    onBackClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(productId) {
        viewModel.selectProduct(productId)
    }

    val product = uiState.product ?: return

    Column {
        WasetTopAppBar(title = product.name, onNavigationClick = onBackClick)
        WasetScreenContainer(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = WasetSpacing.screen),
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.xl),
                contentPadding = PaddingValues(bottom = WasetSpacing.xxl),
            ) {
                item {
                    WasetProductImageCarousel(
                        imageUrls = product.imageUrls,
                        contentDescription = product.name,
                    )
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
                        Text(product.name, style = MaterialTheme.typography.headlineSmall)
                        WasetSellerHeaderCard(seller = product.seller)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            WasetPriceText(product.price.formatted)
                            product.oldPrice?.let { WasetOldPriceText(it.formatted) }
                            product.discountPercent?.let { WasetBadge("-$it%", tone = WasetBadgeTone.Error) }
                        }
                        WasetBadge(
                            text = stringResource(if (product.isInStock) R.string.stock_status else R.string.empty_state),
                            tone = if (product.isInStock) WasetBadgeTone.Success else WasetBadgeTone.Warning,
                        )
                        Text(
                            text = "${stringResource(R.string.unit)}: ${product.unit}",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Text(text = stringResource(R.string.description), style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = product.description,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        if (!product.seller.isOpen) {
                            WasetInfoWarningBar(stringResource(R.string.seller_closed_warning))
                        }
                    }
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(stringResource(R.string.quantity), style = MaterialTheme.typography.titleMedium)
                        WasetQuantityStepper(
                            quantity = uiState.quantity,
                            onIncrease = viewModel::increaseQuantity,
                            onDecrease = viewModel::decreaseQuantity,
                        )
                    }
                }
                item {
                    Text(stringResource(R.string.related_products), style = MaterialTheme.typography.titleLarge)
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
                        items(uiState.relatedProducts) { related ->
                            WasetCompactProductCard(product = related, onClick = { viewModel.selectProduct(related.id) })
                        }
                    }
                }
            }
        }
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = WasetElevation.raised,
        ) {
            WasetPrimaryButton(
                text = stringResource(R.string.add_to_cart),
                onClick = viewModel::addToCart,
                enabled = product.isInStock && !uiState.isAdding,
                modifier = Modifier.padding(WasetSpacing.lg),
            )
        }
    }
}
