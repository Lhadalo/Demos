package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.presentation.navigation.Screen

@Composable
fun AnimationCategoryScreen(onNavigationEvent: (Screen) -> Unit) {
    Column {
        RowItem(
            label = stringResource(R.string.main_shared_transition),
            onClick = { onNavigationEvent(Screen.SharedTransition) }
        )
        RowItem(
            label = stringResource(R.string.shared_transition_navhost),
            onClick = { onNavigationEvent(Screen.SharedTransitionNavHost) }
        )
        RowItem(
            label = stringResource(R.string.main_animated_dialog),
            onClick = { onNavigationEvent(Screen.AnimatedDialog) }
        )
        RowItem(
            label = "Animated Bottom Sheet",
            onClick = { onNavigationEvent(Screen.AnimatedBottomSheet) }
        )
        RowItem(
            label = stringResource(R.string.main_animated_arrow),
            onClick = { onNavigationEvent(Screen.AnimatedArrow) }
        )
        RowItem(
            label = "Look ahead scope",
            onClick = { onNavigationEvent(Screen.LookAhead) }
        )
    }
}