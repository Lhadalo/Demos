package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.navigation.Route
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.navigation.Screen

@Composable
fun AnimationCategoryScreen(onNavigationEvent: (Route) -> Unit) {
    Column {
        RowItem(
            label = stringResource(R.string.main_shared_transition),
            onClick = { onNavigationEvent(Route.SharedTransition) }
        )
        RowItem(
            label = stringResource(R.string.shared_transition_navhost),
            onClick = { onNavigationEvent(Route.SharedTransitionNavHost) }
        )
        RowItem(
            label = stringResource(R.string.main_animated_dialog),
            onClick = { onNavigationEvent(Route.AnimatedDialog) }
        )
        RowItem(
            label = "Animated Bottom Sheet",
            onClick = { onNavigationEvent(Route.AnimatedBottomSheet) }
        )
        RowItem(
            label = stringResource(R.string.main_animated_arrow),
            onClick = { onNavigationEvent(Route.AnimatedArrow) }
        )
        RowItem(
            label = "Look ahead scope",
            onClick = { onNavigationEvent(Route.LookAhead) }
        )
        RowItem(
            label = "Drag & Drop Example 1",
            onClick = { onNavigationEvent(Route.DragAndDropExample1) }
        )
        RowItem(
            label = "Drag & Drop Example 2",
            onClick = { onNavigationEvent(Route.DragAndDropExample2) }
        )
    }
}