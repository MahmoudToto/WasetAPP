package org.waset.buyer.data.remote

import org.waset.buyer.core.network.ApiConstants
import org.waset.buyer.core.network.ApiResponseDto
import org.waset.buyer.data.dto.AddCartItemRequestDto
import org.waset.buyer.data.dto.AppConfigDataDto
import org.waset.buyer.data.dto.AppConfigDto
import org.waset.buyer.data.dto.BannerDto
import org.waset.buyer.data.dto.BuyerAddressDto
import org.waset.buyer.data.dto.BuyerDto
import org.waset.buyer.data.dto.BuyerProfileDto
import org.waset.buyer.data.dto.CancelOrderResponseDto
import org.waset.buyer.data.dto.CartResponseDto
import org.waset.buyer.data.dto.ChangePasswordRequestDto
import org.waset.buyer.data.dto.CheckoutSummaryDto
import org.waset.buyer.data.dto.ConfirmAddressLocationRequestDto
import org.waset.buyer.data.dto.CouponRequestDto
import org.waset.buyer.data.dto.CreateAddressRequestDto
import org.waset.buyer.data.dto.DeliveryBulkCheckRequestDto
import org.waset.buyer.data.dto.DeliveryCheckRequestDto
import org.waset.buyer.data.dto.DeliveryCheckResponseDto
import org.waset.buyer.data.dto.GuestCartAddRequestDto
import org.waset.buyer.data.dto.GuestCartPreviewRequestDto
import org.waset.buyer.data.dto.GuestCartRemoveRequestDto
import org.waset.buyer.data.dto.GuestCartResponseDto
import org.waset.buyer.data.dto.GuestCartUpdateRequestDto
import org.waset.buyer.data.dto.GuestWishlistDto
import org.waset.buyer.data.dto.GuestWishlistToggleRequestDto
import org.waset.buyer.data.dto.HomeDataDto
import org.waset.buyer.data.dto.HomeResponseDto
import org.waset.buyer.data.dto.MergeGuestCartRequestDto
import org.waset.buyer.data.dto.NotificationDto
import org.waset.buyer.data.dto.OrderDetailsDto
import org.waset.buyer.data.dto.OrderDto
import org.waset.buyer.data.dto.PaymentMethodDto
import org.waset.buyer.data.dto.PlaceOrderRequestDto
import org.waset.buyer.data.dto.PopularSearchDto
import org.waset.buyer.data.dto.ProductCardDto
import org.waset.buyer.data.dto.ProductDetailsDto
import org.waset.buyer.data.dto.ProductFilterMetadataDto
import org.waset.buyer.data.dto.ProductListResponseDto
import org.waset.buyer.data.dto.ProductReviewDto
import org.waset.buyer.data.dto.RatingSummaryDto
import org.waset.buyer.data.dto.RegionDto
import org.waset.buyer.data.dto.RegisterDeviceTokenRequestDto
import org.waset.buyer.data.dto.RelatedProductDto
import org.waset.buyer.data.dto.SearchResponseDto
import org.waset.buyer.data.dto.SearchSuggestionDto
import org.waset.buyer.data.dto.SellerCompatibilityResponseDto
import org.waset.buyer.data.dto.UpdateAddressRequestDto
import org.waset.buyer.data.dto.UpdateBuyerProfileRequestDto
import org.waset.buyer.data.dto.UpdateCartItemRequestDto
import org.waset.buyer.data.dto.WishlistDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface AppConfigApiService {
    @GET(ApiConstants.APP_CONFIG)
    suspend fun getAppConfig(): ApiResponseDto<AppConfigDataDto>
}

interface HomeApiService {
    @GET(ApiConstants.HOMEPAGE)
    suspend fun getHomepage(): HomeResponseDto
}

interface BannerApiService {
    @GET(ApiConstants.BANNERS)
    suspend fun getBanners(): ApiResponseDto<List<BannerDto>>
}

