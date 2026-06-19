package org.waset.buyer.core.navigation

object WasetRoutes {
    const val Splash = "splash"
    const val Home = "home"
    const val Categories = "categories"
    const val Cart = "cart"
    const val Orders = "orders"
    const val Profile = "profile"
    const val Checkout = "checkout"
    const val Notifications = "notifications"
    const val ProductDetailsPattern = "product/{productId}"

    fun productDetails(productId: Long): String = "product/$productId"
}
