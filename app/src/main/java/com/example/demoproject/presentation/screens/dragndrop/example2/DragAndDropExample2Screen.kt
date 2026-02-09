package com.example.demoproject.presentation.screens.dragndrop.example2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.dragndrop.example2.model.allShoes

@Composable
fun DragAndDropExample2Screen() {
    val shoes = remember { mutableStateListOf(*allShoes) }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            items(items = shoes, key = { it.id }) { shoe ->
                ShoeCard(
                    shoe = shoe,
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .animateItem()
                )
            }
        }

        Button(onClick = { shoes.shuffle() }) {
            Text(text = "Shuffle")
        }
    }
}