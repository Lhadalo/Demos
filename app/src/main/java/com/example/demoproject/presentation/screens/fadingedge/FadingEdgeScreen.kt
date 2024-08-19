package com.example.demoproject.presentation.screens.fadingedge

import android.widget.Toast
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.spacing

@Composable
fun FadingEdgeScreen() {
    val context = LocalContext.current
    val state = rememberLazyListState()
    Column(verticalArrangement = Arrangement.Center) {
        LazyColumn(
            state = state,
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small),
            contentPadding = PaddingValues(MaterialTheme.spacing.default),
            modifier = Modifier
                .fillMaxWidth()
                .topFadingEdge(
                    color = MaterialTheme.colorScheme.background,
                    width = 64.dp,
                    spec = tween(500),
                    isVisible = state.canScrollBackward
                )
                .bottomFadingEdge(
                    color = MaterialTheme.colorScheme.background,
                    width = 72.dp,
                    spec = tween(500),
                    isVisible = state.canScrollForward
                )
        ) {
            items(40) { index ->
                Chip(
                    text = "Item $index",
                    onClick = {
                        Toast.makeText(context, "Was clicked!", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}

@Composable
fun Chip(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        modifier = Modifier
            .clip(RoundedCornerShape(MaterialTheme.spacing.small))
            .border(1.5.dp, Color.Black, RoundedCornerShape(MaterialTheme.spacing.small))
            .padding(6.dp)
    )
}