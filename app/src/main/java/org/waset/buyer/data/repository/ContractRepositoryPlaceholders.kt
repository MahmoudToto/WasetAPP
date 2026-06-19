package org.waset.buyer.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.network.ApiErrorHandler
import org.waset.buyer.core.result.AppResult
import org.waset.buyer.core.storage.GuestTokenManager
import org.waset.buyer.data.dto.GuestCartAddRequestDto
import org.waset.buyer.data.dto.GuestCartPreviewRequestDto
import org.waset.buyer.data.mapper.toDomain
import org.waset.buyer.data.mapper.toDomainGroups
import org.waset.buyer.data.mapper.toDomainSections
import org.waset.buyer.data.remote.AddressApiService
import org.waset.buyer.data.remote.AppConfigApiService
import org.waset.buyer.data.remote.CartApiService
import org.waset.buyer.data.remote.CheckoutApiService
import org.waset.buyer.data.remote.DeliveryApiService
import org.waset.buyer.data.remote.DeviceTokenApiService
import org.waset.buyer.data.remote.GuestCartApiService
import org.waset.buyer.data.remote.GuestWishlistApiService
import org.waset.buyer.data.remote.HomeApiService
import org.waset.buyer.data.remote.NotificationApiService
import org.waset.buyer.data.remote.OrderApiService
import org.waset.buyer.data.remote.PaymentApiService
import org.waset.buyer.data.remote.ProductApiService
import org.waset.buyer.data.remote.SearchApiService
import org.waset.buyer.data.remote.WishlistApiService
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
import org.waset.buyer.domain.repository.AddressRepository
import org.waset.buyer.domain.repository.AppConfigRepository
import org.waset.buyer.domain.repository.DeliveryRepository
import org.waset.buyer.domain.repository.DeviceTokenRepository
import org.waset.buyer.domain.repository.GuestCartRepository
import org.waset.buyer.domain.repository.GuestWishlistRepository
import org.waset.buyer.domain.repository.HomeRepository
import org.waset.buyer.domain.repository.OrderRepository
import org.waset.buyer.domain.repository.PaymentRepository
import org.waset.buyer.domain.repository.SearchRepository
import org.waset.buyer.domain.repository.WishlistRepository

private const val NOT_WIRED = "Prepared for Sprint 2; live API call is not wired yet"

class AppConfigRepositoryImpl(
    private val api: AppConfigApiService,
    private val errorHandler: ApiErrorHandler = ApiErrorHandler(),
) : AppConfigRepository {
    override suspend fun getAppConfig(): AppResult<AppConfig> = runCatching {
        val response = api.getAppConfig()
        val data = response.data ?: return AppResult.Error(response.message ?: "App configuration is unavailable")
        AppResult.Success(data.toDomain())
    }.getOrElse { throwable ->
        AppResult.Error(errorHandler.readableMessage(throwable), throwable)
    }
}

class HomepageContractRepository(
    @Suppress("UNUSED_PARAMETER") private val api: HomeApiService,
) {
    suspend fun getHomepage(): AppResult<List<HomeSection>> = AppResult.Error(NOT_WIRED)
}

class HomeRepositoryImpl(
    private val api: HomeApiService,
    private val errorHandler: ApiErrorHandler = ApiErrorHandler(),
) : HomeRepository {
    private val homeSections = MutableStateFlow<List<HomeSection>>(emptyList())

    override fun observeHomeSections() = homeSections.asStateFlow()

    override suspend fun getHomepage(): AppResult<List<HomeSection>> = runCatching {
        val response = api.getHomepage()
        val sections = response.toDomainSections()
        homeSections.value = sections
        if (sections.isEmpty()) {
            AppResult.Empty
        } else {
            AppResult.Success(sections)
        }
    }.getOrElse { throwable ->
        AppResult.Error(errorHandler.readableMessage(throwable), throwable)
    }
}

class ProductContractRepository(
    @Suppress("UNUSED_PARAMETER") private val api: ProductApiService,
) {
    suspend fun getProducts(filters: Map<String, String> = emptyMap()): AppResult<List<Product>> {
        check(filters.keys.none { it == "seller_id" }) {
            "seller_id is deprecated for new filtering; use partner_id or partner_branch_id"
        }
        return AppResult.Error(NOT_WIRED)
    }
}

class SearchRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: SearchApiService,
) : SearchRepository {
    override suspend fun search(query: String, filters: Map<String, String>): AppResult<List<Product>> {
        check(filters.keys.none { it == "seller_id" }) {
            "seller_id is deprecated for new filtering; use partner_id or partner_branch_id"
        }
        return AppResult.Error(NOT_WIRED)
    }

    override suspend fun suggestions(query: String): AppResult<List<String>> = AppResult.Error(NOT_WIRED)

    override suspend fun popularSearches(): AppResult<List<String>> = AppResult.Error(NOT_WIRED)
}

