package com.example.demoproject.presentation.screens.neumorphism

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun NeumorphismScreen() {
    NeumorphismScreenContent()
}

@Composable
private fun NeumorphismScreenContent() {
    val background = Color(0xFFF6F5F0)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(16.dp)
    ) {
        NeumorphismButton(
            text = "Click me",
            onClick = {},
            baseColor = background,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFF)
@Composable
private fun NeumorphismScreenPreview() {
    DemoProjectTheme {
        NeumorphismScreenContent()
    }
}