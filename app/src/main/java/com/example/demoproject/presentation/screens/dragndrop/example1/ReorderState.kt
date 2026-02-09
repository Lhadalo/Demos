package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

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