interface RegionApiService {
    @GET(ApiConstants.REGIONS)
    suspend fun getRegions(): ApiResponseDto<List<RegionDto>>
}

interface ProductApiService {
    @GET(ApiConstants.PRODUCTS)
    suspend fun getProducts(@QueryMap filters: Map<String, String> = emptyMap()): ProductListResponseDto

    @GET(ApiConstants.PRODUCT_DETAILS)
    suspend fun getProduct(@Path("id") id: Long): ApiResponseDto<ProductDetailsDto>

    @GET(ApiConstants.PRODUCT_RELATED)
    suspend fun getRelatedProducts(@Path("id") id: Long): ApiResponseDto<List<RelatedProductDto>>

    @GET(ApiConstants.PRODUCT_REVIEWS)
    suspend fun getProductReviews(@Path("id") id: Long): ApiResponseDto<List<ProductReviewDto>>

    @GET(ApiConstants.PRODUCT_RATING_SUMMARY)
    suspend fun getRatingSummary(@Path("id") id: Long): ApiResponseDto<RatingSummaryDto>

    @GET(ApiConstants.PRODUCTS_FEATURED)
    suspend fun getFeaturedProducts(): ProductListResponseDto

    @GET(ApiConstants.PRODUCTS_TRENDING)
    suspend fun getTrendingProducts(): ProductListResponseDto

    @GET(ApiConstants.PRODUCTS_NEW_ARRIVALS)
    suspend fun getNewArrivals(): ProductListResponseDto

    @GET(ApiConstants.PRODUCTS_BEST_SELLERS)
    suspend fun getBestSellers(): ProductListResponseDto

    @GET(ApiConstants.PRODUCTS_FLASH_DEALS)
    suspend fun getFlashDeals(): ProductListResponseDto

    @GET(ApiConstants.PRODUCTS_HOT_DEALS)
    suspend fun getHotDeals(): ProductListResponseDto

    @GET(ApiConstants.PRODUCT_FILTERS)
    suspend fun getFilters(): ApiResponseDto<ProductFilterMetadataDto>
}

interface SearchApiService {
    @GET(ApiConstants.SEARCH)
    suspend fun search(@QueryMap query: Map<String, String>): SearchResponseDto

    @GET(ApiConstants.SEARCH_SUGGESTIONS)
    suspend fun getSuggestions(@Query("q") query: String): ApiResponseDto<List<SearchSuggestionDto>>

    @GET(ApiConstants.SEARCH_POPULAR)
    suspend fun getPopularSearches(): ApiResponseDto<List<PopularSearchDto>>
}

interface BuyerProfileApiService {
    @GET(ApiConstants.BUYER_PROFILE)
    suspend fun getProfile(): BuyerProfileDto

    @PUT(ApiConstants.BUYER_PROFILE)
    suspend fun updateProfile(@Body request: UpdateBuyerProfileRequestDto): ApiResponseDto<BuyerDto>

    @POST(ApiConstants.BUYER_CHANGE_PASSWORD)
    suspend fun changePassword(@Body request: ChangePasswordRequestDto): ApiResponseDto<Unit>
}

interface GuestCartApiService {
    @POST(ApiConstants.GUEST_CART_ADD)
    suspend fun addGuestCartItem(@Body request: GuestCartAddRequestDto): GuestCartResponseDto

    @GET(ApiConstants.GUEST_CART)
    suspend fun getGuestCart(
        @Query("guest_token") guestToken: String,
        @Query("region_id") regionId: Long? = null,
    ): GuestCartResponseDto

    @POST(ApiConstants.GUEST_CART_PREVIEW)
    suspend fun previewGuestCart(@Body request: GuestCartPreviewRequestDto): GuestCartResponseDto

    @PATCH(ApiConstants.GUEST_CART_ITEM)
    suspend fun updateGuestCartItem(
        @Path("id") id: Long,
        @Body request: GuestCartUpdateRequestDto,
    ): GuestCartResponseDto

