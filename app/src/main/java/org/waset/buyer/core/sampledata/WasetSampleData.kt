package org.waset.buyer.core.sampledata

import org.waset.buyer.domain.model.Address
import org.waset.buyer.domain.model.CartItem
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.Category
import org.waset.buyer.domain.model.CheckoutSummary
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.HomeSectionType
import org.waset.buyer.domain.model.Money
import org.waset.buyer.domain.model.NotificationItem
import org.waset.buyer.domain.model.NotificationType
import org.waset.buyer.domain.model.PaymentMethod
import org.waset.buyer.domain.model.Product
import org.waset.buyer.domain.model.Seller
import org.waset.buyer.domain.model.UserProfile

object WasetSampleData {
    private const val IMAGE_BASE = "https://images.unsplash.com"

    val sellers = listOf(
        Seller(
            id = 1,
            name = "Fresh Market",
            logoUrl = "$IMAGE_BASE/photo-1542838132-92c53300491e?w=240&q=80",
            rating = 4.8,
            deliveryTime = "25-35 min",
            deliveryFee = Money(18.0),
            isOpen = true,
            minimumOrder = Money(120.0),
        ),
        Seller(
            id = 2,
            name = "City Pharmacy",
            logoUrl = "$IMAGE_BASE/photo-1587854692152-cbe660dbde88?w=240&q=80",
            rating = 4.7,
            deliveryTime = "20-30 min",
            deliveryFee = Money(12.0),
            isOpen = true,
            minimumOrder = Money(80.0),
        ),
        Seller(
            id = 3,
            name = "Home Point",
            logoUrl = "$IMAGE_BASE/photo-1556228578-8c89e6adf883?w=240&q=80",
            rating = 4.5,
            deliveryTime = "45-60 min",
            deliveryFee = Money(25.0),
            isOpen = false,
            minimumOrder = Money(200.0),
        ),
    )

    val categories = listOf(
        Category(1, "Supermarket", "market"),
        Category(2, "Pharmacy", "pharmacy"),
        Category(3, "Restaurants", "restaurant"),
        Category(4, "Home", "home"),
        Category(5, "Electronics", "electronics"),
    )

    val products = listOf(
        Product(
            id = 1,
            name = "Organic Honey",
            seller = sellers[0],
            imageUrls = listOf("$IMAGE_BASE/photo-1587049352846-4a222e784d38?w=900&q=80"),
            price = Money(95.0),
            oldPrice = Money(120.0),
            discountPercent = 21,
            unit = "500 g",
            description = "Pure honey from local farms with a rich floral taste.",
            isInStock = true,
        ),
        Product(
            id = 2,
            name = "Vitamin C Pack",
            seller = sellers[1],
            imageUrls = listOf("$IMAGE_BASE/photo-1584308666744-24d5c474f2ae?w=900&q=80"),
            price = Money(140.0),
            oldPrice = null,
            discountPercent = null,
            unit = "30 tablets",
            description = "Daily vitamin support from trusted local pharmacy stock.",
            isInStock = true,
        ),
        Product(
            id = 3,
            name = "Ceramic Dinner Set",
            seller = sellers[2],
            imageUrls = listOf("$IMAGE_BASE/photo-1603199506016-b9a594b593c0?w=900&q=80"),
            price = Money(620.0),
            oldPrice = Money(760.0),
            discountPercent = 18,
            unit = "12 pcs",
            description = "Rounded white ceramic set suitable for everyday meals.",
            isInStock = true,
        ),
        Product(
            id = 4,
            name = "Wireless Earbuds",
            seller = sellers[2],
            imageUrls = listOf("$IMAGE_BASE/photo-1590658268037-6bf12165a8df?w=900&q=80"),
            price = Money(890.0),
            oldPrice = Money(999.0),
            discountPercent = 11,
            unit = "1 box",
            description = "Compact earbuds with charging case and clear voice calls.",
            isInStock = true,
        ),
    )

    val homeSections = listOf(
        HomeSection("offers", "Offers", HomeSectionType.Offers, products = products.take(3)),
        HomeSection("best-sellers", "Best sellers", HomeSectionType.BestSellers, products = products.shuffled()),
        HomeSection("nearby-sellers", "Nearby sellers", HomeSectionType.NearbySellers, sellers = sellers),
        HomeSection("new-arrivals", "New arrivals", HomeSectionType.NewArrivals, products = products.reversed()),
    )

    val cartGroups = listOf(
        CartSellerGroup(
            seller = sellers[0],
            items = listOf(
                CartItem(1, products[0], quantity = 2),
                CartItem(2, products[1].copy(seller = sellers[0]), quantity = 1, warning = "Price may update before checkout"),
            ),
            warning = "Minimum order is not reached yet",
        ),
        CartSellerGroup(
            seller = sellers[2],
            items = listOf(CartItem(3, products[2], quantity = 1)),
            warning = "Seller is currently closed",
        ),
    )

    val checkoutSummary = CheckoutSummary(
        subtotal = Money(950.0),
        deliveryTotal = Money(43.0),
        discounts = Money(35.0),
        grandTotal = Money(958.0),
        canCheckout = true,
    )

    val address = Address(
        id = 1,
        label = "Home",
        line = "Nasr City, Cairo, Building 12",
        isDefault = true,
    )

    val paymentMethods = listOf(PaymentMethod.Cash, PaymentMethod.InstaPay, PaymentMethod.BankTransfer)

    val notifications = listOf(
        NotificationItem(
            id = 1,
            type = NotificationType.OrderStatus,
            targetType = "order",
            targetId = 123,
            title = "Order is being prepared",
            body = "Fresh Market accepted your order and started preparing it.",
            createdAt = "5 min",
            isUnread = true,
        ),
        NotificationItem(
            id = 2,
            type = NotificationType.SellerOffer,
            targetType = "seller",
            targetId = 2,
            title = "Pharmacy offer",
            body = "City Pharmacy has a new health essentials bundle.",
            createdAt = "1 h",
            isUnread = true,
        ),
        NotificationItem(
            id = 3,
            type = NotificationType.CartWarning,
            targetType = "cart",
            targetId = null,
            title = "Cart reminder",
            body = "One seller in your cart is currently closed.",
            createdAt = "Yesterday",
            isUnread = false,
        ),
    )

    val profile = UserProfile(
        name = "Waset Guest",
        phone = "Complete your profile later",
        avatarUrl = null,
    )
}
