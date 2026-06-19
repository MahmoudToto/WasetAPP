package org.waset.buyer.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import org.waset.buyer.core.designsystem.theme.WasetComponentPreview
import org.waset.buyer.core.designsystem.theme.WasetDimensions
import org.waset.buyer.core.designsystem.theme.WasetElevation
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.core.designsystem.theme.WasetTheme
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.NotificationItem
import org.waset.buyer.domain.model.NotificationType

@Composable
fun WasetNotificationBadge(
    count: Int,
    modifier: Modifier = Modifier,
) {
    WasetCartBadge(count = count, modifier = modifier)
}

@Composable
fun WasetNotificationCard(
    notification: NotificationItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = WasetElevation.card),
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.lg),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.Top,
        ) {
            WasetNotificationIcon(type = notification.type)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.xs),
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = notification.title,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (notification.isUnread) FontWeight.Bold else FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (notification.isUnread) WasetUnreadDot()
                }
                Text(
                    text = notification.body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = notification.createdAt,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
fun WasetUnreadDot(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(WasetSpacing.sm)
            .background(MaterialTheme.colorScheme.primary, CircleShape),
    )
}

@Composable
fun WasetNotificationIcon(
    type: NotificationType,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.size(WasetDimensions.sellerLogoSize),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.primary,
    ) {
        Icon(
            imageVector = type.icon(),
            contentDescription = null,
            modifier = Modifier.padding(WasetSpacing.md),
        )
    }
}

@Composable
fun WasetNotificationPermissionSheet(
    title: String,
    message: String,
    onAllowClick: () -> Unit,
    onLaterClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(WasetSpacing.lg),
        verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        WasetPrimaryButton(text = title, onClick = onAllowClick)
        WasetOutlinedButton(text = message, onClick = onLaterClick)
    }
}

private fun NotificationType.icon(): ImageVector = when (this) {
    NotificationType.OrderStatus -> Icons.AutoMirrored.Filled.ReceiptLong
    NotificationType.SellerOffer -> Icons.Default.LocalOffer
    NotificationType.ProductOffer -> Icons.Default.LocalOffer
    NotificationType.CartWarning -> Icons.Default.ShoppingCart
    NotificationType.General -> Icons.Default.Notifications
}

@WasetComponentPreview
@Composable
private fun WasetNotificationPreview() {
    WasetTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(WasetSpacing.lg),
        ) {
            WasetNotificationCard(notification = WasetSampleData.notifications.first(), onClick = {})
        }
    }
}
