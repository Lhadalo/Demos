package com.example.demoproject.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.presentation.navigation.Screen

@Composable
fun MainScreen(onNavigationEvent: (Screen) -> Unit) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
    ) {
        RowItem(
            label = "Components",
            description = "UI components to use",
            onClick = { onNavigationEvent(Screen.Components) }
        )
        RowItem(
            label = "Animations",
            description = "Examples of animations",
            onClick = { onNavigationEvent(Screen.Animations) }
        )
        RowItem(
            label = "Other",
            onClick = { onNavigationEvent(Screen.Other) }
        )
    }
}