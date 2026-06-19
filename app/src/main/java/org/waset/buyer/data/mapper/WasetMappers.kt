package org.waset.buyer.data.mapper

import org.waset.buyer.data.dto.AppConfigDataDto
import org.waset.buyer.data.dto.BannerDto
import org.waset.buyer.data.dto.BuyerAddressDto
import org.waset.buyer.data.dto.CartItemDto
import org.waset.buyer.data.dto.CartResponseDto
import org.waset.buyer.data.dto.CartSellerGroupDto
import org.waset.buyer.data.dto.CartSummaryDto
import org.waset.buyer.data.dto.CategoryDto
import org.waset.buyer.data.dto.CheckoutSummaryDto
import org.waset.buyer.data.dto.CheckoutSummaryTotalsDto
import org.waset.buyer.data.dto.DeliveryCheckResponseDto
import org.waset.buyer.data.dto.GuestCartDataDto
import org.waset.buyer.data.dto.HomeDataDto
import org.waset.buyer.data.dto.HomeResponseDto
import org.waset.buyer.data.dto.HomeSectionDto
import org.waset.buyer.data.dto.NotificationDto
import org.waset.buyer.data.dto.OrderDto
import org.waset.buyer.data.dto.PaymentMethodDto
import org.waset.buyer.data.dto.ProductCardDto
import org.waset.buyer.data.dto.RemoteThemeDto
import org.waset.buyer.data.dto.SellerCardDto
import org.waset.buyer.domain.model.Address
import org.waset.buyer.domain.model.AppConfig
import org.waset.buyer.domain.model.Banner
import org.waset.buyer.domain.model.CartItem
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.Category
import org.waset.buyer.domain.model.CheckoutSummary
import org.waset.buyer.domain.model.DeliveryCheck
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.HomeSectionType
import org.waset.buyer.domain.model.Money
import org.waset.buyer.domain.model.NotificationItem
import org.waset.buyer.domain.model.NotificationType
import org.waset.buyer.domain.model.Order
import org.waset.buyer.domain.model.PaymentOption
import org.waset.buyer.domain.model.Product
import org.waset.buyer.domain.model.RemoteTheme
import org.waset.buyer.domain.model.Seller

fun AppConfigDataDto.toDomain(): AppConfig = AppConfig(
    maintenanceMode = maintenanceMode ?: false,
    forceUpdate = forceUpdate ?: false,
    supportPhone = supportPhone,
    supportEmail = supportEmail,
    remoteTheme = remoteTheme?.toDomain(),
)

fun RemoteThemeDto.toDomain(): RemoteTheme = RemoteTheme(
    primary = colors?.primary,
    secondary = colors?.secondary,
    background = colors?.background,
    surface = colors?.surface,
)

fun SellerCardDto.toDomain(): Seller {
    val resolvedId = partnerBranchId ?: sellerId ?: partnerId ?: id ?: 0
    return Seller(
        id = resolvedId,
        name = firstText(name, nameAr, nameEn, sellerName, partnerName, branchName),
        logoUrl = logoUrl.orEmpty(),
        rating = rating ?: 0.0,
        deliveryTime = deliveryTime.orEmpty(),
        deliveryFee = Money(deliveryFee ?: 0.0),
        isOpen = isOpen ?: true,
        minimumOrder = Money(minimumOrder ?: 0.0),
        sellerId = sellerId,
        partnerId = partnerId,
        partnerBranchId = partnerBranchId,
        partnerName = partnerName,
        branchName = branchName,
    )
}

fun ProductCardDto.toDomain(fallbackSeller: Seller? = null): Product {
    val currentPrice = finalPrice ?: price ?: 0.0
    return Product(
        id = resolveProductId(),
        name = firstText(name, nameAr, nameEn),
        seller = fallbackSeller ?: toFallbackSeller(),
        imageUrls = resolvedImages(),
        price = Money(currentPrice),
        oldPrice = oldPrice?.let(::Money),
        discountPercent = discountPercentage ?: discountPercent,
        unit = unit.orEmpty(),
        description = description.orEmpty(),
        isInStock = isAvailable(),
        isFavorite = isInWishlist ?: false,
        productId = productId,
        partnerBranchProductId = partnerBranchProductId,
        offerId = offerId,
        sellerId = sellerId,
        partnerId = partnerId,
        partnerBranchId = partnerBranchId,
        stockStatus = stockStatus,
    )
}

