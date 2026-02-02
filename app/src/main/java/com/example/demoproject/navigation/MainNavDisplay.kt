package com.example.demoproject.navigation

import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.demoproject.R
import com.example.demoproject.presentation.components.topbar.DemoTopBar
import com.example.demoproject.presentation.components.languagebottomsheet.LanguageBottomSheet
import com.example.demoproject.presentation.components.navigationbar.DemoNavigationBar
import com.example.demoproject.presentation.components.topbar.rememberTopBarTitle
import com.example.demoproject.presentation.screens.MainScreen
import com.example.demoproject.presentation.screens.animatedarrow.AnimatedArrowScreen
import com.example.demoproject.presentation.screens.animatedbottomsheet.AnimatedBottomSheetScreen
import com.example.demoproject.presentation.screens.animateddialog.AnimatedDialogScreen
import com.example.demoproject.presentation.screens.cardui.CardUIScreen
import com.example.demoproject.presentation.screens.circularindicator.CircularIndicatorScreen
import com.example.demoproject.presentation.screens.connectivity.ConnectivityScreen
import com.example.demoproject.presentation.screens.disclosure.DisclosureDemoScreen
import com.example.demoproject.presentation.screens.fadingedge.FadingEdgeScreen
import com.example.demoproject.presentation.screens.hslcolor.HSLColorPickerScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.LookAheadScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.BoxPositionAnimScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.BoxPositionSizeAnimScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.ContainerTransformScreen
import com.example.demoproject.presentation.screens.otp.OtpScreen
import com.example.demoproject.presentation.screens.permission.PermissionsScreen
import com.example.demoproject.presentation.screens.pulltorefresh.PullToRefreshScreen
import com.example.demoproject.presentation.screens.sharedtransition.example1.SharedTransitionScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.SharedTransitionNavHost
import com.example.demoproject.presentation.screens.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.presentation.screens.swipedismiss.SwipeToDismissScreen

@Composable
fun MainNavDisplay() {
    val navViewModel = viewModel<NavigationViewModel>()
    val (title, setTitle) = remember { mutableStateOf("") }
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
                title = title,
                canNavigateUp = navViewModel.canNavigateBack,
                onNavClick = { navViewModel.navigateBack() },
                onLanguageClick = { setIsPresentingChangeLanguage(true) }
            )
        },
        bottomBar = {
            DemoNavigationBar(
                currentKey = Screen.Components,
                onNavigation = {}
            )
        }
    ) { systemPadding ->
        NavDisplay(
            modifier = Modifier.padding(systemPadding),
            backStack = navViewModel.backStack,
            transitionSpec = {
                slideEnterTransition() togetherWith slideExitTransition()
            },
            popTransitionSpec = {
                slidePopEnterTransition() togetherWith slidePopExitTransition()
            },
            predictivePopTransitionSpec = {
                slidePopEnterTransition() togetherWith slidePopExitTransition()
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                // Main
                entry<Screen.Main> {
                    setTitle(stringResource(R.string.main_title))
                    MainScreen(onNavigationEvent = navViewModel::navigate)
                }
                entry<Screen.Components> {
                    setTitle("Components")
//                    ComponentCategoryScreen(onNavigationEvent = navViewModel::navigate)
                }
                entry<Screen.Animations> {
                    setTitle("Animations")
//                    AnimationCategoryScreen(onNavigationEvent = navViewModel::navigate)
                }
                entry<Screen.Other> {
                    setTitle("Other")
//                    OtherCategoryScreen(onNavigationEvent = navViewModel::navigate)
                }
                // Components
                entry<Screen.Disclosure> {
                    DisclosureDemoScreen()
                }
                entry<Screen.StrikeThrough> {
                    setTitle(stringResource(R.string.main_strike_through))
                    StrikeThroughTextScreen()
                }
                entry<Screen.CircularIndicator> {
                    setTitle(stringResource(R.string.main_circular_indicator))
                    CircularIndicatorScreen()
                }
                entry<Screen.SwipeToDismiss> {
                    setTitle(stringResource(R.string.main_swipe_to_dismiss))
                    SwipeToDismissScreen()
                }
                entry<Screen.PullToRefresh> {
                    setTitle(stringResource(R.string.main_pull_to_refresh))
                    PullToRefreshScreen()
                }
                entry<Screen.CardUI> {
                    setTitle(stringResource(R.string.main_card_ui))
                    CardUIScreen()
                }
                entry<Screen.OTPTextField> {
                    setTitle(stringResource(R.string.main_otp_textfield))
                    OtpScreen()
                }
                entry<Screen.FadingEdge> {
                    setTitle(stringResource(R.string.main_fading_edge))
                    FadingEdgeScreen()
                }
                // Animations
                entry<Screen.SharedTransition> {
                    setTitle(stringResource(R.string.main_shared_transition))
                    SharedTransitionScreen()
                }
                entry<Screen.SharedTransitionNavHost> {
                    setTitle(stringResource(R.string.shared_transition_navhost))
                    SharedTransitionNavHost()
                }
                entry<Screen.AnimatedDialog> {
                    setTitle(stringResource(R.string.main_animated_dialog))
                    AnimatedDialogScreen()
                }
                entry<Screen.AnimatedBottomSheet> {
                    setTitle(stringResource(R.string.main_animated_bottom_sheet))
                    AnimatedBottomSheetScreen()
                }
                entry<Screen.AnimatedArrow> {
                    setTitle(stringResource(R.string.main_animated_arrow))
                    AnimatedArrowScreen()
                }
                entry<Screen.LookAhead> {
                    setTitle(stringResource(R.string.main_look_ahead))
                    LookAheadScreen(onNavigationEvent = navViewModel::navigate)
                }
                entry<Screen.BoxPositionAnim> {
                    setTitle(stringResource(R.string.main_box_position))
                    BoxPositionAnimScreen()
                }
                entry<Screen.BoxPositionSizeAnim> {
                    setTitle(stringResource(R.string.main_box_position_size))
                    BoxPositionSizeAnimScreen()
                }
                entry<Screen.ContainerTransform> {
                    setTitle(stringResource(R.string.main_container_transform))
                    ContainerTransformScreen()
                }
                // Other
                entry<Screen.Permissions> {
                    setTitle(stringResource(R.string.main_permissions))
                    PermissionsScreen()
                }
                entry<Screen.HSLColorPicker> {
                    setTitle(stringResource(R.string.main_hsl_color))
                    HSLColorPickerScreen()
                }
                entry<Screen.Connectivity> {
                    setTitle(stringResource(R.string.main_connectivity))
                    ConnectivityScreen()
                }
            }
        )
    }
}