package com.example.demoproject.presentation.screens.dragndrop.example2

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.demoproject.presentation.screens.dragndrop.example2.model.Shoe
import com.example.demoproject.presentation.screens.dragndrop.example2.model.SlideState

@Composable
fun ShoeCard(
    shoe: Shoe,
    slideState: SlideState,
    updateSlidedState: (shoesArticle: Shoe, slideState: SlideState) -> Unit,
    updateItemPosition: (currentIndex: Int, destinationIndex: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDragged = remember { mutableStateOf(false) }
    val zIndex = if (isDragged.value) 1.0f else 0.0f
    val rotation = if (isDragged.value) -5.0f else 0.0f
    val elevation = if (isDragged.value) 8.dp else 0.dp

    val currentIndex = remember { mutableStateOf(0) }
    val destinationIndex = remember { mutableStateOf(0) }
    val isPlaced = remember { mutableStateOf(false) }
    LaunchedEffect(isPlaced.value) {
        if (isPlaced.value) {
            if (currentIndex.value != destinationIndex.value) {
                updateItemPosition(currentIndex.value, destinationIndex.value)
            }
            isPlaced.value = false
        }
    }

    val itemHeight = 100 // TODO behöver

    val verticalTranslation by animateIntAsState(
        targetValue = when (slideState) {
            SlideState.UP -> -itemHeight
            SlideState.DOWN -> itemHeight
            else -> 0
        },
    )

    Card(
        colors = CardDefaults.cardColors(
            containerColor = shoe.color,
            contentColor = Color.White
        ),
        modifier = modifier
            .fillMaxWidth()
            .dragToReorder(
                onDrag = { isDragged.value = true },
                onStopDrag = { isDragged.value = false }
            )
            .offset { IntOffset(0, verticalTranslation) }
            .zIndex(zIndex)
            .rotate(rotation)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = shoe.title, style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "$ ${shoe.price}")
                Text(text = "|")
                Text(text = shoe.width)

            }
        }
    }
}

//@Preview
//@Composable
//private fun ShoeCardPreview() {
//    DemoProjectTheme() {
//        ShoeCard(shoe = Shoe.forPreview(), slideState = )
//    }
//}