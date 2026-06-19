package org.waset.buyer.core.realtime

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class RealtimeManager {
    private val events = MutableSharedFlow<RealtimeEvent>(extraBufferCapacity = 16)
    val realtimeEvents: SharedFlow<RealtimeEvent> = events.asSharedFlow()

    suspend fun emitPlaceholder(event: RealtimeEvent) {
        events.emit(event)
    }

    fun connect() {
        // TODO: Replace with WebSocket/SSE if the backend exposes realtime transport.
    }

    fun disconnect() {
        // TODO: Stop realtime transport when no visible screen needs it.
    }
}
