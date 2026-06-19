package org.waset.buyer.data.dto

import com.google.gson.annotations.SerializedName

data class AppConfigDto(
    val success: Boolean? = null,
    val message: String? = null,
    val data: AppConfigDataDto? = null,
)

data class AppConfigDataDto(
    @SerializedName("maintenance_mode") val maintenanceMode: Boolean? = null,
    @SerializedName("force_update") val forceUpdate: Boolean? = null,
    @SerializedName("minimum_supported_version") val minimumSupportedVersion: String? = null,
    @SerializedName("latest_version") val latestVersion: String? = null,
    @SerializedName("support_phone") val supportPhone: String? = null,
    @SerializedName("support_email") val supportEmail: String? = null,
    val features: AppFeaturesDto? = null,
    @SerializedName("remote_theme") val remoteTheme: RemoteThemeDto? = null,
)

data class AppFeaturesDto(
    @SerializedName("guest_cart") val guestCart: Boolean? = null,
    @SerializedName("guest_wishlist") val guestWishlist: Boolean? = null,
    @SerializedName("instapay") val instapay: Boolean? = null,
    @SerializedName("bank_transfer") val bankTransfer: Boolean? = null,
    @SerializedName("notifications") val notifications: Boolean? = null,
)

data class RemoteThemeDto(
    val colors: RemoteThemeColorsDto? = null,
    val typography: RemoteTypographyDto? = null,
    val shapes: RemoteShapesDto? = null,
)

data class RemoteThemeColorsDto(
    val primary: String? = null,
    val secondary: String? = null,
    val background: String? = null,
    val surface: String? = null,
    val error: String? = null,
)

data class RemoteTypographyDto(
    @SerializedName("font_family") val fontFamily: String? = null,
    @SerializedName("scale_factor") val scaleFactor: Double? = null,
)

data class RemoteShapesDto(
    @SerializedName("corner_radius") val cornerRadius: Int? = null,
    @SerializedName("card_radius") val cardRadius: Int? = null,
)

data class HomeResponseDto(
    val success: Boolean? = null,
    val message: String? = null,
    val data: HomeDataDto? = null,
    val sections: List<HomeSectionDto> = emptyList(),
    val banners: List<BannerDto> = emptyList(),
    val categories: List<CategoryDto> = emptyList(),
)

data class HomeDataDto(
    val banners: List<BannerDto> = emptyList(),
    val categories: List<CategoryDto> = emptyList(),
    val sections: List<HomeSectionDto> = emptyList(),
    @SerializedName("home_sections") val homeSections: List<HomeSectionDto> = emptyList(),
    val metadata: Map<String, Any?>? = null,
)

data class HomeSectionDto(
    val id: String? = null,
    val type: String? = null,
    @SerializedName("mobile_type") val mobileType: String? = null,
    @SerializedName("display_style") val displayStyle: String? = null,
    @SerializedName("sort_order") val sortOrder: Int? = null,
    @SerializedName("is_active") val isActive: Boolean? = null,
    val title: String? = null,
    @SerializedName("title_ar") val titleAr: String? = null,
    @SerializedName("title_en") val titleEn: String? = null,
    val items: List<HomeSectionItemDto> = emptyList(),
    val products: List<ProductCardDto> = emptyList(),
    val sellers: List<SellerCardDto> = emptyList(),
    val banners: List<BannerDto> = emptyList(),
    val metadata: Map<String, Any?>? = null,
)

data class HomeSectionItemDto(
    val id: String? = null,
    val type: String? = null,
    val product: ProductCardDto? = null,
    val seller: SellerCardDto? = null,
    val banner: BannerDto? = null,
    val category: CategoryDto? = null,
    val metadata: Map<String, Any?>? = null,
)

data class ProductCardDto(
    val id: Long? = null,
    @SerializedName("product_id") val productId: Long? = null,
    @SerializedName("partner_branch_product_id") val partnerBranchProductId: Long? = null,
    @SerializedName("offer_id") val offerId: Long? = null,
    @SerializedName("seller_id") val sellerId: Long? = null,
    @SerializedName("partner_id") val partnerId: Long? = null,
    @SerializedName("partner_branch_id") val partnerBranchId: Long? = null,
    val name: String? = null,
    @SerializedName("name_ar") val nameAr: String? = null,
    @SerializedName("name_en") val nameEn: String? = null,
    @SerializedName("seller_name") val sellerName: String? = null,
    @SerializedName("partner_name") val partnerName: String? = null,
    @SerializedName("branch_name") val branchName: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("main_image") val mainImageUrl: String? = null,
    @SerializedName("thumbnail_url") val thumbnailUrl: String? = null,
    val images: List<String> = emptyList(),
    @SerializedName("final_price") val finalPrice: Double? = null,
    val price: Double? = null,
    @SerializedName("old_price") val oldPrice: Double? = null,
    @SerializedName("discount_percentage") val discountPercentage: Int? = null,
    @SerializedName("discount_percent") val discountPercent: Int? = null,
    @SerializedName("stock_status") val stockStatus: String? = null,
    val unit: String? = null,
    val description: String? = null,
    @SerializedName("is_in_wishlist") val isInWishlist: Boolean? = null,
    @SerializedName("is_in_stock") val isInStock: Boolean? = null,
)

