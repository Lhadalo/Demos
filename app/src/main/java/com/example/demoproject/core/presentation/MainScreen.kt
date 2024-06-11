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
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.core.navigation.Destination

@Composable
fun MainScreen(onDestinationClicked: (Destination) -> Unit) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
    ) {
        RowItem(
            label = "Expand Collapse",
            onClick = { onDestinationClicked(Destination.ExpandCollapse) }
        )
        RowItem(
            label = "Strike Through Text",
            onClick = { onDestinationClicked(Destination.StrikeThroughAnim) }
        )
        RowItem(
            label = "Circular Indicator",
            onClick = { onDestinationClicked(Destination.CircularIndicator) }
        )
        RowItem(
            label = "Swipe To Dismiss",
            onClick = { onDestinationClicked(Destination.SwipeToDismiss) }
        )
        RowItem(
            label = "Fading Edge",
            onClick = { onDestinationClicked(Destination.FadingEdge) }
        )
        RowItem(
            label = "Card UI",
            onClick = { onDestinationClicked(Destination.CardUI) }
        )
        RowItem(
            label = "Shared Transition",
            onClick = { onDestinationClicked(Destination.SharedTransition) }
        )
        RowItem(
            label = "Animated Dialog",
            onClick = { onDestinationClicked(Destination.AnimatedDialog) }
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
        Icon(imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight, contentDescription = "Navigation")
    }
}