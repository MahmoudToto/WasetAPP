package org.waset.buyer.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.waset.buyer.CartBadgeState
import org.waset.buyer.WasetAppGraph
import org.waset.buyer.core.result.AppResult
import org.waset.buyer.core.storage.GuestTokenManager
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.HomeSection
import org.waset.buyer.domain.model.Product
import org.waset.buyer.domain.repository.GuestCartRepository
import org.waset.buyer.domain.repository.HomeRepository

data class HomeUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val errorMessage: String? = null,
    val searchQuery: String = "",
    val unreadNotifications: Int = 0,
    val sections: List<HomeSection> = emptyList(),
    val addingProductIds: Set<Long> = emptySet(),
    val snackbarMessage: HomeSnackbarMessage? = null,
) {
    val isEmpty: Boolean = !isLoading && errorMessage == null && sections.isEmpty()
}

enum class HomeSnackbarMessage {
    AddedToCart,
    AddToCartFailed,
    CartBadgeRefreshFailed,
}

class HomeViewModel(
    private val homeRepository: HomeRepository = WasetAppGraph.homeRepository,
    private val guestCartRepository: GuestCartRepository = WasetAppGraph.guestCartRepository,
    private val guestTokenManager: GuestTokenManager = WasetAppGraph.guestTokenManager,
    private val cartBadgeState: CartBadgeState = WasetAppGraph.cartBadgeState,
) : ViewModel() {
    private val state = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = state.asStateFlow()
    private var homepageJob: Job? = null

    init {
        loadHomepage(isInitialLoad = true)
        viewModelScope.launch { refreshGuestCartCount() }
    }

    fun onSearchChanged(query: String) {
        state.value = state.value.copy(searchQuery = query)
    }

    fun refresh() {
        loadHomepage(isInitialLoad = false)
    }

    fun retry() {
        loadHomepage(isInitialLoad = true)
    }

    fun addToCart(product: Product) {
        if (product.id in state.value.addingProductIds) return

        viewModelScope.launch {
            setProductAdding(product.id, isAdding = true)
            val guestToken = guestTokenManager.currentGuestToken()
            when (guestCartRepository.addGuestItem(product = product, quantity = 1, guestToken = guestToken)) {
                is AppResult.Success -> {
                    refreshGuestCartCount()
                    state.value = state.value.copy(snackbarMessage = HomeSnackbarMessage.AddedToCart)
                }
                is AppResult.Error -> {
                    state.value = state.value.copy(snackbarMessage = HomeSnackbarMessage.AddToCartFailed)
                }
                AppResult.Empty,
                AppResult.Loading,
                -> Unit
            }
            setProductAdding(product.id, isAdding = false)
        }
    }

    fun consumeSnackbar() {
        state.value = state.value.copy(snackbarMessage = null)
    }

    private fun loadHomepage(isInitialLoad: Boolean) {
        homepageJob?.cancel()
        homepageJob = viewModelScope.launch {
            state.value = state.value.copy(
                isLoading = isInitialLoad,
                isRefreshing = !isInitialLoad,
                errorMessage = null,
            )
            when (val result = homeRepository.getHomepage()) {
                is AppResult.Success -> state.value = state.value.copy(
                    isLoading = false,
                    isRefreshing = false,
                    sections = result.data,
                    errorMessage = null,
                )
                is AppResult.Error -> state.value = state.value.copy(
                    isLoading = false,
                    isRefreshing = false,
                    errorMessage = result.message,
                )
                AppResult.Empty -> state.value = state.value.copy(
                    isLoading = false,
                    isRefreshing = false,
                    sections = emptyList(),
                    errorMessage = null,
                )
                AppResult.Loading -> state.value = state.value.copy(isLoading = true)
            }
        }
    }

    private suspend fun refreshGuestCartCount(showWarning: Boolean = false) {
        val guestToken = guestTokenManager.currentGuestToken()
        if (guestToken.isNullOrBlank()) {
            cartBadgeState.setCount(0)
            return
        }

        when (val result = guestCartRepository.getGuestCart(guestToken = guestToken, regionId = null)) {
            is AppResult.Success -> cartBadgeState.setCount(result.data.totalQuantity())
            is AppResult.Error -> if (showWarning) {
                state.value = state.value.copy(snackbarMessage = HomeSnackbarMessage.CartBadgeRefreshFailed)
            }
            AppResult.Empty -> cartBadgeState.setCount(0)
            AppResult.Loading -> Unit
        }
    }

    private fun setProductAdding(productId: Long, isAdding: Boolean) {
        state.value = state.value.copy(
            addingProductIds = if (isAdding) {
                state.value.addingProductIds + productId
            } else {
                state.value.addingProductIds - productId
            },
        )
    }

    private fun List<CartSellerGroup>.totalQuantity(): Int =
        sumOf { group -> group.items.sumOf { item -> item.quantity } }
}
