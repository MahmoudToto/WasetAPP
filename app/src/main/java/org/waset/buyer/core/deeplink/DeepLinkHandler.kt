package org.waset.buyer.core.deeplink

class DeepLinkHandler {
    fun routeToNavigationPath(route: DeepLinkRoute): String = when (route) {
        is DeepLinkRoute.OrderDetails -> "orders/${route.orderId}"
        is DeepLinkRoute.ProductDetails -> "product/${route.productId}"
        is DeepLinkRoute.SellerStore -> "seller/${route.sellerId}"
        DeepLinkRoute.Cart -> "cart"
        DeepLinkRoute.Notifications -> "notifications"
    }
}