data class ProductDetailsDto(
    val product: ProductCardDto? = null,
    val details: Map<String, Any?>? = null,
)

data class RelatedProductDto(
    val product: ProductCardDto? = null,
)

data class ProductReviewDto(
    val id: Long? = null,
    val rating: Double? = null,
    val comment: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
)

data class RatingSummaryDto(
    val average: Double? = null,
    val total: Int? = null,
    val breakdown: Map<String, Int>? = null,
)

data class ProductFilterMetadataDto(
    val categories: List<CategoryDto> = emptyList(),
    val brands: List<String> = emptyList(),
    @SerializedName("price_min") val priceMin: Double? = null,
    @SerializedName("price_max") val priceMax: Double? = null,
    val metadata: Map<String, Any?>? = null,
)

data class ProductListResponseDto(
    val success: Boolean? = null,
    val message: String? = null,
    val data: List<ProductCardDto> = emptyList(),
    val meta: Map<String, Any?>? = null,
)

data class SellerCardDto(
    val id: Long? = null,
    @SerializedName("seller_id") val sellerId: Long? = null,
    @SerializedName("partner_id") val partnerId: Long? = null,
    @SerializedName("partner_branch_id") val partnerBranchId: Long? = null,
    val name: String? = null,
    @SerializedName("name_ar") val nameAr: String? = null,
    @SerializedName("name_en") val nameEn: String? = null,
    @SerializedName("seller_name") val sellerName: String? = null,
    @SerializedName("partner_name") val partnerName: String? = null,
    @SerializedName("branch_name") val branchName: String? = null,
    @SerializedName("logo_url") val logoUrl: String? = null,
    val rating: Double? = null,
    @SerializedName("delivery_time") val deliveryTime: String? = null,
    @SerializedName("delivery_fee") val deliveryFee: Double? = null,
    @SerializedName("is_open") val isOpen: Boolean? = null,
    @SerializedName("minimum_order") val minimumOrder: Double? = null,
)

data class BannerDto(
    val id: Long? = null,
    val title: String? = null,
    @SerializedName("title_ar") val titleAr: String? = null,
    @SerializedName("title_en") val titleEn: String? = null,
    val subtitle: String? = null,
    @SerializedName("subtitle_ar") val subtitleAr: String? = null,
    @SerializedName("subtitle_en") val subtitleEn: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("target_type") val targetType: String? = null,
    @SerializedName("target_id") val targetId: Long? = null,
    @SerializedName("sort_order") val sortOrder: Int? = null,
    @SerializedName("is_active") val isActive: Boolean? = null,
)

data class CategoryDto(
    val id: Long? = null,
    val name: String? = null,
    @SerializedName("name_ar") val nameAr: String? = null,
    @SerializedName("name_en") val nameEn: String? = null,
    val slug: String? = null,
    @SerializedName("icon_url") val iconUrl: String? = null,
    @SerializedName("icon_key") val iconKey: String? = null,
)

data class RegionDto(
    val id: Long? = null,
    val name: String? = null,
    @SerializedName("is_active") val isActive: Boolean? = null,
)

data class SearchResponseDto(
    val success: Boolean? = null,
    val message: String? = null,
    val data: List<ProductCardDto> = emptyList(),
    val sellers: List<SellerCardDto> = emptyList(),
    val metadata: Map<String, Any?>? = null,
)

data class SearchSuggestionDto(
    val text: String? = null,
    val type: String? = null,
)

data class PopularSearchDto(
    val text: String? = null,
    val count: Int? = null,
)

data class BuyerProfileDto(
    val message: String? = null,
    val buyer: BuyerDto? = null,
    val data: BuyerDto? = null,
)

data class BuyerDto(
    val id: Long? = null,
    val name: String? = null,
    val phone: String? = null,
    val email: String? = null,
    @SerializedName("avatar_url") val avatarUrl: String? = null,
)

data class UpdateBuyerProfileRequestDto(
    val name: String? = null,
    val phone: String? = null,
    val email: String? = null,
)

data class ChangePasswordRequestDto(
    @SerializedName("current_password") val currentPassword: String,
    @SerializedName("new_password") val newPassword: String,
)

