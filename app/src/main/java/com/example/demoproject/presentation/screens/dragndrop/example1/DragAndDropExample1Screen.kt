package com.example.demoproject.presentation.screens.dragndrop.example1

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.DemoProjectTheme
import com.example.demoproject.presentation.theme.spacing
import com.example.demoproject.util.AppLogger

data class Fruit(
    val id: Int,
    val name: String,
    val emoji: String
) {
    companion object {
        fun samples(): Array<Fruit> {
            return arrayOf(
                Fruit(
                    id = 0,
                    name = "Apple",
                    emoji = "\uD83C\uDF4E"
                ),
                Fruit(
                    id = 1,
                    name = "Banana",
                    emoji = "\uD83C\uDF4C"
                ),
                Fruit(
                    id = 2,
                    name = "Cherry",
                    emoji = "\uD83C\uDF52"
                ),
                Fruit(
                    id = 3,
                    name = "Kiwi",
                    emoji = "\uD83E\uDD5D"
                ),
                Fruit(
                    id = 4,
                    name = "Strawberry",
                    emoji = "\uD83C\uDF53"
                ),
                Fruit(
                    id = 5,
                    name = "Ananas",
                    emoji = "\uD83C\uDF4D"
                ),
            )
        }
    }
}

@Composable
fun DragAndDropExample1Screen() {
    val fruits = remember { mutableStateListOf(*Fruit.samples()) }
    val listState = rememberLazyListState()
    val reorderState = rememberReorderState(
        items = fruits,
        keySelector = { it.id },
        listState = listState,
        onMove = { from, to ->
            AppLogger.testHej("[onMove] from=$from to=$to")
            fruits.add(to, fruits.removeAt(from))
        }
    )

    LazyColumn(
        state = reorderState.listState,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Need to use the items count since the index is cached otherwise
        items(fruits, key = { it.id }) { fruit ->
            val isDragged = reorderState.draggedItemId == fruit.id

            SimpleFruitItem(
                fruit = fruit,
                state = reorderState,
                modifier = Modifier
                    .fillMaxWidth()
                    .animateItem(
                        placementSpec = if (isDragged) null else spring(
                            stiffness = Spring.StiffnessMediumLow,
                            visibilityThreshold = IntOffset.VisibilityThreshold
                        )
                    )
                    .zIndex(if (isDragged) 1f else 0f)
                    .graphicsLayer {
                        translationY = if (isDragged) reorderState.draggedOffset else 0f
                    }
            )
        }
    }
}

@Composable
private fun SimpleFruitItem(
    fruit: Fruit,
    state: ReorderState<Fruit>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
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
            Text(text = fruit.emoji, style = MaterialTheme.typography.headlineMedium)
            Text(text = fruit.name, style = MaterialTheme.typography.titleMedium)
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.outline_drag_handle_24),
                contentDescription = "Drag Handle",
                modifier = Modifier.reorderable(state = state, id = fruit.id)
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