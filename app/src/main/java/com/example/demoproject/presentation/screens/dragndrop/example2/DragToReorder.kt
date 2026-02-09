package com.example.demoproject.presentation.screens.dragndrop.example2

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.consumePositionChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.unit.IntOffset
import com.example.demoproject.util.AppLogger
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/*
Modifier.composed() is used to implement stateful modifiers that have instance-specific state for each modified element,
allowing the same Modifier instance to be safely reused for multiple elements while maintaining an element-specific state.
 */
fun Modifier.dragToReorder(
    onDrag: () -> Unit,
    onStopDrag: () -> Unit
): Modifier = composed {
    val offsetX = remember { Animatable(0f) }
    val offsetY = remember { Animatable(0f) }
    pointerInput(Unit) {
        // Wrap in a coroutine scope to use suspend functions for touch events and animation.
        coroutineScope {
            // Wait for a touch down event.
            val pointerId = awaitPointerEventScope { awaitFirstDown().id } // Vet inte vad denna är till för

            // Interrupt any ongoing animation of other items.
            offsetX.stop()
            offsetY.stop()

            awaitPointerEventScope {
                drag(pointerId) { change ->
                    onDrag()
                    val horizontalDragOffset = offsetX.value + change.positionChange().x
                    launch {
                        offsetX.snapTo(horizontalDragOffset)
                    }
                    val verticalDragOffset = offsetY.value + change.positionChange().y
                    launch {
                        offsetY.snapTo(verticalDragOffset)
                    }
                    // Consume the gesture event, not passed to external
                    if (change.positionChange() != Offset.Zero) {
                        change.consume()
                    }
                }
            }
            launch {
                offsetX.animateTo(0f)
            }
            launch {
                offsetY.animateTo(0f)
                onStopDrag()
            }

            /*
            detectDragGesturesAfterLongPress(
                onDragStart = { offset ->
                    AppLogger.testHej("[onDragStart] offset=$offset")
                },
                onDrag = { change, dragAmount ->
                    AppLogger.testHej("[onDrag] change=$change, dragAmount=$dragAmount")
                }
            )
             */
        }
    }
        .offset {
            // Use the animating offset value here.
            IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt())
        }
}