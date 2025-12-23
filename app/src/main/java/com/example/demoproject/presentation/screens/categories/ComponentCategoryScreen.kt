package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.navigation.Screen

@Composable
fun ComponentCategoryScreen(onNavigationEvent: (Screen) -> Unit) {
    val scrollState = rememberScrollState()

    Column(modifier = Modifier.verticalScroll(scrollState)) {
        RowItem(
            label = "Disclosure Item",
            description = "Simple component for show/hide content",
            onClick = { onNavigationEvent(Screen.Disclosure) }
        )
        RowItem(
            label = stringResource(R.string.main_strike_through),
            description = "Example of how to create a strike through text upon selection.",
            onClick = { onNavigationEvent(Screen.StrikeThrough) }
        )
        RowItem(
            label = stringResource(R.string.main_circular_indicator),
            description = "Circular indicator that animates the percentage of current/max value.",
            onClick = { onNavigationEvent(Screen.CircularIndicator) }
        )
        RowItem(
            label = stringResource(R.string.main_swipe_to_dismiss),
            description = "Solution for providing swipe to dismiss on a list of items.",
            onClick = { onNavigationEvent(Screen.SwipeToDismiss) }
        )
        RowItem(
            label = "Pull to refresh",
            description = "A custom version of pull to refresh",
            onClick = { onNavigationEvent(Screen.PullToRefresh) }
        )
        RowItem(
            label = stringResource(R.string.main_card_ui),
            description = "Fun example of how a flexible payment card can be represented in Compose.",
            onClick = { onNavigationEvent(Screen.CardUI) }
        )
        RowItem(
            label = stringResource(R.string.main_otp_textfield),
            description = "A flexible component for rendering one time passwords. Holds a number of textfields that work together.",
            onClick = { onNavigationEvent(Screen.OTPTextField) }
        )
        RowItem(
            label = stringResource(R.string.main_fading_edge),
            description = "Simple example of how to make fading edge effect when scrolling.",
            onClick = { onNavigationEvent(Screen.FadingEdge) }
        )
    }
}