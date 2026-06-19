package org.waset.buyer.domain.repository

import kotlinx.coroutines.flow.Flow
import org.waset.buyer.core.result.AppResult
import org.waset.buyer.domain.model.Address
import org.waset.buyer.domain.model.AppConfig
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.CheckoutSummary
import org.waset.buyer.domain.model.DeliveryCheck
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.NotificationItem
import org.waset.buyer.domain.model.Order
import org.waset.buyer.domain.model.PaymentOption
import org.waset.buyer.domain.model.Product
import org.waset.buyer.domain.model.Seller
import org.waset.buyer.domain.model.UserProfile

interface AppConfigRepository {
    suspend fun getAppConfig(): AppResult<AppConfig>
}

interface HomeRepository {
    fun observeHomeSections(): Flow<List<HomeSection>>
    suspend fun getHomepage(): AppResult<List<HomeSection>> = AppResult.Error("Homepage API is not wired yet")
}

interface ProductRepository {
    fun observeProduct(productId: Long): Flow<Product?>
    suspend fun getProducts(filters: Map<String, String> = emptyMap()): AppResult<List<Product>> =
        AppResult.Error("Products API is not wired yet")

    suspend fun getProductDetails(productId: Long): AppResult<Product> =
        AppResult.Error("Product details API is not wired yet")

    suspend fun getRelatedProducts(productId: Long): AppResult<List<Product>> =
        AppResult.Error("Related products API is not wired yet")
}

interface SearchRepository {
    suspend fun search(query: String, filters: Map<String, String> = emptyMap()): AppResult<List<Product>>
    suspend fun suggestions(query: String): AppResult<List<String>>
    suspend fun popularSearches(): AppResult<List<String>>
}

interface AuthRepository {
    suspend fun changePassword(currentPassword: String, newPassword: String): AppResult<Unit>
}

interface ProfileRepository {
    suspend fun getProfile(): AppResult<UserProfile>
    suspend fun updateProfile(profile: UserProfile): AppResult<UserProfile>
}

interface GuestCartRepository {
    suspend fun addGuestItem(product: Product, quantity: Int, guestToken: String?): AppResult<String?>
    suspend fun getGuestCart(guestToken: String, regionId: Long?): AppResult<List<CartSellerGroup>>
    suspend fun previewGuestCart(guestToken: String, regionId: Long?): AppResult<CheckoutSummary>
}

interface GuestWishlistRepository {
    suspend fun getGuestWishlist(guestToken: String): AppResult<List<Product>>
    suspend fun toggleGuestWishlist(productId: Long, guestToken: String?): AppResult<String?>
}

interface CartRepository {
    fun observeCart(): Flow<List<CartSellerGroup>>
    suspend fun updateQuantity(itemId: Long, quantity: Int)
    suspend fun removeItem(itemId: Long)
    suspend fun getCart(): AppResult<List<CartSellerGroup>> = AppResult.Error("Cart API is not wired yet")
    suspend fun addItem(productId: Long, quantity: Int): AppResult<List<CartSellerGroup>> =
        AppResult.Error("Authenticated cart add API is not wired yet")

    suspend fun mergeGuestCart(guestToken: String): AppResult<List<CartSellerGroup>> =
        AppResult.Error("Guest cart merge API is not wired yet")
}

interface CheckoutRepository {
    fun observeCheckoutSummary(): Flow<CheckoutSummary>
    suspend fun getCheckoutSummary(addressId: Long? = null, buyerAddressId: Long? = null): AppResult<CheckoutSummary> =
        AppResult.Error("Checkout summary API is not wired yet")

    suspend fun placeOrder(
        buyerAddressId: Long,
        paymentMethod: String,
        notes: String?,
    ): AppResult<Order> = AppResult.Error("POST /api/v1/checkout is not wired yet")
}

interface DeliveryRepository {
    suspend fun checkDelivery(addressId: Long, partnerBranchId: Long?, subtotal: Double?): AppResult<DeliveryCheck>
    suspend fun checkBulkDelivery(addressId: Long, partnerBranchIds: List<Long>): AppResult<List<DeliveryCheck>>
}

interface AddressRepository {
    suspend fun getAddresses(): AppResult<List<Address>>
    suspend fun createAddress(address: Address): AppResult<Address>
    suspend fun updateAddress(address: Address): AppResult<Address>
    suspend fun confirmAddressLocation(addressId: Long, latitude: Double, longitude: Double): AppResult<Address>
    suspend fun setPrimaryAddress(addressId: Long): AppResult<Address>
    suspend fun deleteAddress(addressId: Long): AppResult<Unit>
}

interface OrderRepository {
    suspend fun getOrders(): AppResult<List<Order>>
    suspend fun getOrder(orderId: Long): AppResult<Order>
    suspend fun cancelOrder(orderId: Long): AppResult<Unit>
}

interface PaymentRepository {
    suspend fun getPaymentMethods(): AppResult<List<PaymentOption>>
}

interface WishlistRepository {
    suspend fun getWishlist(): AppResult<List<Product>>
    suspend fun addWishlistItem(productId: Long): AppResult<List<Product>>
    suspend fun deleteWishlistItem(productId: Long): AppResult<List<Product>>
}

interface NotificationsRepository {
    fun observeNotifications(): Flow<List<NotificationItem>>
    suspend fun markRead(id: Long)
    suspend fun markAllRead()
    suspend fun getNotifications(): AppResult<List<NotificationItem>> =
        AppResult.Error("Notification center API needs Swagger verification before wiring")
}

interface DeviceTokenRepository {
    suspend fun registerDeviceToken(token: String): AppResult<Unit>
    suspend fun deleteDeviceToken(token: String): AppResult<Unit>
}

interface SellerCompatibilityRepository {
    suspend fun getSellers(): AppResult<List<Seller>>
    suspend fun getSellerProducts(sellerId: Long): AppResult<List<Product>>
}
