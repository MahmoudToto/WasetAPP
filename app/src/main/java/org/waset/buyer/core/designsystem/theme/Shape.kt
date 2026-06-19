package org.waset.buyer.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object WasetCornerRadius {
    val xs = 8.dp
    val sm = 12.dp
    val md = 16.dp
    val lg = 20.dp
    val xl = 24.dp
}

val WasetShapes = Shapes(
    extraSmall = RoundedCornerShape(WasetCornerRadius.xs),
    small = RoundedCornerShape(WasetCornerRadius.sm),
    medium = RoundedCornerShape(WasetCornerRadius.md),
    large = RoundedCornerShape(WasetCornerRadius.lg),
    extraLarge = RoundedCornerShape(WasetCornerRadius.xl),
)
