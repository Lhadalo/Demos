package com.example.demoproject.presentation.screens.look_ahead_scope

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.presentation.navigation.Screen

@Composable
fun LookAheadScreen(onNavigationEvent: (Screen) -> Unit) {
    Column {
        RowItem(
            label = "Boxes position animation",
            description = "Animate position based on look ahead position value.",
            onClick = { onNavigationEvent(Screen.BoxPositionAnim) }
        )
        RowItem(
            label = "Boxes position and size animation",
            description = "Animate position and size based on look ahead position and measurement value.",
            onClick = { onNavigationEvent(Screen.BoxPositionSizeAnim) }
        )
        RowItem(
            label = "Container transform animation",
            description = "Example of a container animating between two states.",
            onClick = { onNavigationEvent(Screen.ContainerTransform) }
        )
    }
}