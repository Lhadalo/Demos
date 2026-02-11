package com.example.demoproject.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Route : NavKey {

    @Serializable
    data object Components : Route

    @Serializable
    data object Animation : Route

    @Serializable
    data object Other : Route

    @Serializable
    data object Disclosure : Route

    @Serializable
    data object StrikeThrough : Route

    @Serializable
    data object CircularIndicator : Route

    @Serializable
    data object SwipeToDismiss : Route

    @Serializable
    data object PullToRefresh : Route

    @Serializable
    data object FadingEdge : Route

    @Serializable
    data object CardUI : Route

    @Serializable
    data object SharedTransition : Route

    @Serializable
    data object SharedTransitionNavHost : Route

    @Serializable
    data object AnimatedDialog : Route

    @Serializable
    data object AnimatedBottomSheet : Route

    @Serializable
    data object AnimatedArrow : Route

    @Serializable
    data object OTPTextField : Route

    @Serializable
    data object Permissions : Route

    @Serializable
    data object LookAhead : Route

    @Serializable
    data object BoxPositionAnim : Route

    @Serializable
    data object BoxPositionSizeAnim : Route

    @Serializable
    data object ContainerTransform : Route

    @Serializable
    data object HSLColorPicker : Route

    @Serializable
    data object Connectivity : Route

    @Serializable
    data object DragAndDropExample1 : Route

    @Serializable
    data object DragAndDropExample2 : Route

    @Serializable
    data object DropShadow : Route

    @Serializable
    data object Neumorphism : Route
}