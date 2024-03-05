package com.example.demoproject.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoproject.core.presentation.MainScreen
import com.example.demoproject.circularindicator.CircularIndicatorScreen
import com.example.demoproject.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.strikethrough.StrikeThroughTextScreen

enum class Destination(val route: String) {
    ExpandCollapse("expand_collapse"),
    StrikeThroughAnim("strike_through"),
    CircularIndicator("circular_indicator")
}

@Composable
fun DemoNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "main") {

        composable("main") {
            MainScreen(onDestinationClicked = { destination ->
                when (destination) {
                    Destination.ExpandCollapse -> navController.navigate(Destination.ExpandCollapse.route)
                    Destination.StrikeThroughAnim -> navController.navigate(Destination.StrikeThroughAnim.route)
                    Destination.CircularIndicator -> navController.navigate(Destination.CircularIndicator.route)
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
    }

}