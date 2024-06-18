package com.example.demoproject.core.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.demoproject.animateddialog.AnimatedDialogScreen
import com.example.demoproject.cardui.CardUIScreen
import com.example.demoproject.circularindicator.CircularIndicatorScreen
import com.example.demoproject.core.presentation.MainScreen
import com.example.demoproject.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.fadingedge.FadingEdgeScreen
import com.example.demoproject.sharedtransition.SharedTransitionScreen
import com.example.demoproject.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.swipedismiss.SwipeToDismissScreen


@Composable
fun DemoNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Main) {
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

        composable<Screen.PassData> { backStackEntry ->
            val screen = backStackEntry.toRoute<Screen.PassData>()
            val passedData = screen.phoneId
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Passed data: $passedData")
            }
        }
    }
}