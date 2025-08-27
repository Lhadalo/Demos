package com.example.demoproject.presentation.screens.sharedtransition.example1.utils

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring.DampingRatioLowBouncy
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun AnimatedImageWrapper(
    modifier: Modifier = Modifier,
    child: @Composable () -> Unit
) {
    val animationDuration = 500
    val rotation = remember { Animatable(20f) }
    val offset = remember { Animatable(0f) }
    val hasAnimated = rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        if (!hasAnimated.value) {
            launch {
                rotation.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = animationDuration)
                )
            }

            launch {
                offset.animateTo(
                    targetValue = 60f,
                    animationSpec = tween(
                        durationMillis = animationDuration / 2,
                        easing = FastOutSlowInEasing
                    )
                )
                offset.animateTo(
                    targetValue = 0f,
                    animationSpec = spring(
                        dampingRatio = DampingRatioLowBouncy,
                        stiffness = 200f
                    )
                )
            }
        }
        hasAnimated.value = true
    }

    val density = LocalDensity.current
    Box(
        modifier = modifier
            .offset {
                with(density) {
                    IntOffset(
                        x = offset.value.dp.roundToPx(),
                        y = 0
                    )
                }
            }
            .graphicsLayer { this.rotationZ = rotation.value }
    ) {
        Box(
            modifier = Modifier
                .wrapContentSize()
                .rotate(rotation.value)
        ) {
            child()
        }
    }
}