class GuestCartRepositoryImpl(
    private val api: GuestCartApiService,
    private val guestTokenManager: GuestTokenManager,
    private val errorHandler: ApiErrorHandler = ApiErrorHandler(),
) : GuestCartRepository {
    override suspend fun addGuestItem(
        product: Product,
        quantity: Int,
        guestToken: String?,
    ): AppResult<String?> = runCatching {
        val response = api.addGuestCartItem(
            GuestCartAddRequestDto(
                guestToken = guestToken,
                productId = product.productId ?: product.id,
                partnerBranchProductId = product.partnerBranchProductId,
                offerId = product.offerId,
                quantity = quantity,
            ),
        )
        guestTokenManager.saveFromGuestCart(response)
        AppResult.Success(response.guestToken ?: response.data?.guestToken ?: guestToken)
    }.getOrElse { throwable ->
        AppResult.Error(errorHandler.readableMessage(throwable), throwable)
    }

    override suspend fun getGuestCart(
        guestToken: String,
        regionId: Long?,
    ): AppResult<List<CartSellerGroup>> = runCatching {
        val response = api.getGuestCart(guestToken = guestToken, regionId = regionId)
        guestTokenManager.saveFromGuestCart(response)
        val groups = response.data?.toDomainGroups() ?: response.cart?.toDomainGroups().orEmpty()
        if (groups.isEmpty()) {
            AppResult.Empty
        } else {
            AppResult.Success(groups)
        }
    }.getOrElse { throwable ->
        AppResult.Error(errorHandler.readableMessage(throwable), throwable)
    }

    override suspend fun previewGuestCart(
        guestToken: String,
        regionId: Long?,
    ): AppResult<CheckoutSummary> = runCatching {
        val response = api.previewGuestCart(GuestCartPreviewRequestDto(guestToken = guestToken, regionId = regionId))
        guestTokenManager.saveFromGuestCart(response)
        val summary = response.data?.summary ?: response.cart?.summary
        val checkoutSummary = summary?.toDomain() ?: return AppResult.Error(response.message ?: "Guest cart preview is unavailable")
        AppResult.Success(checkoutSummary)
    }.getOrElse { throwable ->
        AppResult.Error(errorHandler.readableMessage(throwable), throwable)
    }
}

class GuestWishlistRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: GuestWishlistApiService,
) : GuestWishlistRepository {
    override suspend fun getGuestWishlist(guestToken: String): AppResult<List<Product>> = AppResult.Error(NOT_WIRED)

    override suspend fun toggleGuestWishlist(productId: Long, guestToken: String?): AppResult<String?> =
        AppResult.Error(NOT_WIRED)
}

class CartContractRepository(
    @Suppress("UNUSED_PARAMETER") private val api: CartApiService,
) {
    suspend fun getCart(): AppResult<List<CartSellerGroup>> = AppResult.Error(NOT_WIRED)
}

class CheckoutContractRepository(
    @Suppress("UNUSED_PARAMETER") private val api: CheckoutApiService,
) {
    suspend fun placeOrder(
        buyerAddressId: Long,
        paymentMethod: String,
        notes: String?,
    ): AppResult<Order> {
        check(buyerAddressId > 0)
        check(paymentMethod in setOf("cash", "instapay", "bank_transfer"))
        check(notes == null || notes.length <= 1_000)
        return AppResult.Error(NOT_WIRED)
    }
}

class DeliveryRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: DeliveryApiService,
) : DeliveryRepository {
    override suspend fun checkDelivery(
        addressId: Long,
        partnerBranchId: Long?,
        subtotal: Double?,
    ): AppResult<DeliveryCheck> = AppResult.Error(NOT_WIRED)

    override suspend fun checkBulkDelivery(addressId: Long, partnerBranchIds: List<Long>): AppResult<List<DeliveryCheck>> =
        AppResult.Error(NOT_WIRED)
}

class AddressRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: AddressApiService,
) : AddressRepository {
    override suspend fun getAddresses(): AppResult<List<Address>> = AppResult.Error(NOT_WIRED)
    override suspend fun createAddress(address: Address): AppResult<Address> = AppResult.Error(NOT_WIRED)
    override suspend fun updateAddress(address: Address): AppResult<Address> = AppResult.Error(NOT_WIRED)
    override suspend fun confirmAddressLocation(addressId: Long, latitude: Double, longitude: Double): AppResult<Address> =
        AppResult.Error(NOT_WIRED)

    override suspend fun setPrimaryAddress(addressId: Long): AppResult<Address> = AppResult.Error(NOT_WIRED)
    override suspend fun deleteAddress(addressId: Long): AppResult<Unit> = AppResult.Error(NOT_WIRED)
}

class OrderRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: OrderApiService,
) : OrderRepository {
    override suspend fun getOrders(): AppResult<List<Order>> = AppResult.Error(NOT_WIRED)
    override suspend fun getOrder(orderId: Long): AppResult<Order> = AppResult.Error(NOT_WIRED)
    override suspend fun cancelOrder(orderId: Long): AppResult<Unit> = AppResult.Error(NOT_WIRED)
}

class PaymentRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: PaymentApiService,
) : PaymentRepository {
    override suspend fun getPaymentMethods(): AppResult<List<PaymentOption>> = AppResult.Error(NOT_WIRED)
}

class WishlistRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: WishlistApiService,
) : WishlistRepository {
    override suspend fun getWishlist(): AppResult<List<Product>> = AppResult.Error("Buyer wishlist endpoints need Swagger verification")
    override suspend fun addWishlistItem(productId: Long): AppResult<List<Product>> =
        AppResult.Error("Buyer wishlist endpoints need Swagger verification")

    override suspend fun deleteWishlistItem(productId: Long): AppResult<List<Product>> =
        AppResult.Error("Buyer wishlist endpoints need Swagger verification")
}

class NotificationRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: NotificationApiService,
) {
    suspend fun getNotifications(): AppResult<List<NotificationItem>> =
        AppResult.Error("Notification center endpoints need Swagger verification")
}

class DeviceTokenRepositoryImpl(
    @Suppress("UNUSED_PARAMETER") private val api: DeviceTokenApiService,
) : DeviceTokenRepository {
    override suspend fun registerDeviceToken(token: String): AppResult<Unit> = AppResult.Error(NOT_WIRED)
    override suspend fun deleteDeviceToken(token: String): AppResult<Unit> = AppResult.Error(NOT_WIRED)
}
