package com.example.demoproject.presentation.screens.shadow

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset

class ShadowConfig(
    enabled: Boolean = false,
    innerShadow: Boolean = false,
    radius: Float,
    spread: Float,
    offset: Offset,
    alpha: Float
) {
    var isShadowEnabled: Boolean by mutableStateOf(enabled)
    var innerShadow: Boolean by mutableStateOf(innerShadow)
    var currentRadius: Float by mutableFloatStateOf(radius)
    var currentSpread: Float by mutableFloatStateOf(spread)
    var currentOffsetX: Float by mutableFloatStateOf(offset.x)
    var currentOffsetY: Float by mutableFloatStateOf(offset.y)
    var currentAlpha: Float by mutableFloatStateOf(alpha)

    @Composable
    fun animateCurrentRadius(isPressed: Boolean, resting: Float = 0f): Float {
        val currentRadius by animateFloatAsState(if (isPressed) currentRadius else resting)
        return currentRadius
    }

    @Composable
    fun animateCurrentSpread(isPressed: Boolean, resting: Float = 0f): Float {
        val currentSpread by animateFloatAsState(if (isPressed) currentSpread else resting)
        return currentSpread
    }

    @Composable
    fun animateCurrentOffsetX(isPressed: Boolean, resting: Float = 0f): Float {
        val currentOffsetX by animateFloatAsState(if (isPressed) currentOffsetX else resting)
        return currentOffsetX
    }

    @Composable
    fun animateCurrentOffsetY(isPressed: Boolean, resting: Float = 0f): Float {
        val currentOffsetY by animateFloatAsState(if (isPressed) currentOffsetY else resting)
        return currentOffsetY
    }

    @Composable
    fun animateCurrentAlpha(isPressed: Boolean, resting: Float = 0f): Float {
        val currentAlpha by animateFloatAsState(if (isPressed) currentAlpha else resting)
        return currentAlpha
    }
}