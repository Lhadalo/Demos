package com.example.demoproject.presentation.theme

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.valentinilk.shimmer.shimmer

private const val BOUNDS_ANIMATION_DURATION_MILLIS = 400
private const val OFFSET_ANIMATION_DURATION_MILLIS = 600

val albumBoundsTransform = { a: Rect, b: Rect ->
    tween<Rect>(
        durationMillis = BOUNDS_ANIMATION_DURATION_MILLIS
    )
}

fun Modifier.animateOffsetWithFade(
    startAnimation: Boolean = true,
    offset: Dp = 32.dp,
    delayMillis: Int = 0,
    durationMillis: Int = OFFSET_ANIMATION_DURATION_MILLIS
) = composed {
    val isPreview = LocalInspectionMode.current
    if (isPreview) {
        return@composed this
    }

    val (isOffset, setIsOffset) = remember { mutableStateOf(true) }
    LaunchedEffect(startAnimation) {
        if (startAnimation) {
            setIsOffset(false)
        }
    }

    val animatedOffset = animateDpAsState(
        targetValue = if (isOffset) offset else 0.dp,
        animationSpec = tween(
            delayMillis = delayMillis,
            durationMillis = durationMillis
        )
    )

    val animatedAlpha = animateFloatAsState(
        targetValue = if (isOffset) 0f else 1f,
        animationSpec = tween(
            delayMillis = delayMillis,
            durationMillis = durationMillis
        )
    )

    this
        .offset {
            IntOffset(x = 0, y = animatedOffset.value.roundToPx())
        }
        .graphicsLayer {
            this.alpha = animatedAlpha.value
        }
}

@Composable
fun Modifier.shimmerable(
    enabled: Boolean,
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
    shape: Shape = MaterialTheme.shapes.medium
): Modifier {
    if (!enabled) {
        return this
    }

    return this
        .shimmer()
        .background(color, shape)
        .drawWithContent { }
}

