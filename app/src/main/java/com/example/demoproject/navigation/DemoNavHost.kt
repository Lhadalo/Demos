package com.example.demoproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoproject.screens.MainScreen
import com.example.demoproject.screens.expandcollapse.ExpandCollapseScreen
import com.example.demoproject.screens.strikethrough.StrikeThroughTextScreen

enum class Destination(val route: String) {
    ExpandCollapse("expand_collapse"),
    StrikeThroughAnim("strike_through")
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
                }
            })
        }

        composable(Destination.ExpandCollapse.route) {
            ExpandCollapseScreen()
        }

        composable(Destination.StrikeThroughAnim.route) {
            StrikeThroughTextScreen()
        }
    }

}