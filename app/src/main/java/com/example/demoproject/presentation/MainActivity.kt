package com.example.demoproject.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import com.example.demoproject.presentation.navigation.MainNavHost
import com.example.demoproject.presentation.screens.pulltorefresh.PullToRefreshScreen
import com.example.demoproject.presentation.theme.DemoProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoProjectTheme {
                Box(
                    Modifier.Companion
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background),
                    content = { PullToRefreshScreen() }
                )
            }
        }
    }
}