package com.example.demoproject.navigation

import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.demoproject.R
import com.example.demoproject.presentation.components.languagebottomsheet.LanguageBottomSheet
import com.example.demoproject.presentation.components.navigationbar.DemoNavigationBar
import com.example.demoproject.presentation.components.navigationbar.NavigationBarTab
import com.example.demoproject.presentation.components.topbar.DemoTopBar
import com.example.demoproject.presentation.components.topbar.rememberTopBarTitle
import com.example.demoproject.presentation.screens.animatedarrow.AnimatedArrowScreen
import com.example.demoproject.presentation.screens.animatedbottomsheet.AnimatedBottomSheetScreen
import com.example.demoproject.presentation.screens.animateddialog.AnimatedDialogScreen
import com.example.demoproject.presentation.screens.cardui.CardUIScreen
import com.example.demoproject.presentation.screens.categories.AnimationCategoryScreen
import com.example.demoproject.presentation.screens.categories.ComponentCategoryScreen
import com.example.demoproject.presentation.screens.categories.OtherCategoryScreen
import com.example.demoproject.presentation.screens.circularindicator.CircularIndicatorScreen
import com.example.demoproject.presentation.screens.connectivity.ConnectivityScreen
import com.example.demoproject.presentation.screens.disclosure.DisclosureDemoScreen
import com.example.demoproject.presentation.screens.dragndrop.example1.DragAndDropExample1Screen
import com.example.demoproject.presentation.screens.dragndrop.example2.DragAndDropExample2Screen
import com.example.demoproject.presentation.screens.fadingedge.FadingEdgeScreen
import com.example.demoproject.presentation.screens.hslcolor.HSLColorPickerScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.LookAheadScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.BoxPositionAnimScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.BoxPositionSizeAnimScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.ContainerTransformScreen
import com.example.demoproject.presentation.screens.neumorphism.NeumorphismScreen
import com.example.demoproject.presentation.screens.otp.OtpScreen
import com.example.demoproject.presentation.screens.permission.PermissionsScreen
import com.example.demoproject.presentation.screens.pulltorefresh.PullToRefreshScreen
import com.example.demoproject.presentation.screens.shadow.DropShadowScreen
import com.example.demoproject.presentation.screens.sharedtransition.example1.SharedTransitionScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.SharedTransitionNavHost
import com.example.demoproject.presentation.screens.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.presentation.screens.swipedismiss.SwipeToDismissScreen

