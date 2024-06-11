package com.example.demoproject

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.sharedtransition.model.Recipe
import com.example.demoproject.sharedtransition.model.exampleRecipes
import com.example.demoproject.ui.theme.white

@Composable
fun DemoScreen() {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(white)
    ) {
        items(exampleRecipes) { recipe ->
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ListItem(item = recipe)
            }
        }
    }
}

@Composable
fun ListItem(item: Recipe) {
    Card {
        Row(verticalAlignment = Alignment.Bottom) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(item.title, style = MaterialTheme.typography.titleLarge)
                Text(item.description, style = MaterialTheme.typography.bodyLarge)
            }
            Image(
                painter = painterResource(id = item.image),
                contentDescription = item.title,
                modifier = Modifier.size(150.dp)
            )
        }
    }
}

@Preview
@Composable
private fun ListItemPreview() {
    ListItem(item = exampleRecipes.first())
}

@Preview
@Composable
private fun DemoScreenPreview() {
    DemoScreen()
}