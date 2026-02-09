package com.example.demoproject.presentation.components.topbar

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.demoproject.R
import com.example.demoproject.navigation.NavigationState
import com.example.demoproject.navigation.Route

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun rememberTopBarTitle(state: NavigationState): String {
    val context = LocalContext.current
    return remember(state.currentRoute) {
        val currentRoute = state.currentRoute ?: return@remember ""
        when (currentRoute) {
            Route.Components -> context.getString(R.string.nav_components)
            Route.Animation -> context.getString(R.string.nav_animations)
            Route.Other -> context.getString(R.string.nav_other)
            Route.StrikeThrough -> context.getString(R.string.main_strike_through)
            Route.CircularIndicator -> context.getString(R.string.main_circular_indicator)
            else -> ""
        }
    }
}