package com.example.demoproject.presentation.screens.swipedismiss.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SwipeableItem(
    defaultConfig: DefaultConfig,
    modifier: Modifier = Modifier,
    swipeToEndConfig: SwipeConfig = SwipeConfig.Default,
    swipeToStartConfig: SwipeConfig = SwipeConfig.Default,
    onActionEndToStart: () -> Unit = {},
    onActionStartToEnd: () -> Unit = {},
    content: @Composable RowScope.() -> Unit,
) {
    val threshold = rememberPositionalThreshold(defaultConfig.triggerThreshold)
    val state = rememberSwipeToDismissBoxState(
        positionalThreshold = { threshold } // Bug in API, does not work now.
    )

    SwipeToDismissBox(
        state = state,
        modifier = modifier,
        onDismiss = { value ->
            when (value) {
                SwipeToDismissBoxValue.EndToStart -> {
                    onActionEndToStart()
                }

                SwipeToDismissBoxValue.StartToEnd -> {
                    onActionStartToEnd()
                }

                SwipeToDismissBoxValue.Settled -> {
                    // no action
                }
            }
        },
        backgroundContent = {
            DismissBackground(
                state = state,
                defaultConfig = defaultConfig,
                dismissToEndConfig = swipeToEndConfig,
                dismissToStartConfig = swipeToStartConfig
            )
        },
        enableDismissFromEndToStart = swipeToStartConfig.enabled,
        enableDismissFromStartToEnd = swipeToEndConfig.enabled,
        content = content
    )
}