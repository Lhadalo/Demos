package com.example.demoproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoproject.MainScreen
import com.example.demoproject.presentation.screens.animatedarrow.AnimatedArrowScreen
import com.example.demoproject.presentation.screens.animateddialog.AnimatedDialogScreen
import com.example.demoproject.presentation.screens.cardui.CardUIScreen
import com.example.demoproject.presentation.screens.circularindicator.CircularIndicatorScreen
import com.example.demoproject.presentation.screens.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.presentation.screens.fadingedge.FadingEdgeScreen
import com.example.demoproject.presentation.screens.sharedtransition.SharedTransitionScreen
import com.example.demoproject.presentation.screens.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.presentation.screens.swipedismiss.SwipeToDismissScreen

@Composable
fun DemoNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Main,
        enterTransition = { slideEnterTransition() },
        exitTransition = { slideExitTransition() },
        popEnterTransition = { slidePopEnterTransition() },
        popExitTransition = { slidePopExitTransition() }
    ) {
        composable<Screen.Main> {
            MainScreen(
                onNavigationEvent = { screen ->
                    navController.navigate(screen)
                }
            )
        }

        composable<Screen.ExpandCollapse> {
            ExpandCollapseScreen()
        }

        composable<Screen.StrikeThrough> {
            StrikeThroughTextScreen()
        }

        composable<Screen.CircularIndicator> {
            CircularIndicatorScreen()
        }

        composable<Screen.SwipeToDismiss> {
            SwipeToDismissScreen()
        }

        composable<Screen.FadingEdge> {
            FadingEdgeScreen()
        }

        composable<Screen.CardUI> {
            CardUIScreen()
        }

        composable<Screen.SharedTransition> {
            SharedTransitionScreen()
        }

        composable<Screen.AnimatedDialog> {
            AnimatedDialogScreen()
        }

        composable<Screen.AnimatedArrow> {
            AnimatedArrowScreen()
        }
    }
}