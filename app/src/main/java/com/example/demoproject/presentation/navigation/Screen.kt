package com.example.demoproject.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Screen : NavKey {
    @Serializable
    data object Main : Screen

    @Serializable
    data object ExpandCollapse : Screen

    @Serializable
    data object Components : Screen

    @Serializable
    data object Animations : Screen

    @Serializable
    data object Other : Screen

    @Serializable
    data object StrikeThrough : Screen

    @Serializable
    data object CircularIndicator : Screen

    @Serializable
    data object SwipeToDismiss : Screen

    @Serializable
    data object PullToRefresh : Screen

    @Serializable
    data object FadingEdge : Screen

    @Serializable
    data object CardUI : Screen

    @Serializable
    data object SharedTransition : Screen

    @Serializable
    data object SharedTransitionNavHost : Screen

    @Serializable
    data object AnimatedDialog : Screen

    @Serializable
    data object AnimatedBottomSheet : Screen

    @Serializable
    data object AnimatedArrow : Screen

    @Serializable
    data object OTPTextField : Screen

    @Serializable
    data object Permissions : Screen

    @Serializable
    data object LookAhead : Screen

    @Serializable
    data object BoxPositionAnim : Screen

    @Serializable
    data object BoxPositionSizeAnim : Screen

    @Serializable
    data object ContainerTransform : Screen

    @Serializable
    data object HSLColorPicker : Screen

    @Serializable
    data object Connectivity : Screen
}