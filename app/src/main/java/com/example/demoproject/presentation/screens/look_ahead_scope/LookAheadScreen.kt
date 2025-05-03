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
            onClick = { onNavigationEvent(Screen.BoxPositionAnim) }
        )
        RowItem(
            label = "Boxes position and size animation",
            onClick = { onNavigationEvent(Screen.BoxPositionSizeAnim) }
        )
    }
}