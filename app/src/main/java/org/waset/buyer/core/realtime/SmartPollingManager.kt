package org.waset.buyer.core.realtime

import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class SmartPollingManager {
    fun startPolling(
        scope: CoroutineScope,
        interval: Duration = 20.seconds,
        block: suspend () -> Unit,
    ): Job = scope.launch {
        while (isActive) {
            block()
            delay(interval)
        }
    }
}
