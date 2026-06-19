package org.waset.buyer.domain.usecase

class RefreshHomeUseCase {
    suspend operator fun invoke() {
        // TODO: Trigger GET /api/v1/homepage when backend integration starts.
    }
}

class RefreshCartUseCase {
    suspend operator fun invoke() {
        // TODO: Trigger GET /api/v1/cart or GET /api/v1/guest/cart on screen open/resume.
    }
}

class RefreshNotificationCountUseCase {
    suspend operator fun invoke() {
        // TODO: Trigger notification count refresh when app enters foreground.
    }
}
