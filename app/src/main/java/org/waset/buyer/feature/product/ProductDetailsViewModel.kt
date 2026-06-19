package org.waset.buyer.feature.product

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.Product

data class ProductDetailsUiState(
    val product: Product? = null,
    val quantity: Int = 1,
    val relatedProducts: List<Product> = WasetSampleData.products,
    val isAdding: Boolean = false,
)

class ProductDetailsViewModel : ViewModel() {
    private val state = MutableStateFlow(ProductDetailsUiState(product = WasetSampleData.products.first()))
    val uiState: StateFlow<ProductDetailsUiState> = state.asStateFlow()

    fun selectProduct(productId: Long) {
        state.value = state.value.copy(
            product = WasetSampleData.products.firstOrNull { it.id == productId } ?: WasetSampleData.products.first(),
        )
    }

    fun increaseQuantity() {
        state.value = state.value.copy(quantity = state.value.quantity + 1)
    }

    fun decreaseQuantity() {
        state.value = state.value.copy(quantity = (state.value.quantity - 1).coerceAtLeast(1))
    }

    fun addToCart() {
        state.value = state.value.copy(isAdding = true)
        // TODO: POST /api/v1/cart/items and refresh cart badge.
        state.value = state.value.copy(isAdding = false)
    }
}
