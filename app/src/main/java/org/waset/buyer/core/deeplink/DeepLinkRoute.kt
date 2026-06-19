package org.waset.buyer.core.deeplink

sealed interface DeepLinkRoute {
    data class OrderDetails(val orderId: Long) : DeepLinkRoute
    data class SellerStore(val sellerId: Long) : DeepLinkRoute
    data class ProductDetails(val productId: Long) : DeepLinkRoute
    data object Cart : DeepLinkRoute
    data object Notifications : DeepLinkRoute
}
