package com.example.demoproject.presentation.screens.swipedismiss.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier

@Composable
fun SwipeableItem(
    modifier: Modifier = Modifier,
    defaultConfig: DefaultConfig,
    swipeToEndConfig: SwipeConfig = SwipeConfig.Default,
    swipeToStartConfig: SwipeConfig = SwipeConfig.Default,
    content: @Composable RowScope.() -> Unit,
) {
    val threshold = rememberPositionalThreshold(defaultConfig.triggerThreshold)
    val dismissState = rememberSwipeToDismissBoxState(
        positionalThreshold = { threshold },
        confirmValueChange = { value ->
            when (value) {
                SwipeToDismissBoxValue.EndToStart -> {
                    val removeItem = swipeToStartConfig.removeItem
                    if (!removeItem) {
                        swipeToStartConfig.onAction()
                    }
                    removeItem
                }
                SwipeToDismissBoxValue.StartToEnd -> {
                    val removeItem = swipeToEndConfig.removeItem
                    if (!removeItem) {
                        swipeToEndConfig.onAction()
                    }
                    removeItem
                }
                else -> false
            }
        }
    )

    // Handle action if item is dismissed to edge
    LaunchedEffect(key1 = dismissState.currentValue) {
        if (swipeToEndConfig.removeItem) {
            if (dismissState.currentValue == SwipeToDismissBoxValue.StartToEnd) {
                swipeToEndConfig.onAction()
            }
        }
        if (swipeToStartConfig.removeItem) {
            if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                swipeToStartConfig.onAction()
            }
        }
    }

    SwipeToDismissBox(
        state = dismissState,
        modifier = modifier,
        backgroundContent = {
            DismissBackground(
                state = dismissState,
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