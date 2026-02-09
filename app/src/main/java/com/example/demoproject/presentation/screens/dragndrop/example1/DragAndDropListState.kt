package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.foundation.lazy.LazyListItemInfo
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset

class DragAndDropListState(
    val lazyListState: LazyListState,
    private val onMove: (from: Int, to: Int) -> Unit
) {
    private var initialDraggingItem by mutableStateOf<LazyListItemInfo?>(null)
    var currentIndexOfDraggedItem by mutableStateOf<Int?>(null)

    // Getting the offset to the last item
    private val LazyListItemInfo.offsetEnd: Int
        get() = this.offset + this.size

    // For determining which element we are dragging based on visible items
    fun onDragStart(offset: Offset) {
        lazyListState.layoutInfo.visibleItemsInfo
            .firstOrNull { item -> offset.y.toInt() in item.offset..item.offsetEnd }
            ?.also {
                initialDraggingItem = it
                currentIndexOfDraggedItem = it.index
            }
    }

    // Keeping track of distance of current item
    private var draggingDistance by mutableFloatStateOf(0f)

    // The initial offset of the current item
    private val initialOffsets: Pair<Int, Int>?
        get() = initialDraggingItem?.let { Pair(it.offset, it.offsetEnd) }

    // Getting the current item based on index
    private fun LazyListState.getVisibleItemInfo(itemIndex: Int): LazyListItemInfo? {
        return this.layoutInfo.visibleItemsInfo.getOrNull(itemIndex - this.firstVisibleItemIndex)
    }

    private val currentDraggingItem: LazyListItemInfo?
        get() = currentIndexOfDraggedItem?.let { index ->
            lazyListState.getVisibleItemInfo(index)
        }

    // Setting the distance the current item is dragged based on offset
    fun onDrag(offset: Offset) {
        draggingDistance += offset.y

        initialOffsets?.let { (top, bottom) ->
            val startOffset = top.toFloat() + draggingDistance
            val endOffset = bottom.toFloat() + draggingDistance

            currentDraggingItem?.let { current ->
                lazyListState.layoutInfo.visibleItemsInfo
                    .filterNot { itemInfo ->
                        itemInfo.offsetEnd < startOffset
                                || itemInfo.offset > endOffset
                                || current.index == itemInfo.index
                    }
                    .firstOrNull { itemInfo ->
                        val delta = startOffset - current.offset
                        when {
                            delta < 0 -> itemInfo.offset > startOffset
                            else -> itemInfo.offsetEnd < endOffset
                        }
                    }
            }?.also { nextItemInfo -> // Is the item info based on drag direction (?)
                currentIndexOfDraggedItem?.let { currentIndex ->
                    onMove(currentIndex, nextItemInfo.index)
                }
                currentIndexOfDraggedItem = nextItemInfo.index
            }
        }
    }

}

@Composable
fun rememberDragAndDropListState(
    lazyListState: LazyListState,
    onMove: (Int, Int) -> Unit
): DragAndDropListState {
    return remember {
        DragAndDropListState(lazyListState, onMove)
    }
}

fun <T> MutableList<T>.move(from: Int, to: Int) {
    if (from == to) return
    val element = this.removeAt(from)
    this.add(to, element)
}

