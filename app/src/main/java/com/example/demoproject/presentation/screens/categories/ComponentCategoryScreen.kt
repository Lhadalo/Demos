package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.presentation.navigation.Screen

@Composable
fun ComponentCategoryScreen(onNavigationEvent: (Screen) -> Unit) {
    Column {
        RowItem(
            label = stringResource(R.string.main_expand_collapse),
            onClick = { onNavigationEvent(Screen.ExpandCollapse) }
        )
        RowItem(
            label = stringResource(R.string.main_strike_through),
            onClick = { onNavigationEvent(Screen.StrikeThrough) }
        )
        RowItem(
            label = stringResource(R.string.main_circular_indicator),
            onClick = { onNavigationEvent(Screen.CircularIndicator) }
        )
        RowItem(
            label = stringResource(R.string.main_swipe_to_dismiss),
            onClick = { onNavigationEvent(Screen.SwipeToDismiss) }
        )
        RowItem(
            label = stringResource(R.string.main_card_ui),
            onClick = { onNavigationEvent(Screen.CardUI) }
        )
        RowItem(
            label = stringResource(R.string.main_otp_textfield),
            onClick = { onNavigationEvent(Screen.OTPTextField) }
        )
    }
}