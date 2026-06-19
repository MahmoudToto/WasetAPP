package org.waset.buyer.feature.cart

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.CartItem
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.CheckoutSummary

data class CartUiState(
    val groups: List<CartSellerGroup> = WasetSampleData.cartGroups,
    val summary: CheckoutSummary = WasetSampleData.checkoutSummary,
    val isRefreshing: Boolean = false,
)

class CartViewModel : ViewModel() {
    private val state = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = state.asStateFlow()

    fun refresh() {
        // TODO: Refresh GET /api/v1/cart on screen open/resume.
        state.value = state.value.copy(isRefreshing = false)
    }

    fun increase(item: CartItem) {
        updateQuantity(item.id, item.quantity + 1)
    }

    fun decrease(item: CartItem) {
        updateQuantity(item.id, item.quantity - 1)
    }

    fun remove(item: CartItem) {
        state.value = state.value.copy(
            groups = state.value.groups.map { group ->
                group.copy(items = group.items.filterNot { it.id == item.id })
            }.filter { it.items.isNotEmpty() },
        )
        // TODO: DELETE /api/v1/cart/items/{id}.
    }

    fun updateCoupon(@Suppress("UNUSED_PARAMETER") sellerId: Long, @Suppress("UNUSED_PARAMETER") coupon: String) {
        // TODO: Persist per-seller coupon state and POST /api/v1/cart/apply-coupon.
    }

    private fun updateQuantity(itemId: Long, quantity: Int) {
        state.value = state.value.copy(
            groups = state.value.groups.map { group ->
                group.copy(
                    items = group.items.map { item ->
                        if (item.id == itemId) item.copy(quantity = quantity.coerceAtLeast(1)) else item
                    },
                )
            },
        )
        // TODO: PATCH /api/v1/cart/items/{id}.
    }
}
