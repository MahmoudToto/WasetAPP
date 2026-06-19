package org.waset.buyer.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.theme.WasetComponentPreview
import org.waset.buyer.core.designsystem.theme.WasetDimensions
import org.waset.buyer.core.designsystem.theme.WasetElevation
import org.waset.buyer.core.designsystem.theme.WasetSemanticColors
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.core.designsystem.theme.WasetTheme
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.Category
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.HomeSectionType
import org.waset.buyer.domain.model.Product
import org.waset.buyer.domain.model.Seller

@Composable
fun WasetProductCard(
    product: Product,
    onClick: () -> Unit,
    onAddClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier,
    isAdding: Boolean = false,
) {
    Card(
        onClick = onClick,
        modifier = modifier.width(WasetDimensions.productCardWidth),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = WasetElevation.card),
    ) {
        Column {
            ProductImage(
                product = product,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WasetDimensions.productImageHeight),
                onFavoriteClick = onFavoriteClick,
            )
            Column(
                modifier = Modifier.padding(WasetSpacing.md),
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.xs),
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = product.seller.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(WasetSpacing.xs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    WasetPriceText(product.price.formatted)
                    product.oldPrice?.let { WasetOldPriceText(it.formatted) }
                }
                FilledTonalIconButton(
                    onClick = onAddClick,
                    enabled = !isAdding,
                    modifier = Modifier
                        .align(Alignment.End)
                        .size(WasetDimensions.compactButtonHeight),
                ) {
                    if (isAdding) {
                        CircularProgressIndicator(modifier = Modifier.size(WasetDimensions.iconXs))
                    } else {
                        Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add))
                    }
                }
            }
        }
    }
}

@Composable
fun WasetCompactProductCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.width(WasetDimensions.compactProductCardWidth),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(WasetSpacing.sm),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.xs),
        ) {
            AsyncImage(
                model = product.imageUrls.firstOrNull(),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Crop,
                placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
                error = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
            )
            Text(text = product.name, style = MaterialTheme.typography.labelLarge, maxLines = 2)
            WasetPriceText(product.price.formatted)
        }
    }
}

@Composable
fun WasetHorizontalProductCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.md),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = product.imageUrls.firstOrNull(),
                contentDescription = product.name,
                modifier = Modifier
                    .size(88.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Crop,
                placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
                error = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.xs),
            ) {
                Text(product.name, style = MaterialTheme.typography.titleMedium, maxLines = 2)
                Text(product.seller.name, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                WasetPriceText(product.price.formatted)
            }
        }
    }
}

@Composable
fun WasetProductImageCarousel(
    imageUrls: List<String>,
    contentDescription: String,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
    ) {
        items(imageUrls.ifEmpty { listOf("") }) { imageUrl ->
            AsyncImage(
                model = imageUrl,
                contentDescription = contentDescription,
                modifier = Modifier
                    .fillParentMaxWidth()
                    .height(WasetDimensions.carouselImageHeight)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Crop,
                placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
                error = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
            )
        }
    }
}

@Composable
fun WasetCategoryCard(
    category: Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.width(WasetDimensions.categorySize),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = WasetElevation.card,
    ) {
        Column(
            modifier = Modifier.padding(WasetSpacing.md),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.sm),
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
            ) {
                Icon(
                    imageVector = categoryIcon(category.iconKey),
                    contentDescription = category.name,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(WasetSpacing.sm)
                        .size(WasetDimensions.iconMd),
                )
            }
            Text(
                text = category.name,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun WasetSellerCard(
    seller: Seller,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.widthIn(min = 240.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = WasetElevation.card),
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.md),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SellerLogo(seller)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.xs),
            ) {
                Text(seller.name, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                WasetRatingRow(seller.rating)
                Text(
                    text = "${seller.deliveryTime} • ${seller.deliveryFee.formatted}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            SellerStatusBadge(seller.isOpen)
        }
    }
}