fun HomeSectionDto.toDomain(): HomeSection {
    return HomeSection(
        id = resolveSectionId(),
        title = firstText(title, titleAr, titleEn, type, mobileType),
        type = resolveSectionType(),
        products = resolveSectionProducts(),
        sellers = resolveSectionSellers(),
        banners = resolveSectionBanners(),
        categories = resolveSectionCategories(),
        mobileType = mobileType,
        displayStyle = displayStyle,
        sortOrder = sortOrder ?: 0,
        isActive = isActive ?: true,
        metadata = metadata.orEmpty(),
    )
}

fun HomeDataDto.toDomainSections(): List<HomeSection> {
    val contractSections = sections.ifEmpty { homeSections }
    val dynamicSections = contractSections
        .filter { it.isActive != false }
        .map { it.toDomain() }
    val rootBannerSection = banners
        .filter { it.isActive != false }
        .takeIf { it.isNotEmpty() }
        ?.let { bannerDtos ->
            HomeSection(
                id = "root_banners",
                title = "",
                type = HomeSectionType.Banners,
                banners = bannerDtos.map { it.toDomain() },
                sortOrder = Int.MIN_VALUE,
            )
        }
    val rootCategorySection = categories
        .takeIf { it.isNotEmpty() }
        ?.let { categoryDtos ->
            HomeSection(
                id = "root_categories",
                title = "",
                type = HomeSectionType.Categories,
                categories = categoryDtos.map { it.toDomain() },
                sortOrder = Int.MIN_VALUE + 1,
            )
        }

    return listOfNotNull(rootBannerSection, rootCategorySection)
        .plus(dynamicSections)
        .filterNot { section -> section.isEmpty() }
        .sortedBy { it.sortOrder }
}

fun HomeResponseDto.toDomainSections(): List<HomeSection> {
    val nestedSections = data?.toDomainSections().orEmpty()
    if (nestedSections.isNotEmpty()) {
        return nestedSections
    }
    return HomeDataDto(
        banners = banners,
        categories = categories,
        sections = sections,
    ).toDomainSections()
}

fun BannerDto.toDomain(): Banner = Banner(
    id = id ?: 0,
    title = firstText(title, titleAr, titleEn),
    subtitle = firstText(subtitle, subtitleAr, subtitleEn),
    imageUrl = imageUrl,
    targetType = targetType,
    targetId = targetId,
)

fun CategoryDto.toDomain(): Category = Category(
    id = id ?: 0,
    name = firstText(name, nameAr, nameEn, slug),
    iconKey = iconKey ?: slug ?: iconUrl.orEmpty(),
)

private fun ProductCardDto.resolveProductId(): Long = partnerBranchProductId ?: productId ?: offerId ?: id ?: 0

private fun ProductCardDto.resolvedImages(): List<String> =
    images
        .filter { it.isNotBlank() }
        .ifEmpty { listOfNotNull(imageUrl, mainImageUrl, thumbnailUrl) }

private fun ProductCardDto.isAvailable(): Boolean = isInStock ?: stockStatus?.equals("in_stock", ignoreCase = true) ?: true

private fun ProductCardDto.toFallbackSeller(): Seller = Seller(
    id = partnerBranchId ?: sellerId ?: partnerId ?: 0,
    name = firstText(sellerName, partnerName, branchName),
    logoUrl = "",
    rating = 0.0,
    deliveryTime = "",
    deliveryFee = Money(0.0),
    isOpen = true,
    minimumOrder = Money(0.0),
    sellerId = sellerId,
    partnerId = partnerId,
    partnerBranchId = partnerBranchId,
    partnerName = partnerName,
    branchName = branchName,
)

