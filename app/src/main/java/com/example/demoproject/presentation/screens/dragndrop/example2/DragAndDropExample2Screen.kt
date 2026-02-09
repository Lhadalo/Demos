package com.example.demoproject.presentation.screens.dragndrop.example2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.dragndrop.example2.model.Shoe
import com.example.demoproject.presentation.screens.dragndrop.example2.model.SlideState
import com.example.demoproject.presentation.screens.dragndrop.example2.model.allShoes

@Composable
fun DragAndDropExample2Screen() {
    val shoes = remember { mutableStateListOf(*allShoes) }
    val lazyListState = rememberLazyListState()

    val slideStates = remember {
        mutableStateMapOf<Shoe, SlideState>()
            .apply {
                allShoes.associateWith { shoe ->
                    SlideState.NONE
                }.also {
                    putAll(it)
                }
            }
    }


    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = lazyListState,
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            items(items = shoes, key = { it.id }) { shoe ->
                val slideState = slideStates[shoe] ?: SlideState.NONE
                ShoeCard(
                    shoe = shoe,
                    slideState = slideState,
                    updateSlidedState = { shoe, slideState ->
                        slideStates[shoe] = slideState
                    },
                    updateItemPosition = { currentIndex, destinationIndex ->
                        val currentShoe = shoes[currentIndex]
                        shoes.removeAt(currentIndex)
                        shoes.add(destinationIndex, currentShoe)
                        slideStates.apply {
                            shoes.associate { shoesArticle ->
                                shoesArticle to SlideState.NONE
                            }.also {
                                putAll(it)
                            }
                        }
                    },
                    modifier = Modifier

                        .padding(top = 16.dp)
                )
            }
        }

        Button(onClick = { shoes.shuffle() }) {
            Text(text = "Shuffle")
        }
    }
}