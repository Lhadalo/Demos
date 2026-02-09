package com.example.demoproject.presentation.screens.dragndrop.example2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.dragndrop.example2.model.Shoe
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun ShoeCard(shoe: Shoe, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = shoe.color,
            contentColor = Color.White
        )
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

@Preview
@Composable
private fun ShoeCardPreview() {
    DemoProjectTheme() {
        ShoeCard(shoe = Shoe.forPreview())
    }
}