data class GuestCartAddRequestDto(
    @SerializedName("guest_token") val guestToken: String? = null,
    @SerializedName("product_id") val productId: Long? = null,
    @SerializedName("partner_branch_product_id") val partnerBranchProductId: Long? = null,
    @SerializedName("offer_id") val offerId: Long? = null,
    val quantity: Int,
    @SerializedName("region_id") val regionId: Long? = null,
    @SerializedName("modifier_option_ids") val modifierOptionIds: List<Long> = emptyList(),
    @SerializedName("item_note") val itemNote: String? = null,
)

data class GuestCartResponseDto(
    @SerializedName("guest_token") val guestToken: String? = null,
    val cart: CartResponseDto? = null,
    val data: GuestCartDataDto? = null,
    val message: String? = null,
)

data class GuestCartDataDto(
    @SerializedName("guest_token") val guestToken: String? = null,
    val cart: CartResponseDto? = null,
    val groups: List<CartSellerGroupDto> = emptyList(),
    @SerializedName("seller_groups") val sellerGroups: List<CartSellerGroupDto> = emptyList(),
    val items: List<CartItemDto> = emptyList(),
    val summary: CartSummaryDto? = null,
    val message: String? = null,
)

data class GuestCartPreviewRequestDto(
    @SerializedName("guest_token") val guestToken: String,
    @SerializedName("region_id") val regionId: Long? = null,
    @SerializedName("buyer_address_id") val buyerAddressId: Long? = null,
)

data class GuestCartUpdateRequestDto(
    val quantity: Int,
    @SerializedName("guest_token") val guestToken: String? = null,
)

data class GuestCartRemoveRequestDto(
    @SerializedName("guest_token") val guestToken: String? = null,
)

data class GuestWishlistDto(
    @SerializedName("guest_token") val guestToken: String? = null,
    val products: List<ProductCardDto> = emptyList(),
)

data class GuestWishlistToggleRequestDto(
    @SerializedName("guest_token") val guestToken: String? = null,
    @SerializedName("product_id") val productId: Long? = null,
    @SerializedName("partner_branch_product_id") val partnerBranchProductId: Long? = null,
)

data class CartResponseDto(
    val success: Boolean? = null,
    val message: String? = null,
    val data: CartResponseDto? = null,
    val groups: List<CartSellerGroupDto> = emptyList(),
    @SerializedName("seller_groups") val sellerGroups: List<CartSellerGroupDto> = emptyList(),
    val items: List<CartItemDto> = emptyList(),
    val summary: CartSummaryDto? = null,
    val errors: List<String> = emptyList(),
)

data class CartSellerGroupDto(
    val seller: SellerCardDto? = null,
    val partner: SellerCardDto? = null,
    @SerializedName("partner_branch") val partnerBranch: SellerCardDto? = null,
    val items: List<CartItemDto> = emptyList(),
    val subtotal: Double? = null,
    @SerializedName("delivery_fee") val deliveryFee: Double? = null,
    val discount: Double? = null,
    val coupon: String? = null,
    val total: Double? = null,
    val warnings: List<CartWarningDto> = emptyList(),
    @SerializedName("can_checkout") val canCheckout: Boolean? = null,
)

data class CartItemDto(
    val id: Long? = null,
    val product: ProductCardDto? = null,
    val quantity: Int? = null,
    @SerializedName("unit_price") val unitPrice: Double? = null,
    val subtotal: Double? = null,
    val warnings: List<CartWarningDto> = emptyList(),
    val warning: String? = null,
)

data class CartSummaryDto(
    val subtotal: Double? = null,
    @SerializedName("delivery_fee") val deliveryFee: Double? = null,
    @SerializedName("delivery_total") val deliveryTotal: Double? = null,
    val discount: Double? = null,
    val discounts: Double? = null,
    val total: Double? = null,
    @SerializedName("grand_total") val grandTotal: Double? = null,
    @SerializedName("can_checkout") val canCheckout: Boolean? = null,
)

data class CartWarningDto(
    val code: String? = null,
    val message: String? = null,
    val severity: String? = null,
)

data class AddCartItemRequestDto(
    @SerializedName("product_id") val productId: Long? = null,
    @SerializedName("partner_branch_product_id") val partnerBranchProductId: Long? = null,
    val quantity: Int,
)

data class UpdateCartItemRequestDto(
    val quantity: Int,
)

data class MergeGuestCartRequestDto(
    @SerializedName("guest_token") val guestToken: String,
)

data class CouponRequestDto(
    @SerializedName("seller_id") val sellerId: Long? = null,
    @SerializedName("partner_branch_id") val partnerBranchId: Long? = null,
    val code: String,
)

data class CheckoutSummaryDto(
    val success: Boolean? = null,
    val message: String? = null,
    val data: CheckoutSummaryDto? = null,
    val groups: List<CheckoutSellerGroupDto> = emptyList(),
    val totals: CheckoutSummaryTotalsDto? = null,
    @SerializedName("can_checkout") val canCheckout: Boolean? = null,
)

