package com.example.demoproject.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoproject.circularindicator.CircularIndicatorScreen
import com.example.demoproject.core.presentation.MainScreen
import com.example.demoproject.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.fadingedge.FadingEdgeScreen
import com.example.demoproject.strikethrough.StrikeThroughTextScreen
import com.example.demoproject.swipedismiss.SwipeToDismissScreen

enum class Destination(val route: String) {
    ExpandCollapse("expand_collapse"),
    StrikeThroughAnim("strike_through"),
    CircularIndicator("circular_indicator"),
    SwipeToDismiss("swipe_dismiss"),
    FadingEdge("fading_edge"),
}

@Composable
fun DemoNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Destination.FadingEdge.route) {

        composable("main") {
            MainScreen(onDestinationClicked = { destination ->
                with(navController) {
                    when (destination) {
                        Destination.ExpandCollapse -> navigate(Destination.ExpandCollapse.route)
                        Destination.StrikeThroughAnim -> navigate(Destination.StrikeThroughAnim.route)
                        Destination.CircularIndicator -> navigate(Destination.CircularIndicator.route)
                        Destination.SwipeToDismiss -> navigate(Destination.SwipeToDismiss.route)
                        Destination.FadingEdge -> navigate(Destination.FadingEdge.route)
                    }
                }
            })
        }

        composable(Destination.ExpandCollapse.route) {
            ExpandCollapseScreen()
        }

        composable(Destination.StrikeThroughAnim.route) {
            StrikeThroughTextScreen()
        }

        composable(Destination.CircularIndicator.route) {
            CircularIndicatorScreen()
        }

        composable(Destination.SwipeToDismiss.route) {
            SwipeToDismissScreen()
        }

        composable(Destination.FadingEdge.route) {
            FadingEdgeScreen()
        }
    }

}