private fun HomeSectionDto.resolveSectionId(): String =
    id ?: type ?: mobileType ?: firstText(title, titleAr, titleEn)

private fun HomeSectionDto.resolveSectionType(): HomeSectionType = when ((mobileType ?: type).orEmpty().lowercase()) {
    "offers", "flash_deals", "hot_deals", "discounts" -> HomeSectionType.Offers
    "best_sellers", "best_selling" -> HomeSectionType.BestSellers
    "nearby_sellers" -> HomeSectionType.NearbySellers
    "sellers", "stores", "partners" -> HomeSectionType.Sellers
    "new_arrivals", "latest_products" -> HomeSectionType.NewArrivals
    "banners", "slider", "hero_banners" -> HomeSectionType.Banners
    "categories", "departments" -> HomeSectionType.Categories
    "products", "featured_products", "recommended_products" -> HomeSectionType.Products
    else -> HomeSectionType.Unknown
}

private fun HomeSectionDto.resolveSectionSellers(): List<Seller> =
    sellers.map { it.toDomain() } + items.mapNotNull { it.seller?.toDomain() }

private fun HomeSectionDto.resolveSectionProducts(): List<Product> =
    products.map { it.toDomain() } + items.mapNotNull { item -> item.product?.toDomain(item.seller?.toDomain()) }

private fun HomeSectionDto.resolveSectionBanners(): List<Banner> =
    banners.map { it.toDomain() } + items.mapNotNull { it.banner?.toDomain() }

private fun HomeSectionDto.resolveSectionCategories(): List<Category> =
    items.mapNotNull { it.category?.toDomain() }

private fun HomeSection.isEmpty(): Boolean =
    products.isEmpty() && sellers.isEmpty() && banners.isEmpty() && categories.isEmpty()

private fun firstText(vararg values: String?): String =
    values.firstOrNull { !it.isNullOrBlank() }.orEmpty()

fun CartSellerGroupDto.toDomain(): CartSellerGroup {
    val resolvedSeller = partnerBranch?.toDomain() ?: partner?.toDomain() ?: seller?.toDomain() ?: emptySeller(
        deliveryFee = deliveryFee ?: 0.0,
    )
    return CartSellerGroup(
        seller = resolvedSeller,
        items = items.map { it.toDomain(resolvedSeller) },
        couponCode = coupon.orEmpty(),
        warning = warnings.firstOrNull()?.message,
        subtotal = Money(subtotal ?: 0.0),
        deliveryFee = Money(deliveryFee ?: 0.0),
        discount = Money(discount ?: 0.0),
        total = Money(total ?: 0.0),
        warnings = warnings.mapNotNull { it.message },
        canCheckout = canCheckout ?: true,
    )
}

fun CartItemDto.toDomain(seller: Seller): CartItem = CartItem(
    id = id ?: 0,
    product = product?.toDomain(seller) ?: Product(
        id = 0,
        name = "",
        seller = seller,
        imageUrls = emptyList(),
        price = Money(unitPrice ?: 0.0),
        oldPrice = null,
        discountPercent = null,
        unit = "",
        description = "",
        isInStock = true,
    ),
    quantity = quantity ?: 1,
    warning = warning ?: warnings.firstOrNull()?.message,
)

fun CartResponseDto.toDomainGroups(): List<CartSellerGroup> {
    val source = data ?: this
    val groupedItems = source.sellerGroups.ifEmpty { source.groups }
    return when {
        groupedItems.isNotEmpty() -> groupedItems.map { it.toDomain() }
        source.items.isEmpty() -> emptyList()
        else -> {
            val seller = emptySeller()
            listOf(
                CartSellerGroup(
                    seller = seller,
                    items = source.items.map { it.toDomain(seller) },
                    subtotal = Money(source.summary?.subtotal ?: 0.0),
                    deliveryFee = Money(source.summary?.deliveryFee ?: source.summary?.deliveryTotal ?: 0.0),
                    discount = Money(source.summary?.discount ?: source.summary?.discounts ?: 0.0),
                    total = Money(source.summary?.total ?: source.summary?.grandTotal ?: 0.0),
                    canCheckout = source.summary?.canCheckout ?: true,
                ),
            )
        }
    }
}

