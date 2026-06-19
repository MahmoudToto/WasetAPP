package org.waset.buyer.domain.model

data class Money(
    val amount: Double,
    val currency: String = "EGP",
) {
    val formatted: String = "$currency ${"%.2f".format(amount)}"
}

data class Seller(
    val id: Long,
    val name: String,
    val logoUrl: String,
    val rating: Double,
    val deliveryTime: String,
    val deliveryFee: Money,
    val isOpen: Boolean,
    val minimumOrder: Money,
    val sellerId: Long? = null,
    val partnerId: Long? = null,
    val partnerBranchId: Long? = null,
    val partnerName: String? = null,
    val branchName: String? = null,
)

data class Product(
    val id: Long,
    val name: String,
    val seller: Seller,
    val imageUrls: List<String>,
    val price: Money,
    val oldPrice: Money?,
    val discountPercent: Int?,
    val unit: String,
    val description: String,
    val isInStock: Boolean,
    val isFavorite: Boolean = false,
    val productId: Long? = null,
    val partnerBranchProductId: Long? = null,
    val offerId: Long? = null,
    val sellerId: Long? = null,
    val partnerId: Long? = null,
    val partnerBranchId: Long? = null,
    val stockStatus: String? = null,
)

data class Category(
    val id: Long,
    val name: String,
    val iconKey: String,
)

data class Banner(
    val id: Long,
    val title: String,
    val subtitle: String,
    val imageUrl: String?,
    val targetType: String? = null,
    val targetId: Long? = null,
)

data class HomeSection(
    val id: String,
    val title: String,
    val type: HomeSectionType,
    val products: List<Product> = emptyList(),
    val sellers: List<Seller> = emptyList(),
    val banners: List<Banner> = emptyList(),
    val categories: List<Category> = emptyList(),
    val mobileType: String? = null,
    val displayStyle: String? = null,
    val sortOrder: Int = 0,
    val isActive: Boolean = true,
    val metadata: Map<String, Any?> = emptyMap(),
)

enum class HomeSectionType {
    Offers,
    BestSellers,
    NearbySellers,
    NewArrivals,
    Banners,
    Categories,
    Products,
    Sellers,
    Unknown,
}

data class CartItem(
    val id: Long,
    val product: Product,
    val quantity: Int,
    val warning: String? = null,
)

data class CartSellerGroup(
    val seller: Seller,
    val items: List<CartItem>,
    val couponCode: String = "",
    val warning: String? = null,
    val subtotal: Money = Money(0.0),
    val deliveryFee: Money = Money(0.0),
    val discount: Money = Money(0.0),
    val total: Money = Money(0.0),
    val warnings: List<String> = emptyList(),
    val canCheckout: Boolean = true,
)

data class CheckoutSummary(
    val subtotal: Money,
    val deliveryTotal: Money,
    val discounts: Money,
    val grandTotal: Money,
    val canCheckout: Boolean,
)

data class Address(
    val id: Long,
    val label: String,
    val line: String,
    val isDefault: Boolean,
    val recipientName: String? = null,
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
    val isPrimary: Boolean = isDefault,
    val regionId: Long? = null,
    val detailedAddress: String? = null,
    val addressText: String? = line,
)

enum class PaymentMethod {
    Cash,
    InstaPay,
    BankTransfer,
}

data class NotificationItem(
    val id: Long,
    val type: NotificationType,
    val targetType: String,
    val targetId: Long?,
    val title: String,
    val body: String,
    val createdAt: String,
    val isUnread: Boolean,
)

enum class NotificationType {
    OrderStatus,
    SellerOffer,
    ProductOffer,
    CartWarning,
    General,
}

data class UserProfile(
    val name: String,
    val phone: String,
    val avatarUrl: String?,
)

data class AppConfig(
    val maintenanceMode: Boolean = false,
    val forceUpdate: Boolean = false,
    val supportPhone: String? = null,
    val supportEmail: String? = null,
    val remoteTheme: RemoteTheme? = null,
)

data class RemoteTheme(
    val primary: String? = null,
    val secondary: String? = null,
    val background: String? = null,
    val surface: String? = null,
)

data class Order(
    val id: Long,
    val status: String,
    val grandTotal: Money,
    val createdAt: String,
)

data class DeliveryCheck(
    val canDeliver: Boolean,
    val deliveryFee: Money,
    val message: String?,
)

data class PaymentOption(
    val code: String,
    val name: String,
    val isActive: Boolean,
)
