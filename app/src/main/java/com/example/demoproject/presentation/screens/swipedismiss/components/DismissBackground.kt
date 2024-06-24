package com.example.demoproject.presentation.screens.swipedismiss.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DismissBackground(
    dismissState: SwipeToDismissBoxState,
    defaultConfig: DefaultConfig,
    dismissToEndConfig: SwipeConfig,
    dismissToStartConfig: SwipeConfig
) {
    val direction = dismissState.dismissDirection
    val alignment = remember(direction) {
        when (direction) {
            SwipeToDismissBoxValue.StartToEnd -> Alignment.CenterStart
            SwipeToDismissBoxValue.EndToStart -> Alignment.CenterEnd
            else -> Alignment.Center
        }
    }

    val icon = remember(direction) {
        when (direction) {
            SwipeToDismissBoxValue.StartToEnd -> dismissToEndConfig.iconVector
            SwipeToDismissBoxValue.EndToStart -> dismissToStartConfig.iconVector
            else -> null
        }
    }

    val backgroundColor by animateColorAsState(
        when (dismissState.targetValue) {
            SwipeToDismissBoxValue.Settled -> defaultConfig.backgroundColor
            SwipeToDismissBoxValue.StartToEnd -> dismissToEndConfig.backgroundColor
            SwipeToDismissBoxValue.EndToStart -> dismissToStartConfig.backgroundColor
        },
        label = "Color State"
    )

    val iconTint by animateColorAsState(
        when (dismissState.targetValue) {
            SwipeToDismissBoxValue.StartToEnd -> dismissToEndConfig.iconTint
            SwipeToDismissBoxValue.EndToStart -> dismissToStartConfig.iconTint
            SwipeToDismissBoxValue.Settled -> defaultConfig.iconTint
        },
        label = "Color State"
    )

    val animatedScale by animateFloatAsState(
        if (dismissState.targetValue == SwipeToDismissBoxValue.Settled) 1f else 1.25f,
        animationSpec = defaultConfig.iconAnimationSpec,
        label = "Icon Scale"
    )

    Box(
        Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(horizontal = 16.dp),
        contentAlignment = alignment
    ) {
        if (icon != null) {
            Icon(
                icon,
                contentDescription = "Localized description",
                tint = iconTint,
                modifier = Modifier
                    .size(24.dp)
                    .scale(if (defaultConfig.animateIcons) animatedScale else 1f)
            )
        }
    }
}