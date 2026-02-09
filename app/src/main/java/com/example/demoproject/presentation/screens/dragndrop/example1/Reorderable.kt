package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput

/**
 * TODO: There is still an issue that the index becomes wrong sometimes.
 * The wrong item is moved. Have a look at this.
 */

fun <T> Modifier.reorderable(
    reorderState: ReorderState<T>,
    id: Any
): Modifier = pointerInput(Unit) {
    detectDragGesturesAfterLongPress(
        onDragStart = {
            reorderState.onDragStart(id)
        },
        onDragEnd = {
            reorderState.onDragEnd()
        },
        onDragCancel = {
            reorderState.onDragEnd()
        },
        onDrag = { change, dragAmount ->
            change.consume()
            reorderState.draggedOffset += dragAmount.y

            val currentIndex = reorderState.draggedIndex ?: return@detectDragGesturesAfterLongPress
            val layoutInfo = reorderState.listState.layoutInfo

            val draggedItem = layoutInfo.visibleItemsInfo.find { it.index == currentIndex }
                ?: return@detectDragGesturesAfterLongPress

            val currentCenter =
                draggedItem.offset + (draggedItem.size / 2) + reorderState.draggedOffset

            val targetItem = layoutInfo.visibleItemsInfo.find { item ->
                currentCenter.toInt() in item.offset..(item.offset + item.size) &&
                        item.index != currentIndex
            }

            if (targetItem != null) {
                val delta = (draggedItem.offset - targetItem.offset).toFloat()
                // The list moves, but our 'draggedItemId' remains the same!
                reorderState.onMove(currentIndex, targetItem.index)
                reorderState.updateDrag(delta)
            }
        }
    )
}
