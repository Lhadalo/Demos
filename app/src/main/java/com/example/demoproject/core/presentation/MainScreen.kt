package com.example.demoproject.core.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.core.navigation.Screen

@Composable
fun MainScreen(
    onNavigationEvent: (Screen) -> Unit
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
    ) {
        RowItem(
            label = "Expand Collapse",
            onClick = { onNavigationEvent(Screen.ExpandCollapse) }
        )
        RowItem(
            label = "Strike Through Text",
            onClick = { onNavigationEvent(Screen.StrikeThrough) }
        )
        RowItem(
            label = "Circular Indicator",
            onClick = { onNavigationEvent(Screen.CircularIndicator) }
        )
        RowItem(
            label = "Swipe To Dismiss",
            onClick = { onNavigationEvent(Screen.SwipeToDismiss) }
        )
        RowItem(
            label = "Fading Edge",
            onClick = { onNavigationEvent(Screen.FadingEdge) }
        )
        RowItem(
            label = "Card UI",
            onClick = { onNavigationEvent(Screen.CardUI) }
        )
        RowItem(
            label = "Shared Transition",
            onClick = { onNavigationEvent(Screen.SharedTransition) }
        )
        RowItem(
            label = "Animated Dialog",
            onClick = { onNavigationEvent(Screen.AnimatedDialog) }
        )
        RowItem(
            label = "Pass Data",
            onClick = { onNavigationEvent(Screen.PassData("123456")) }
        )
    }
}

@Composable
private fun RowItem(
    label: String,
    onClick: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Text(text = label, style = MaterialTheme.typography.titleMedium)
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
            contentDescription = "Navigation"
        )
    }
}