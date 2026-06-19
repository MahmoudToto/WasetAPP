package org.waset.buyer.feature.checkout

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.Address
import org.waset.buyer.domain.model.CartSellerGroup
import org.waset.buyer.domain.model.CheckoutSummary
import org.waset.buyer.domain.model.PaymentMethod

data class CheckoutUiState(
    val address: Address = WasetSampleData.address,
    val paymentMethods: List<PaymentMethod> = WasetSampleData.paymentMethods,
    val selectedPaymentMethod: PaymentMethod = PaymentMethod.Cash,
    val groups: List<CartSellerGroup> = WasetSampleData.cartGroups,
    val summary: CheckoutSummary = WasetSampleData.checkoutSummary,
    val isSubmitting: Boolean = false,
)

class CheckoutViewModel : ViewModel() {
    private val state = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = state.asStateFlow()

    fun selectPaymentMethod(method: PaymentMethod) {
        state.value = state.value.copy(selectedPaymentMethod = method)
    }

    fun confirmOrder() {
        // TODO: POST /api/v1/checkout.
        state.value = state.value.copy(isSubmitting = false)
    }
}
