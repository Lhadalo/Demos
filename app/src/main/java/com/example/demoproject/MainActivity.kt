@file:Suppress("AnimateAsStateLabel")

package com.example.demoproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.demoproject.core.navigation.DemoNavHost
import com.example.demoproject.sharedtransition.SharedTransitionScreen
import com.example.demoproject.ui.theme.DemoProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DemoProjectTheme {
                Surface(Modifier.fillMaxSize()) {
                    DemoNavHost()
                }
            }
        }
    }
}
