package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.DemoProjectTheme
import com.example.demoproject.presentation.theme.spacing
import com.example.demoproject.util.AppLogger

@Composable
fun DragAndDropExample1Screen() {
    val items = Array(size = 50, init = { it + 1 })
    val list = remember { mutableStateListOf(*items) }

    val lazyListState = rememberLazyListState()
    val dragAndDropListState = rememberDragAndDropListState(lazyListState) { from, to ->
        list.move(from, to)
    }

    LaunchedEffect(dragAndDropListState.currentIndexOfDraggedItem) {
        AppLogger.testHej("Current Index = ${dragAndDropListState.currentIndexOfDraggedItem}")
    }

    LazyColumn(
        state = lazyListState,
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
                    },
                    onDragEnd = {
                        AppLogger.testHej("[onDragEnd]")
                    },
                    onDragCancel = {
                        AppLogger.testHej("[onDragCancel]")
                    }
                )
            }
    ) {
        items(list) { item ->
            SimpleListItem(title = "Item $item")
        }
    }
}

@Composable
private fun SimpleListItem(title: String) {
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