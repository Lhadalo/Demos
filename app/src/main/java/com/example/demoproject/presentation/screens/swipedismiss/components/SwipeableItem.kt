package com.example.demoproject.presentation.screens.swipedismiss.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeableItem(
    modifier: Modifier = Modifier,
    defaultConfig: DefaultConfig,
    swipeToEndConfig: SwipeConfig = SwipeConfig.Default,
    swipeToStartConfig: SwipeConfig = SwipeConfig.Default,
    content: @Composable RowScope.() -> Unit,
) {
    val dismissState = rememberSwipeToDismissBoxState(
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
        } else if (swipeToStartConfig.removeItem) {
            if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                swipeToStartConfig.onAction()
            }
        }
    }

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {
            DismissBackground(
                dismissState,
                defaultConfig = defaultConfig,
                dismissToEndConfig = swipeToEndConfig,
                dismissToStartConfig = swipeToStartConfig
            )
        },
        content = {
            content()
        },
        enableDismissFromEndToStart = swipeToStartConfig.enabled,
        enableDismissFromStartToEnd = swipeToEndConfig.enabled,
        modifier = modifier
    )
}