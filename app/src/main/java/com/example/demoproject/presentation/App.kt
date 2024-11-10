package com.example.demoproject.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.demoproject.presentation.components.DemoTopBar
import com.example.demoproject.presentation.navigation.DemoNavHost

@Composable
fun App() {
    var navTitle by remember { mutableStateOf("") }
    val navController = rememberNavController()
    Scaffold(
        topBar = {
            DemoTopBar(
                title = navTitle,
                navController = navController
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            DemoNavHost(
                navController = navController,
                setTopBarTitle = { title ->
                    navTitle = title
                }
            )
        }
    }
}