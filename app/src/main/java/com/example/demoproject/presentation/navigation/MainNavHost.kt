package com.example.demoproject.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoproject.R
import com.example.demoproject.presentation.components.DemoTopBar
import com.example.demoproject.presentation.screens.MainScreen
import com.example.demoproject.presentation.screens.animatedarrow.AnimatedArrowScreen
import com.example.demoproject.presentation.screens.animatedbottomsheet.AnimatedBottomSheetScreen
import com.example.demoproject.presentation.screens.animateddialog.AnimatedDialogScreen
import com.example.demoproject.presentation.screens.cardui.CardUIScreen
import com.example.demoproject.presentation.screens.categories.AnimationCategoryScreen
import com.example.demoproject.presentation.screens.categories.ComponentCategoryScreen
import com.example.demoproject.presentation.screens.categories.OtherCategoryScreen
import com.example.demoproject.presentation.screens.circularindicator.CircularIndicatorScreen
import com.example.demoproject.presentation.screens.connectivity.ConnectivityScreen
import com.example.demoproject.presentation.screens.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.presentation.screens.fadingedge.FadingEdgeScreen
import com.example.demoproject.presentation.screens.hslcolor.HSLColorPickerScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.LookAheadScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.BoxPositionAnimScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.BoxPositionSizeAnimScreen
import com.example.demoproject.presentation.screens.look_ahead_scope.versions.ContainerTransformScreen
import com.example.demoproject.presentation.screens.otp.OtpScreen
import com.example.demoproject.presentation.screens.permission.PermissionsScreen
import com.example.demoproject.presentation.screens.sharedtransition.example1.SharedTransitionScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.SharedTransitionNavHost
import com.example.demoproject.presentation.screens.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.presentation.screens.swipedismiss.SwipeToDismissScreen

@Composable
fun MainNavHost() {
    val (title, setTitle) = remember { mutableStateOf("") }
    val navController = rememberNavController()

    fun handleNavigationEvent(screen: Screen) {
        navController.navigate(screen)
    }

    Scaffold(
        topBar = {
            DemoTopBar(
                title = title,
                navController = navController
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Main,
            enterTransition = { slideEnterTransition() },
            exitTransition = { slideExitTransition() },
            popEnterTransition = { slidePopEnterTransition() },
            popExitTransition = { slidePopExitTransition() },
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Screen.Main> {
                setTitle(stringResource(R.string.main_title))
                MainScreen(onNavigationEvent = ::handleNavigationEvent)
            }

            composable<Screen.Components> {
                setTitle("Components")
                ComponentCategoryScreen(onNavigationEvent = ::handleNavigationEvent)
            }

            composable<Screen.Animations> {
                setTitle("Animations")
                AnimationCategoryScreen(onNavigationEvent = ::handleNavigationEvent)
            }

            composable<Screen.Other> {
                setTitle("Other")
                OtherCategoryScreen(onNavigationEvent = ::handleNavigationEvent)
            }

            composable<Screen.ExpandCollapse> {
                setTitle(stringResource(R.string.main_expand_collapse))
                ExpandCollapseScreen()
            }

            composable<Screen.StrikeThrough> {
                setTitle(stringResource(R.string.main_strike_through))
                StrikeThroughTextScreen()
            }

            composable<Screen.CircularIndicator> {
                setTitle(stringResource(R.string.main_circular_indicator))
                CircularIndicatorScreen()
            }

            composable<Screen.SwipeToDismiss> {
                setTitle(stringResource(R.string.main_swipe_to_dismiss))
                SwipeToDismissScreen()
            }

            composable<Screen.CardUI> {
                setTitle(stringResource(R.string.main_card_ui))
                CardUIScreen()
            }

            composable<Screen.SharedTransition> {
                setTitle(stringResource(R.string.main_shared_transition))
                SharedTransitionScreen()
            }

            composable<Screen.SharedTransitionNavHost> {
                setTitle(stringResource(R.string.shared_transition_navhost))
                SharedTransitionNavHost()
            }

            composable<Screen.AnimatedDialog> {
                setTitle(stringResource(R.string.main_animated_dialog))
                AnimatedDialogScreen()
            }

            composable<Screen.AnimatedBottomSheet> {
                setTitle("Animated Bottom Sheet")
                AnimatedBottomSheetScreen()
            }

            composable<Screen.AnimatedArrow> {
                setTitle(stringResource(R.string.main_animated_arrow))
                AnimatedArrowScreen()
            }

            composable<Screen.FadingEdge> {
                setTitle(stringResource(R.string.main_fading_edge))
                FadingEdgeScreen()
            }

            composable<Screen.OTPTextField> {
                setTitle(stringResource(R.string.main_otp_textfield))
                OtpScreen()
            }

            composable<Screen.Permissions> {
                setTitle("Permissions")
                PermissionsScreen()
            }

            composable<Screen.LookAhead> {
                setTitle("Look Ahead")
                LookAheadScreen(
                    onNavigationEvent = { screen ->
                        navController.navigate(screen)
                    }
                )
            }

            composable<Screen.BoxPositionAnim> {
                setTitle("Box Position")
                BoxPositionAnimScreen()
            }

            composable<Screen.BoxPositionSizeAnim> {
                setTitle("Box Position Size")
                BoxPositionSizeAnimScreen()
            }

            composable<Screen.ContainerTransform> {
                setTitle("Container Transform")
                ContainerTransformScreen()
            }

            composable<Screen.HSLColorPicker> {
                setTitle("HSL Color")
                HSLColorPickerScreen()
            }

            composable<Screen.Connectivity> {
                setTitle("Connectivity")
                ConnectivityScreen()
            }
        }
    }
}