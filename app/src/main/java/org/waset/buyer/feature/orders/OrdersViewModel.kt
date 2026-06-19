package org.waset.buyer.feature.orders

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class OrdersUiState(
    val isReadyForApi: Boolean = true,
    val isRefreshing: Boolean = false,
)

class OrdersViewModel : ViewModel() {
    private val state = MutableStateFlow(OrdersUiState())
    val uiState: StateFlow<OrdersUiState> = state.asStateFlow()

    fun refresh() {
        // TODO: GET /api/v1/orders when Sprint 2+ starts order integration.
        state.value = state.value.copy(isRefreshing = false)
    }
}
