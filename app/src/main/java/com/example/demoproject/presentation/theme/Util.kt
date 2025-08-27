package com.example.demoproject.presentation.theme

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.runtime.Composable

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DemoProjectSharedTransitionThemeWrapper(content: @Composable SharedTransitionScope.() -> Unit) {
    DemoProjectTheme {
        SharedTransitionLayout {
            AnimatedVisibility(true) {
                content()
            }
        }
    }
}