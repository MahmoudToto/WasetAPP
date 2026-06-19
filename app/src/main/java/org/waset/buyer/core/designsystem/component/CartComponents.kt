package org.waset.buyer.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.theme.WasetComponentPreview
import org.waset.buyer.core.designsystem.theme.WasetDimensions
import org.waset.buyer.core.designsystem.theme.WasetElevation
import org.waset.buyer.core.designsystem.theme.WasetSemanticColors
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.core.designsystem.theme.WasetTheme
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.CartItem
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.CheckoutSummary
import org.waset.buyer.domain.model.Money

@Composable
fun WasetCartSellerGroupCard(
    group: CartSellerGroup,
    onIncrease: (CartItem) -> Unit,
    onDecrease: (CartItem) -> Unit,
    onRemove: (CartItem) -> Unit,
    onCouponChange: (String) -> Unit,
    onApplyCoupon: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = WasetElevation.card),
    ) {
        Column(
            modifier = Modifier.padding(WasetSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
        ) {
            WasetSellerHeaderCard(seller = group.seller)
            group.warning?.let {
                WasetCartWarningCard(message = it)
            }
            group.items.forEach { item ->
                WasetCartItemRow(
                    item = item,
                    onIncrease = { onIncrease(item) },
                    onDecrease = { onDecrease(item) },
                    onRemove = { onRemove(item) },
                )
                WasetDivider()
            }
            WasetCouponField(
                value = group.couponCode,
                onValueChange = onCouponChange,
                onApplyClick = onApplyCoupon,
            )
        }
    }
}

@Composable
fun WasetCartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WasetHorizontalProductCard(
                product = item.product,
                onClick = {},
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = onRemove) {
                Icon(Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WasetQuantityStepper(
                quantity = item.quantity,
                onIncrease = onIncrease,
                onDecrease = onDecrease,
            )
            WasetPriceText((item.product.price.amount * item.quantity).asMoney().formatted)
        }
        item.warning?.let { WasetInfoWarningBar(message = it) }
    }
}

@Composable
fun WasetQuantityStepper(
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.heightIn(min = WasetDimensions.quantityStepperHeight),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = WasetSpacing.xs),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
        ) {
            IconButton(onClick = onDecrease, modifier = Modifier.size(WasetDimensions.compactButtonHeight)) {
                Icon(Icons.Default.Remove, contentDescription = null)
            }
            Text(
                text = quantity.toString(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            IconButton(onClick = onIncrease, modifier = Modifier.size(WasetDimensions.compactButtonHeight)) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    }
}

@Composable
fun WasetCouponField(
    value: String,
    onValueChange: (String) -> Unit,
    onApplyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WasetTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = stringResource(R.string.coupon_hint),
            modifier = Modifier.weight(1f),
        )
        WasetSecondaryButton(
            text = stringResource(R.string.apply),
            onClick = onApplyClick,
        )
    }
}

@Composable
fun WasetCartWarningCard(
    message: String,
    modifier: Modifier = Modifier,
) {
    WasetInfoWarningBar(message = message, modifier = modifier)
}

@Composable
fun WasetOrderSummaryCard(
    summary: CheckoutSummary,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(WasetSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
        ) {
            SummaryRow(stringResource(R.string.subtotal), summary.subtotal.formatted)
            SummaryRow(stringResource(R.string.delivery), summary.deliveryTotal.formatted)
            SummaryRow(stringResource(R.string.discounts), "-${summary.discounts.formatted}")
            WasetDivider()
            SummaryRow(
                label = stringResource(R.string.grand_total),
                value = summary.grandTotal.formatted,
                strong = true,
            )
        }
    }
}

@Composable
fun WasetCheckoutBottomBar(
    summary: CheckoutSummary,
    onCheckoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = WasetElevation.raised,
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.lg),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.grand_total),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                WasetPriceText(summary.grandTotal.formatted)
            }
            WasetPrimaryButton(
                text = stringResource(R.string.checkout),
                onClick = onCheckoutClick,
                enabled = summary.canCheckout,
                modifier = Modifier.weight(1.1f),
            )
        }
    }
}

@Composable
fun WasetCartBadge(
    count: Int,
    modifier: Modifier = Modifier,
) {
    if (count > 0) {
        WasetBadge(text = count.toString(), modifier = modifier)
    }
}

@Composable
fun WasetInfoWarningBar(
    message: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = WasetSemanticColors.warning.copy(alpha = 0.14f),
        contentColor = WasetSemanticColors.warning,
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.md),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Warning, contentDescription = null)
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: String,
    strong: Boolean = false,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = if (strong) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            color = if (strong) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = if (strong) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            fontWeight = if (strong) FontWeight.Bold else FontWeight.Normal,
        )
    }
}

private fun Double.asMoney(): Money = Money(this)

@WasetComponentPreview
@Composable
private fun WasetCartPreview() {
    WasetTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(WasetSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
        ) {
            WasetCartSellerGroupCard(
                group = WasetSampleData.cartGroups.first(),
                onIncrease = {},
                onDecrease = {},
                onRemove = {},
                onCouponChange = {},
                onApplyCoupon = {},
            )
            WasetOrderSummaryCard(summary = WasetSampleData.checkoutSummary)
        }
    }
}
