package com.example.demoproject.presentation.screens.connectivity

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

@Composable
fun ConnectivityScreen() {
    val context = LocalContext.current
    val viewModel: ConnectivityViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                ConnectivityViewModel(AndroidConnectivityObserver(context.applicationContext))
            }
        }
    )
    val isConnected by viewModel.isConnected.collectAsStateWithLifecycle()

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Is connected: $isConnected")
    }
}