@Composable
fun WasetSellerHeaderCard(
    seller: Seller,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = WasetElevation.card,
    ) {
        Row(
            modifier = Modifier.padding(WasetSpacing.lg),
            horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SellerLogo(seller)
            Column(modifier = Modifier.weight(1f)) {
                Text(seller.name, style = MaterialTheme.typography.titleLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm)) {
                    WasetRatingRow(seller.rating)
                    Text(seller.deliveryTime, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            SellerStatusBadge(seller.isOpen)
        }
    }
}

@Composable
fun WasetOfferBanner(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WasetDimensions.bannerHeight),
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    ) {
        Box {
            if (!imageUrl.isNullOrBlank()) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = title,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop,
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.78f)),
                )
            }
            Column(
                modifier = Modifier.padding(WasetSpacing.xl),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(text = title, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(WasetSpacing.sm))
                Text(text = subtitle, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun WasetHomeSection(
    section: HomeSection,
    onProductClick: (Product) -> Unit,
    onSellerClick: (Seller) -> Unit,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
    ) {
        WasetSectionHeader(title = section.title, onSeeAllClick = onSeeAllClick)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.md)) {
            when (section.type) {
                HomeSectionType.NearbySellers -> items(section.sellers) { seller ->
                    WasetSellerCard(seller = seller, onClick = { onSellerClick(seller) })
                }
                else -> items(section.products) { product ->
                    WasetProductCard(
                        product = product,
                        onClick = { onProductClick(product) },
                        onAddClick = {},
                        onFavoriteClick = {},
                    )
                }
            }
        }
    }
}

@Composable
fun WasetSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    onSeeAllClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = title, style = MaterialTheme.typography.titleLarge)
        if (onSeeAllClick != null) {
            WasetOutlinedButton(
                text = stringResource(R.string.see_all),
                onClick = onSeeAllClick,
                modifier = Modifier.heightIn(min = WasetDimensions.compactButtonHeight),
            )
        }
    }
}

@Composable
private fun ProductImage(
    product: Product,
    modifier: Modifier,
    onFavoriteClick: () -> Unit,
) {
    Box(modifier = modifier) {
        AsyncImage(
            model = product.imageUrls.firstOrNull(),
            contentDescription = product.name,
            modifier = Modifier
                .matchParentSize()
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentScale = ContentScale.Crop,
            placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
            error = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
        )
        product.discountPercent?.let { discount ->
            WasetBadge(
                text = "-$discount%",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(WasetSpacing.sm),
                tone = WasetBadgeTone.Error,
            )
        }
        IconButton(
            onClick = onFavoriteClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(WasetSpacing.xs),
        ) {
            Icon(
                imageVector = if (product.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = null,
                tint = if (product.isFavorite) WasetSemanticColors.error else MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun SellerLogo(seller: Seller) {
    AsyncImage(
        model = seller.logoUrl,
        contentDescription = seller.name,
        modifier = Modifier
            .size(WasetDimensions.sellerLogoSize)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentScale = ContentScale.Crop,
        placeholder = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
        error = ColorPainter(MaterialTheme.colorScheme.surfaceVariant),
    )
}

@Composable
private fun SellerStatusBadge(isOpen: Boolean) {
    WasetBadge(
        text = stringResource(if (isOpen) R.string.open else R.string.closed),
        tone = if (isOpen) WasetBadgeTone.Success else WasetBadgeTone.Warning,
    )
}

private fun categoryIcon(key: String): ImageVector = when (key) {
    "market" -> Icons.Default.Storefront
    "pharmacy" -> Icons.Default.LocalPharmacy
    "restaurant" -> Icons.Default.Restaurant
    "home" -> Icons.Default.Home
    "electronics" -> Icons.Default.Devices
    else -> Icons.Default.Category
}

@WasetComponentPreview
@Composable
private fun WasetMarketplacePreview() {
    WasetTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(WasetSpacing.lg),
            verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
        ) {
            WasetOfferBanner(title = "Weekend offers", subtitle = "Fresh deals from nearby sellers")
            WasetProductCard(
                product = WasetSampleData.products.first(),
                onClick = {},
                onAddClick = {},
                onFavoriteClick = {},
            )
        }
    }
}
