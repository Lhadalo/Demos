package com.example.demoproject.presentation.screens.pulltorefresh

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun IndeterminateCircularProgressIndicator(modifier: Modifier = Modifier) {
    CircularProgressIndicator(
        modifier = modifier.size(24.dp)
    )
}

@Composable
fun DeterminateCircularProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    trackColor: Color = Color.Transparent
) {
    CircularProgressIndicator(
        progress = progress,
        trackColor = trackColor,
        modifier = modifier.size(24.dp)
    )
}