@Composable
fun MainNavDisplay2() {
    val state = rememberNavigationState(
        startRoute = Route.Components,
        topLevelKeys = NavigationBarTab.tabs.keys
    )
    val navigator = rememberNavigator(state)
    val title = rememberTopBarTitle(state)

    val (title2, setTitle) = remember { mutableStateOf("") }
    val (isPresentingChangeLanguage, setIsPresentingChangeLanguage) = remember {
        mutableStateOf(false)
    }

    LanguageBottomSheet(
        isOpen = isPresentingChangeLanguage,
        onDismissRequest = { setIsPresentingChangeLanguage(false) }
    )

    Scaffold(
        topBar = {
            DemoTopBar(
                title = title2,
                canNavigateUp = !state.isTopLevelRoute,
                onNavClick = { navigator.goBack() },
                onLanguageClick = { setIsPresentingChangeLanguage(true) }
            )
        },
        bottomBar = {
            DemoNavigationBar(
                currentKey = state.topLevelRoute,
                onNavigation = { navigator.navigate(it) }
            )
        }
    ) { systemPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(systemPadding),
            onBack = { navigator.goBack() },
            transitionSpec = {
                slideEnterTransition() togetherWith slideExitTransition()
            },
            popTransitionSpec = {
                slidePopEnterTransition() togetherWith slidePopExitTransition()
            },
            predictivePopTransitionSpec = {
                slidePopEnterTransition() togetherWith slidePopExitTransition()
            },
            entries = state.toEntries(
                entryProvider = entryProvider {
                    entry<Route.Components>(
                        metadata = fadeTransitionMetadata()
                    ) {
                        setTitle(stringResource(R.string.nav_components))
                        ComponentCategoryScreen(
                            onNavigationEvent = { navigator.navigate(it) }
                        )
                    }
                    entry<Route.Animation>(
                        metadata = fadeTransitionMetadata()
                    ) {
                        setTitle(stringResource(R.string.nav_animations))
                        AnimationCategoryScreen(
                            onNavigationEvent = { navigator.navigate(it) }
                        )
                    }
                    entry<Route.Other>(metadata = fadeTransitionMetadata()) {
                        setTitle(stringResource(R.string.nav_other))
                        OtherCategoryScreen(
                            onNavigationEvent = { navigator.navigate(it) }
                        )
                    }
                    // Components
                    entry<Route.Disclosure> {
                        setTitle("Disclosure")
                        DisclosureDemoScreen()
                    }
                    entry<Route.StrikeThrough> {
                        setTitle(stringResource(R.string.main_strike_through))
                        StrikeThroughTextScreen()
                    }
                    entry<Route.CircularIndicator> {
                        setTitle(stringResource(R.string.main_circular_indicator))
                        CircularIndicatorScreen()
                    }
                    entry<Route.SwipeToDismiss> {
                        setTitle(stringResource(R.string.main_swipe_to_dismiss))
                        SwipeToDismissScreen()
                    }
                    entry<Route.PullToRefresh> {
                        setTitle(stringResource(R.string.main_pull_to_refresh))
                        PullToRefreshScreen()
                    }
                    entry<Route.CardUI> {
                        setTitle(stringResource(R.string.main_card_ui))
                        CardUIScreen()
                    }
                    entry<Route.OTPTextField> {
                        setTitle(stringResource(R.string.main_otp_textfield))
                        OtpScreen()
                    }
                    entry<Route.FadingEdge> {
                        setTitle(stringResource(R.string.main_fading_edge))
                        FadingEdgeScreen()
                    }
                    entry<Route.Neumorphism> {
                        setTitle("Neumorphism")
                        NeumorphismScreen()
                    }
                    // Animations
                    entry<Route.SharedTransition> {
                        setTitle(stringResource(R.string.main_shared_transition))
                        SharedTransitionScreen()
                    }
                    entry<Route.SharedTransitionNavHost> {
                        setTitle(stringResource(R.string.shared_transition_navhost))
                        SharedTransitionNavHost()
                    }
                    entry<Route.AnimatedDialog> {
                        setTitle(stringResource(R.string.main_animated_dialog))
                        AnimatedDialogScreen()
                    }
                    entry<Route.AnimatedBottomSheet> {
                        setTitle(stringResource(R.string.main_animated_bottom_sheet))
                        AnimatedBottomSheetScreen()
                    }
                    entry<Route.AnimatedArrow> {
                        setTitle(stringResource(R.string.main_animated_arrow))
                        AnimatedArrowScreen()
                    }
                    entry<Route.LookAhead> {
                        setTitle(stringResource(R.string.main_look_ahead))
                        LookAheadScreen(onNavigationEvent = {})
                    }
                    entry<Route.BoxPositionAnim> {
                        setTitle(stringResource(R.string.main_box_position))
                        BoxPositionAnimScreen()
                    }
                    entry<Route.BoxPositionSizeAnim> {
                        setTitle(stringResource(R.string.main_box_position_size))
                        BoxPositionSizeAnimScreen()
                    }
                    entry<Route.ContainerTransform> {
                        setTitle(stringResource(R.string.main_container_transform))
                        ContainerTransformScreen()
                    }
                    entry<Route.DragAndDropExample1> {
                        setTitle("Drag & Drop")
                        DragAndDropExample1Screen()
                    }
                    entry<Route.DragAndDropExample2> {
                        setTitle("Drag & Drop")
                        DragAndDropExample2Screen()
                    }
                    entry<Route.DropShadow> {
                        setTitle("Shadow")
                        DropShadowScreen()
                    }
                    // Other
                    entry<Route.Permissions> {
                        setTitle(stringResource(R.string.main_permissions))
                        PermissionsScreen()
                    }
                    entry<Route.HSLColorPicker> {
                        setTitle(stringResource(R.string.main_hsl_color))
                        HSLColorPickerScreen()
                    }
                    entry<Route.Connectivity> {
                        setTitle(stringResource(R.string.main_connectivity))
                        ConnectivityScreen()
                    }
                }
            )
        )
    }
}