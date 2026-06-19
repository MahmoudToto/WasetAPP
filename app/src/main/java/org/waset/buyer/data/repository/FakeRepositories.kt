package org.waset.buyer.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.CheckoutSummary
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.NotificationItem
import org.waset.buyer.domain.model.Product
import org.waset.buyer.domain.repository.CartRepository
import org.waset.buyer.domain.repository.CheckoutRepository
import org.waset.buyer.domain.repository.HomeRepository
import org.waset.buyer.domain.repository.NotificationsRepository
import org.waset.buyer.domain.repository.ProductRepository

class FakeHomeRepository : HomeRepository {
    override fun observeHomeSections(): Flow<List<HomeSection>> =
        MutableStateFlow(WasetSampleData.homeSections).asStateFlow()
}

class FakeProductRepository : ProductRepository {
    override fun observeProduct(productId: Long): Flow<Product?> =
        MutableStateFlow(WasetSampleData.products.firstOrNull { it.id == productId }).asStateFlow()
}

class FakeCartRepository : CartRepository {
    private val cart = MutableStateFlow(WasetSampleData.cartGroups)
    override fun observeCart(): Flow<List<CartSellerGroup>> = cart.asStateFlow()

    override suspend fun updateQuantity(itemId: Long, quantity: Int) {
        cart.value = cart.value.map { group ->
            group.copy(
                items = group.items.map { item ->
                    if (item.id == itemId) item.copy(quantity = quantity.coerceAtLeast(1)) else item
                },
            )
        }
    }

    override suspend fun removeItem(itemId: Long) {
        cart.value = cart.value.map { group ->
            group.copy(items = group.items.filterNot { it.id == itemId })
        }.filter { it.items.isNotEmpty() }
    }
}

class FakeCheckoutRepository : CheckoutRepository {
    override fun observeCheckoutSummary(): Flow<CheckoutSummary> =
        MutableStateFlow(WasetSampleData.checkoutSummary).asStateFlow()
}

class FakeNotificationsRepository : NotificationsRepository {
    private val notifications = MutableStateFlow(WasetSampleData.notifications)
    override fun observeNotifications(): Flow<List<NotificationItem>> = notifications.asStateFlow()

    override suspend fun markRead(id: Long) {
        notifications.value = notifications.value.map { item ->
            if (item.id == id) item.copy(isUnread = false) else item
        }
    }

    override suspend fun markAllRead() {
        notifications.value = notifications.value.map { it.copy(isUnread = false) }
    }
}