    @DELETE(ApiConstants.GUEST_CART_ITEM)
    suspend fun deleteGuestCartItem(
        @Path("id") id: Long,
        @Body request: GuestCartRemoveRequestDto,
    ): GuestCartResponseDto
}

interface GuestWishlistApiService {
    @GET(ApiConstants.GUEST_WISHLIST)
    suspend fun getGuestWishlist(@Query("guest_token") guestToken: String): GuestWishlistDto

    @POST(ApiConstants.GUEST_WISHLIST)
    suspend fun toggleGuestWishlist(@Body request: GuestWishlistToggleRequestDto): GuestWishlistDto
}

interface CartApiService {
    @GET(ApiConstants.CART)
    suspend fun getCart(): CartResponseDto

    @DELETE(ApiConstants.CART)
    suspend fun clearCart(): ApiResponseDto<Unit>

    @POST(ApiConstants.CART_MERGE)
    suspend fun mergeGuestCart(@Body request: MergeGuestCartRequestDto): CartResponseDto

    @POST(ApiConstants.CART_ITEMS)
    suspend fun addCartItem(@Body request: AddCartItemRequestDto): CartResponseDto

    @PATCH(ApiConstants.CART_ITEM)
    suspend fun updateCartItem(
        @Path("id") id: Long,
        @Body request: UpdateCartItemRequestDto,
    ): CartResponseDto

    @DELETE(ApiConstants.CART_ITEM)
    suspend fun deleteCartItem(@Path("id") id: Long): CartResponseDto

    @POST(ApiConstants.APPLY_COUPON)
    suspend fun applyCoupon(@Body request: CouponRequestDto): CartResponseDto

    @DELETE(ApiConstants.REMOVE_COUPON)
    suspend fun removeCoupon(@Body request: CouponRequestDto): CartResponseDto

    @POST(ApiConstants.VALIDATE_CART)
    suspend fun validateCart(): CartResponseDto
}

interface CheckoutApiService {
    @GET(ApiConstants.CHECKOUT_SUMMARY)
    suspend fun getCheckoutSummary(
        @Query("address_id") addressId: Long? = null,
        @Query("buyer_address_id") buyerAddressId: Long? = null,
    ): CheckoutSummaryDto

    @POST(ApiConstants.CHECKOUT)
    suspend fun placeOrder(@Body request: PlaceOrderRequestDto): ApiResponseDto<OrderDto>
}

interface DeliveryApiService {
    @POST(ApiConstants.DELIVERY_CHECK)
    suspend fun checkDelivery(@Body request: DeliveryCheckRequestDto): ApiResponseDto<DeliveryCheckResponseDto>

    @POST(ApiConstants.DELIVERY_CHECK_BULK)
    suspend fun checkDeliveryBulk(@Body request: DeliveryBulkCheckRequestDto): ApiResponseDto<List<DeliveryCheckResponseDto>>

    @GET(ApiConstants.SELLER_DELIVERY_CHECK)
    suspend fun checkSellerDelivery(
        @Path("seller") sellerId: Long,
        @Query("address_id") addressId: Long,
        @Query("subtotal") subtotal: Double,
    ): ApiResponseDto<DeliveryCheckResponseDto>
}

interface AddressApiService {
    @GET(ApiConstants.ADDRESSES)
    suspend fun getAddresses(): ApiResponseDto<List<BuyerAddressDto>>

    @POST(ApiConstants.ADDRESSES)
    suspend fun createAddress(@Body request: CreateAddressRequestDto): ApiResponseDto<BuyerAddressDto>

    @PUT(ApiConstants.ADDRESS)
    suspend fun updateAddress(
        @Path("id") id: Long,
        @Body request: UpdateAddressRequestDto,
    ): ApiResponseDto<BuyerAddressDto>

