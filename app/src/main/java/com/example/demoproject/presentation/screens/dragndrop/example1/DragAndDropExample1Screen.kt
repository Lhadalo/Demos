package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.DemoProjectTheme
import com.example.demoproject.presentation.theme.spacing
import com.example.demoproject.util.AppLogger
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@Composable
fun DragAndDropExample1Screen() {
    val items = Array(size = 50, init = { it + 1 })
    val list = remember { mutableStateListOf(*items) }

    val coroutineScope = rememberCoroutineScope()
    var overscrollJob by remember { mutableStateOf<Job?>(null) }
    val lazyListState = rememberLazyListState()
    val dragAndDropListState = rememberDragAndDropListState(lazyListState) { from, to ->
        list.move(from, to)
    }

    LaunchedEffect(dragAndDropListState.currentIndexOfDraggedItem) {
        AppLogger.testHej("Current Index = ${dragAndDropListState.currentIndexOfDraggedItem}")
    }

    LazyColumn(
        state = dragAndDropListState.lazyListState,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGesturesAfterLongPress(
                    onDragStart = { offset ->
                        AppLogger.testHej("[onDragStart] offset=$offset")
                        dragAndDropListState.onDragStart(offset)
                    },
                    onDrag = { change, dragAmount ->
                        AppLogger.testHej("[onDrag]: change=$change, dragAmount=$dragAmount")
                        change.consume()
                        dragAndDropListState.onDrag(dragAmount)

                        if (overscrollJob?.isActive == true) return@detectDragGesturesAfterLongPress

                        dragAndDropListState
                            .checkOverscroll()
                            .takeIf { it != 0f }
                            ?.let {
                                overscrollJob = coroutineScope.launch {
                                    dragAndDropListState.lazyListState.scrollBy(it)
                                }
                            } ?: run { overscrollJob?.cancel() }
                    },
                    onDragEnd = {
                        AppLogger.testHej("[onDragEnd]")
                        dragAndDropListState.onDragInterrupted()
                    },
                    onDragCancel = {
                        AppLogger.testHej("[onDragCancel]")
                        dragAndDropListState.onDragInterrupted()
                    }
                )
            }
    ) {
        itemsIndexed(list) { index, item ->
            SimpleListItem(
                title = "Item $item",
                modifier = Modifier

                    .composed {
                        val offsetOrNull =
                            dragAndDropListState.elementDisplacement.takeIf {
                                index == dragAndDropListState.currentIndexOfDraggedItem
                            }
                        Modifier.graphicsLayer {
                            translationY = offsetOrNull ?: 0f
                        }
                    }
            )
        }
    }
}

@Composable
private fun SimpleListItem(title: String, modifier: Modifier = Modifier) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = MaterialTheme.spacing.default,
                    vertical = MaterialTheme.spacing.mediumLarge
                )
        ) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.outline_drag_handle_24),
                contentDescription = "Drag Handle"
            )
        }
    }
}

@Preview
@Composable
private fun DragAndDropExample1ScreenPreview() {
    DemoProjectTheme() {
        DragAndDropExample1Screen()
    }
}