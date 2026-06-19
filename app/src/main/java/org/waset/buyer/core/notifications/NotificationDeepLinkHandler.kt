package org.waset.buyer.core.notifications

import org.waset.buyer.core.deeplink.DeepLinkRoute

class NotificationDeepLinkHandler {
    fun resolve(payload: NotificationPayload): DeepLinkRoute = when (payload.type) {
        "order_status" -> DeepLinkRoute.OrderDetails(payload.targetId ?: 0)
        "seller_offer" -> DeepLinkRoute.SellerStore(payload.targetId ?: 0)
        "product_offer" -> DeepLinkRoute.ProductDetails(payload.targetId ?: 0)
        "cart_warning" -> DeepLinkRoute.Cart
        else -> DeepLinkRoute.Notifications
    }
}

data class NotificationPayload(
    val type: String,
    val targetType: String,
    val targetId: Long?,
    val title: String,
    val body: String,
)
