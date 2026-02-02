package com.example.demoproject.presentation.components.navigationbar

import androidx.navigation3.runtime.NavKey
import com.example.demoproject.R
import com.example.demoproject.navigation.Route

data class NavigationBarTab(
    val labelResId: Int,
    val iconResId: Int
) {
    companion object {
        val tabs = mapOf<NavKey, NavigationBarTab>(
            Route.Components to NavigationBarTab(
                labelResId = R.string.nav_components,
                iconResId = R.drawable.widgets_24px
            ),
            Route.Animation to NavigationBarTab(
                labelResId = R.string.nav_animations,
                iconResId = R.drawable.animation_24px
            ),
            Route.Other to NavigationBarTab(
                labelResId = R.string.nav_other,
                iconResId = R.drawable.more_24px
            )
        )
    }
}

