package com.example.demoproject.presentation.screens.swipedismiss.components

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp

@Immutable
data class DefaultConfig(
    val backgroundColor: Color = Color.LightGray,
    val iconTint: Color,
    val animateIcons: Boolean = true,
    val iconAnimationSpec: AnimationSpec<Float> = tween(),
    val triggerThreshold: Dp? = null
)

@Immutable
data class SwipeConfig(
    val iconVector: ImageVector? = null,
    val enabled: Boolean = true,
    val backgroundColor: Color = Color.Transparent,
    val iconTint: Color = Color.Transparent,
    val removeItem: Boolean = true,
    val onAction: () -> Unit = {}
) {
    companion object {
        val Default: SwipeConfig = SwipeConfig(enabled = false)
    }
}