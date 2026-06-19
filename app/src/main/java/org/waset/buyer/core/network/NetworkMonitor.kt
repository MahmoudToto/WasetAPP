package org.waset.buyer.core.network

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface NetworkMonitor {
    val isOnline: StateFlow<Boolean>
}

class AndroidNetworkMonitor(
    @Suppress("UNUSED_PARAMETER") context: Context,
) : NetworkMonitor {
    private val online = MutableStateFlow(true)
    override val isOnline: StateFlow<Boolean> = online.asStateFlow()

    // TODO: Wire ConnectivityManager callbacks when network-aware refresh is added.
}