data class CheckoutSellerGroupDto(
    val seller: SellerCardDto? = null,
    @SerializedName("partner_branch") val partnerBranch: SellerCardDto? = null,
    val items: List<CheckoutItemDto> = emptyList(),
    @SerializedName("delivery_fee") val deliveryFee: Double? = null,
    val warnings: List<CartWarningDto> = emptyList(),
)

data class CheckoutItemDto(
    val id: Long? = null,
    val product: ProductCardDto? = null,
    val quantity: Int? = null,
    @SerializedName("unit_price") val unitPrice: Double? = null,
    val subtotal: Double? = null,
)

data class CheckoutSummaryTotalsDto(
    val subtotal: Double? = null,
    @SerializedName("delivery_total") val deliveryTotal: Double? = null,
    val discounts: Double? = null,
    @SerializedName("grand_total") val grandTotal: Double? = null,
)

data class PlaceOrderRequestDto(
    @SerializedName("buyer_address_id") val buyerAddressId: Long,
    @SerializedName("payment_method") val paymentMethod: String,
    val notes: String? = null,
)

data class DeliveryCheckRequestDto(
    @SerializedName("buyer_address_id") val buyerAddressId: Long? = null,
    @SerializedName("partner_branch_id") val partnerBranchId: Long? = null,
    @SerializedName("seller_id") val sellerId: Long? = null,
    val subtotal: Double? = null,
)

data class DeliveryBulkCheckRequestDto(
    @SerializedName("buyer_address_id") val buyerAddressId: Long? = null,
    @SerializedName("partner_branch_ids") val partnerBranchIds: List<Long> = emptyList(),
    @SerializedName("seller_ids") val sellerIds: List<Long> = emptyList(),
)

data class DeliveryCheckResponseDto(
    @SerializedName("can_deliver") val canDeliver: Boolean? = null,
    @SerializedName("delivery_fee") val deliveryFee: Double? = null,
    val message: String? = null,
    val warnings: List<CartWarningDto> = emptyList(),
)

data class BuyerAddressDto(
    val id: Long? = null,
    val label: String? = null,
    @SerializedName("recipient_name") val recipientName: String? = null,
    val phone: String? = null,
    val city: String? = null,
    val area: String? = null,
    val street: String? = null,
    val building: String? = null,
    val floor: String? = null,
    val apartment: String? = null,
    val landmark: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    @SerializedName("is_default") val isDefault: Boolean? = null,
    @SerializedName("is_primary") val isPrimary: Boolean? = null,
    @SerializedName("region_id") val regionId: Long? = null,
    @SerializedName("detailed_address") val detailedAddress: String? = null,
    @SerializedName("address_text") val addressText: String? = null,
)

data class CreateAddressRequestDto(
    val label: String,
    @SerializedName("recipient_name") val recipientName: String,
    val phone: String,
    @SerializedName("region_id") val regionId: Long? = null,
    @SerializedName("address_text") val addressText: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
)

data class UpdateAddressRequestDto(
    val label: String? = null,
    @SerializedName("recipient_name") val recipientName: String? = null,
    val phone: String? = null,
    @SerializedName("address_text") val addressText: String? = null,
)

data class ConfirmAddressLocationRequestDto(
    val latitude: Double,
    val longitude: Double,
)

data class OrderDto(
    val id: Long? = null,
    val status: String? = null,
    @SerializedName("grand_total") val grandTotal: Double? = null,
    @SerializedName("created_at") val createdAt: String? = null,
)

data class OrderDetailsDto(
    val order: OrderDto? = null,
    val items: List<CheckoutItemDto> = emptyList(),
    val timeline: List<OrderTimelineDto> = emptyList(),
)

data class OrderTimelineDto(
    val status: String? = null,
    val title: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
)

data class CancelOrderResponseDto(
    val success: Boolean? = null,
    val message: String? = null,
)

data class PaymentMethodDto(
    val id: String? = null,
    val code: String? = null,
    val name: String? = null,
    @SerializedName("is_active") val isActive: Boolean? = null,
)

data class WishlistDto(
    val products: List<ProductCardDto> = emptyList(),
    val message: String? = null,
)

data class NotificationDto(
    val id: Long? = null,
    val type: String? = null,
    @SerializedName("target_type") val targetType: String? = null,
    @SerializedName("target_id") val targetId: Long? = null,
    val title: String? = null,
    val body: String? = null,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("is_unread") val isUnread: Boolean? = null,
    @SerializedName("read_at") val readAt: String? = null,
)

data class RegisterDeviceTokenRequestDto(
    val token: String,
    val platform: String = "android",
)

data class SellerCompatibilityResponseDto(
    val data: List<SellerCardDto> = emptyList(),
    val seller: SellerCardDto? = null,
    val products: List<ProductCardDto> = emptyList(),
    val message: String? = null,
)
