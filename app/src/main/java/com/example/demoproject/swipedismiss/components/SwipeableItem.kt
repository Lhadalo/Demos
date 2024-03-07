package com.example.demoproject.swipedismiss.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.DismissDirection
import androidx.compose.material3.DismissState
import androidx.compose.material3.DismissValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SwipeToDismiss
import androidx.compose.material3.rememberDismissState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeableItem(
    modifier: Modifier = Modifier,
    defaultConfig: DefaultConfig = DefaultConfig(),
    swipeToEndConfig: SwipeConfig? = null,
    swipeToStartConfig: SwipeConfig? = null,
    content: @Composable RowScope.(DismissState) -> Unit,
) {
    var triggeredStartToEnd by remember { mutableStateOf(false) }
    var triggeredEndToStart by remember { mutableStateOf(false) }
    val dismissState = rememberDismissState(
        confirmValueChange = { value ->
            when (value) {
                DismissValue.DismissedToStart -> {
                    triggeredEndToStart = true
                    swipeToStartConfig?.removeItem ?: false
                }

                DismissValue.DismissedToEnd -> {
                    triggeredStartToEnd = true
                    swipeToEndConfig?.removeItem ?: false
                    false
                }

                else -> {
                    triggeredEndToStart = false
                    triggeredStartToEnd = false
                    false
                }
            }
        },
        positionalThreshold = { 100.dp.toPx() }
    )

    if (swipeToEndConfig != null) {
        LaunchedEffect(
            dismissState.isDismissed(DismissDirection.StartToEnd),
            dismissState.dismissDirection
        ) {
            if (triggeredStartToEnd) {
                triggeredStartToEnd = false
                swipeToEndConfig.onAction()
            }
        }
    }

    if (swipeToStartConfig != null) {
        LaunchedEffect(
            dismissState.isDismissed(DismissDirection.EndToStart),
            dismissState.dismissDirection
        ) {
            if (triggeredEndToStart) {
                triggeredEndToStart = false
                swipeToStartConfig.onAction()
            }
        }
    }

    val enabledDirections =
        mutableSetOf<DismissDirection>().apply {
            if (swipeToStartConfig != null) add(DismissDirection.EndToStart)
            if (swipeToEndConfig != null) add(DismissDirection.StartToEnd)
        }

    SwipeToDismiss(
        state = dismissState,
        background = {
            DismissBackground(
                dismissState,
                defaultConfig = defaultConfig,
                dismissToEndConfig = swipeToEndConfig,
                dismissToStartConfig = swipeToStartConfig
            )
        },
        dismissContent = { content(dismissState) },
        directions = enabledDirections,
        modifier = modifier
    )
}