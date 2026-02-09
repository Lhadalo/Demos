package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput

fun <T> Modifier.reorderable(
    state: ReorderState<T>,
    id: Any
): Modifier = pointerInput(id) { // Re-initialize if the ID changes to keep state synced
    detectDragGestures(
        onDragStart = {
            // Tell the state which item we've picked up using its unique ID
            state.onDragStart(id)
        },
        onDragEnd = {
            // Reset draggedItemId and offset when the finger is released
            state.onDragEnd()
        },
        onDragCancel = {
            state.onDragEnd()
        },
        onDrag = { change, dragAmount ->
            // Mark the event as handled so parents (like a ScrollableColumn) don't react
            change.consume()

            // Accumulate the vertical movement.
            state.draggedOffset += dragAmount.y

            // We ask the state for the live index of our id.
            // If the item swapped positions in the previous frame, this index will be up-to-date.
            val currentIndex = state.draggedIndex ?: return@detectDragGestures
            val layoutInfo = state.listState.layoutInfo

            // Find the physical layout properties (position, size) of our moving item
            val draggedItem = layoutInfo.visibleItemsInfo.find { it.index == currentIndex }
                ?: return@detectDragGestures

            // Calculate center:
            val currentCenter =
                draggedItem.offset + (draggedItem.size / 2) + state.draggedOffset

            // Hit detection:
            // Loop through visible items to see if our 'center' point is overlapping
            // the bounds of any item that isn't the one we are currently holding.
            val targetItem = layoutInfo.visibleItemsInfo.find { item ->
                currentCenter.toInt() in item.offset..(item.offset + item.size) &&
                        item.index != currentIndex // isn't the one we are holding
            }

            if (targetItem != null) {
                // Offset compensation:
                // When we swap, the 'draggedItem.offset' will instantly jump to the target's position.
                // We calculate the difference (delta) so we can adjust our draggedOffset.
                // This 'fakes' continuity so the item stays glued under your finger.
                val delta = (draggedItem.offset - targetItem.offset).toFloat()

                // Trigger the move callback to update the underlying data source
                state.onMove(currentIndex, targetItem.index)

                // Apply the compensation delta to the accumulated drag
                state.updateDrag(delta)
            }
        }
    )
}

class ReorderState<T>(
    private val items: List<T>,
    private val keySelector: (T) -> Any, // For finding the id/key of the item
    val onMove: (from: Int, to: Int) -> Unit,
    val listState: LazyListState
) {
    var draggedItemId by mutableStateOf<Any?>(null)
    var draggedOffset by mutableFloatStateOf(0f)

    // Helper to find where our item is currently located
    val draggedIndex: Int?
        get() = draggedItemId?.let { id ->
            items.indexOfFirst { keySelector(it) == id }
                .takeIf { it != -1 }
        }

    fun onDragStart(id: Any) {
        draggedItemId = id
    }

    fun onDragEnd() {
        draggedItemId = null
        draggedOffset = 0f
    }

    fun updateDrag(offsetDelta: Float) {
        draggedOffset += offsetDelta
    }
}

@Composable
fun <T> rememberReorderState(
    items: List<T>,
    keySelector: (T) -> Any,
    listState: LazyListState,
    onMove: (from: Int, to: Int) -> Unit
): ReorderState<T> {
    return remember {
        ReorderState(
            items,
            keySelector,
            onMove,
            listState
        )
    }
}