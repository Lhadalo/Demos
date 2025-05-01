package com.example.demoproject.presentation.screens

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
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.navigation.Screen
import com.example.demoproject.presentation.theme.spacing

@Composable
fun MainScreen(onNavigationEvent: (Screen) -> Unit) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
    ) {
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
            label = stringResource(R.string.main_shared_transition),
            onClick = { onNavigationEvent(Screen.SharedTransition) }
        )
        RowItem(
            label = stringResource(R.string.main_animated_dialog),
            onClick = { onNavigationEvent(Screen.AnimatedDialog) }
        )
        RowItem(
            label = stringResource(R.string.main_animated_arrow),
            onClick = { onNavigationEvent(Screen.AnimatedArrow) }
        )
        RowItem(
            label = stringResource(R.string.main_fading_edge),
            onClick = { onNavigationEvent(Screen.FadingEdge) }
        )
        RowItem(
            label = stringResource(R.string.main_otp_textfield),
            onClick = { onNavigationEvent(Screen.OTPTextField) }
        )
        RowItem(
            label = stringResource(R.string.permissions_handler),
            onClick = { onNavigationEvent(Screen.Permissions) }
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
            .padding(MaterialTheme.spacing.default)
    ) {
        Text(text = label, style = MaterialTheme.typography.titleMedium)
        Icon(
            imageVector = Icons.AutoMirrored.Default.KeyboardArrowRight,
            contentDescription = "Navigation"
        )
    }
}