fun GuestCartDataDto.toDomainGroups(): List<CartSellerGroup> {
    val groupedItems = sellerGroups.ifEmpty { groups }
    val cartGroups = cart?.toDomainGroups().orEmpty()
    return when {
        groupedItems.isNotEmpty() -> groupedItems.map { it.toDomain() }
        cartGroups.isNotEmpty() || items.isEmpty() -> cartGroups
        else -> {
            val seller = emptySeller()
            listOf(CartSellerGroup(seller = seller, items = items.map { it.toDomain(seller) }))
        }
    }
}

fun CartSummaryDto.toDomain(): CheckoutSummary = CheckoutSummary(
    subtotal = Money(subtotal ?: 0.0),
    deliveryTotal = Money(deliveryTotal ?: deliveryFee ?: 0.0),
    discounts = Money(discounts ?: discount ?: 0.0),
    grandTotal = Money(grandTotal ?: total ?: 0.0),
    canCheckout = canCheckout ?: true,
)

fun CheckoutSummaryDto.toDomain(): CheckoutSummary {
    val source = data ?: this
    val totals = source.totals ?: CheckoutSummaryTotalsDto()
    return CheckoutSummary(
        subtotal = Money(totals.subtotal ?: 0.0),
        deliveryTotal = Money(totals.deliveryTotal ?: 0.0),
        discounts = Money(totals.discounts ?: 0.0),
        grandTotal = Money(totals.grandTotal ?: 0.0),
        canCheckout = source.canCheckout ?: true,
    )
}

fun BuyerAddressDto.toDomain(): Address = Address(
    id = id ?: 0,
    label = label.orEmpty(),
    line = detailedAddress ?: addressText ?: listOfNotNull(street, building, area, city).joinToString(", "),
    isDefault = isDefault ?: isPrimary ?: false,
    recipientName = recipientName,
    phone = phone,
    city = city,
    area = area,
    street = street,
    building = building,
    floor = floor,
    apartment = apartment,
    landmark = landmark,
    latitude = latitude,
    longitude = longitude,
    isPrimary = isPrimary ?: isDefault ?: false,
    regionId = regionId,
    detailedAddress = detailedAddress,
    addressText = addressText,
)

private fun emptySeller(deliveryFee: Double = 0.0): Seller = Seller(
    id = 0,
    name = "",
    logoUrl = "",
    rating = 0.0,
    deliveryTime = "",
    deliveryFee = Money(deliveryFee),
    isOpen = true,
    minimumOrder = Money(0.0),
)

fun OrderDto.toDomain(): Order = Order(
    id = id ?: 0,
    status = status.orEmpty(),
    grandTotal = Money(grandTotal ?: 0.0),
    createdAt = createdAt.orEmpty(),
)

fun PaymentMethodDto.toDomain(): PaymentOption = PaymentOption(
    code = code ?: id.orEmpty(),
    name = name.orEmpty(),
    isActive = isActive ?: true,
)

fun DeliveryCheckResponseDto.toDomain(): DeliveryCheck = DeliveryCheck(
    canDeliver = canDeliver ?: false,
    deliveryFee = Money(deliveryFee ?: 0.0),
    message = message,
)

fun NotificationDto.toDomain(): NotificationItem = NotificationItem(
    id = id ?: 0,
    type = when (type) {
        "order_status" -> NotificationType.OrderStatus
        "seller_offer" -> NotificationType.SellerOffer
        "product_offer" -> NotificationType.ProductOffer
        "cart_warning" -> NotificationType.CartWarning
        else -> NotificationType.General
    },
    targetType = targetType.orEmpty(),
    targetId = targetId,
    title = title.orEmpty(),
    body = body.orEmpty(),
    createdAt = createdAt.orEmpty(),
    isUnread = isUnread ?: readAt == null,
)
