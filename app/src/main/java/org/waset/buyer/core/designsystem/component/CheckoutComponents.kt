package org.waset.buyer.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.theme.WasetComponentPreview
import org.waset.buyer.core.designsystem.theme.WasetElevation
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.core.designsystem.theme.WasetTheme
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.Address
import org.waset.buyer.domain.model.CartItem
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.Money
import org.waset.buyer.domain.model.PaymentMethod

@Composable
fun WasetAddressCard(
    address: Address,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = WasetElevation.card),
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.lg),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Home, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Column(modifier = Modifier.weight(1f)) {
                Text(text = address.label, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = address.line,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
fun WasetAddressSelector(
    address: Address,
    onAddressClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WasetAddressCard(address = address, modifier = modifier, onClick = onAddressClick)
}

@Composable
fun WasetPaymentMethodCard(
    method: PaymentMethod,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = WasetElevation.card,
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.lg),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = if (method == PaymentMethod.Cash) Icons.Default.Payments else Icons.Default.CreditCard,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = stringResource(method.labelRes()),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
            )
            RadioButton(selected = selected, onClick = onClick)
        }
    }
}

@Composable
fun WasetCheckoutSellerGroup(
    group: CartSellerGroup,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(WasetSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
        ) {
            WasetSellerHeaderCard(group.seller)
            group.items.forEach { WasetCheckoutItemRow(item = it) }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(stringResource(R.string.delivery_fee), color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(group.seller.deliveryFee.formatted)
            }
        }
    }
}

@Composable
fun WasetCheckoutItemRow(
    item: CartItem,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(item.product.name, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = "${stringResource(R.string.quantity)}: ${item.quantity}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        WasetPriceText((item.product.price.amount * item.quantity).asMoney().formatted)
    }
}

@Composable
fun WasetConfirmOrderButton(
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WasetPrimaryButton(
        text = stringResource(R.string.confirm_order),
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
    )
}

private fun Double.asMoney(): Money = Money(this)

@WasetComponentPreview
@Composable
private fun WasetCheckoutPreview() {
    WasetTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(WasetSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
        ) {
            WasetAddressCard(WasetSampleData.address)
            WasetPaymentMethodCard(PaymentMethod.Cash, selected = true, onClick = {})
            WasetCheckoutSellerGroup(WasetSampleData.cartGroups.first())
        }
    }
}

private fun PaymentMethod.labelRes(): Int = when (this) {
    PaymentMethod.Cash -> R.string.cash_on_delivery
    PaymentMethod.InstaPay -> R.string.instapay
    PaymentMethod.BankTransfer -> R.string.bank_transfer
}