    @PATCH(ApiConstants.ADDRESS)
    suspend fun confirmAddressLocation(
        @Path("id") id: Long,
        @Body request: ConfirmAddressLocationRequestDto,
    ): ApiResponseDto<BuyerAddressDto>

    @DELETE(ApiConstants.ADDRESS)
    suspend fun deleteAddress(@Path("id") id: Long): ApiResponseDto<Unit>

    @PATCH(ApiConstants.ADDRESS_SET_PRIMARY)
    suspend fun setPrimaryAddress(@Path("id") id: Long): ApiResponseDto<BuyerAddressDto>
}

interface OrderApiService {
    @GET(ApiConstants.ORDERS)
    suspend fun getOrders(): ApiResponseDto<List<OrderDto>>

    @GET(ApiConstants.ORDER_DETAILS)
    suspend fun getOrder(@Path("id") id: Long): ApiResponseDto<OrderDetailsDto>

    @POST(ApiConstants.ORDER_CANCEL)
    suspend fun cancelOrder(@Path("id") id: Long): CancelOrderResponseDto
}

interface PaymentApiService {
    @GET(ApiConstants.PAYMENT_METHODS)
    suspend fun getPaymentMethods(): ApiResponseDto<List<PaymentMethodDto>>
}

interface WishlistApiService {
    @GET(ApiConstants.BUYER_WISHLIST)
    suspend fun getWishlist(): WishlistDto

    @POST(ApiConstants.BUYER_WISHLIST_PRODUCT)
    suspend fun addWishlistItem(@Path("product") productId: Long): WishlistDto

    @DELETE(ApiConstants.BUYER_WISHLIST_PRODUCT)
    suspend fun deleteWishlistItem(@Path("product") productId: Long): WishlistDto
}

interface NotificationApiService {
    @GET(ApiConstants.NOTIFICATIONS)
    suspend fun getNotifications(): ApiResponseDto<List<NotificationDto>>

    @PATCH(ApiConstants.NOTIFICATION_READ)
    suspend fun markNotificationRead(@Path("id") id: Long): ApiResponseDto<Unit>

    @PATCH(ApiConstants.NOTIFICATIONS_READ_ALL)
    suspend fun markAllNotificationsRead(): ApiResponseDto<Unit>
}

interface DeviceTokenApiService {
    @POST(ApiConstants.DEVICE_TOKENS)
    suspend fun registerDeviceToken(@Body request: RegisterDeviceTokenRequestDto): ApiResponseDto<Unit>

    @DELETE(ApiConstants.DEVICE_TOKEN)
    suspend fun deleteDeviceToken(@Path("token") token: String): ApiResponseDto<Unit>
}

interface SellerApiService {
    @GET(ApiConstants.SELLERS)
    suspend fun getSellers(): SellerCompatibilityResponseDto

    @GET(ApiConstants.SELLER_DETAILS)
    suspend fun getSeller(@Path("id") id: Long): SellerCompatibilityResponseDto

    @GET(ApiConstants.SELLER_PRODUCTS)
    suspend fun getSellerProducts(@Path("id") id: Long): SellerCompatibilityResponseDto

    @GET(ApiConstants.SELLERS_FEATURED)
    suspend fun getFeaturedSellers(): SellerCompatibilityResponseDto

    @GET(ApiConstants.SELLERS_NEARBY)
    suspend fun getNearbySellers(): SellerCompatibilityResponseDto

    @GET(ApiConstants.SELLER_CATEGORIES)
    suspend fun getSellerCategories(@Path("id") id: Long): SellerCompatibilityResponseDto

    @GET(ApiConstants.SELLER_STORE)
    suspend fun getSellerStore(@Path("id") id: Long): SellerCompatibilityResponseDto
}

typealias AppConfigRepositoryContractDto = AppConfigDto
typealias HomepageRepositoryContractDto = HomeDataDto
