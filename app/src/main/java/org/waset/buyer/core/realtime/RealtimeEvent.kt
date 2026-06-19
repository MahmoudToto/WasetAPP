package org.waset.buyer.core.realtime

sealed interface RealtimeEvent {
    data class OrderStatusUpdated(val orderId: Long) : RealtimeEvent
    data object CartUpdated : RealtimeEvent
    data class ProductStockChanged(val productId: Long) : RealtimeEvent
    data class ProductPriceChanged(val productId: Long) : RealtimeEvent
    data class SellerClosed(val sellerId: Long) : RealtimeEvent
    data class NotificationCreated(val notificationId: Long) : RealtimeEvent
}
