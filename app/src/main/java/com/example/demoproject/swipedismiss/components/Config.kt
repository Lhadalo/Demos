package com.example.demoproject.swipedismiss.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

class DefaultConfig(
    val backgroundColor: Color = Color.LightGray,
    val iconTint: Color = Color.Black,
    val animateIcons: Boolean = true,
    val iconAnimationSpec: AnimationSpec<Float> = tween()
)

class SwipeConfig private constructor(
    val iconVector: ImageVector?,
    @DrawableRes val iconRes: Int?,
    val backgroundColor: Color?,
    val iconTint: Color?,
    val removeItem: Boolean,
    val onAction: () -> Unit
) {
    constructor(
        iconVector: ImageVector,
        backgroundColor: Color? = null,
        iconTint: Color? = null,
        removeItem: Boolean = true,
        onAction: () -> Unit = {}
    ) : this(iconVector, null, backgroundColor, iconTint, removeItem, onAction)

    constructor(
        @DrawableRes iconRes: Int,
        backgroundColor: Color? = null,
        iconTint: Color? = null,
        removeItem: Boolean = true,
        onAction: () -> Unit = {}
    ) : this(null, iconRes, backgroundColor, iconTint, removeItem, onAction)
}