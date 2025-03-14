package com.example.demoproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.demoproject.R
import com.example.demoproject.presentation.screens.MainScreen
import com.example.demoproject.presentation.screens.animatedarrow.AnimatedArrowScreen
import com.example.demoproject.presentation.screens.animateddialog.AnimatedDialogScreen
import com.example.demoproject.presentation.screens.cardui.CardUIScreen
import com.example.demoproject.presentation.screens.circularindicator.CircularIndicatorScreen
import com.example.demoproject.presentation.screens.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.presentation.screens.fadingedge.FadingEdgeScreen
import com.example.demoproject.presentation.screens.otp.OtpScreen
import com.example.demoproject.presentation.screens.sharedtransition.SharedTransitionScreen
import com.example.demoproject.presentation.screens.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.presentation.screens.swipedismiss.SwipeToDismissScreen

@Composable
fun DemoNavHost(
    navController: NavHostController,
    setTopBarTitle: @Composable (String) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main,
        enterTransition = { slideEnterTransition() },
        exitTransition = { slideExitTransition() },
        popEnterTransition = { slidePopEnterTransition() },
        popExitTransition = { slidePopExitTransition() }
    ) {
        composable<Screen.Main> {
            setTopBarTitle(stringResource(R.string.main_title))
            MainScreen(
                onNavigationEvent = { screen ->
                    navController.navigate(screen)
                }
            )
        }

        composable<Screen.ExpandCollapse> {
            setTopBarTitle(stringResource(R.string.main_expand_collapse))
            ExpandCollapseScreen()
        }

        composable<Screen.StrikeThrough> {
            setTopBarTitle(stringResource(R.string.main_strike_through))
            StrikeThroughTextScreen()
        }

        composable<Screen.CircularIndicator> {
            setTopBarTitle(stringResource(R.string.main_circular_indicator))
            CircularIndicatorScreen()
        }

        composable<Screen.SwipeToDismiss> {
            setTopBarTitle(stringResource(R.string.main_swipe_to_dismiss))
            SwipeToDismissScreen()
        }

        composable<Screen.CardUI> {
            setTopBarTitle(stringResource(R.string.main_card_ui))
            CardUIScreen()
        }

        composable<Screen.SharedTransition> {
            setTopBarTitle(stringResource(R.string.main_shared_transition))
            SharedTransitionScreen()
        }

        composable<Screen.AnimatedDialog> {
            setTopBarTitle(stringResource(R.string.main_animated_dialog))
            AnimatedDialogScreen()
        }

        composable<Screen.AnimatedArrow> {
            setTopBarTitle(stringResource(R.string.main_animated_arrow))
            AnimatedArrowScreen()
        }

        composable<Screen.FadingEdge> {
            setTopBarTitle(stringResource(R.string.main_fading_edge))
            FadingEdgeScreen()
        }

        composable<Screen.OTPTextField> {
            setTopBarTitle(stringResource(R.string.main_otp_textfield))
            OtpScreen()
        }
    }
}