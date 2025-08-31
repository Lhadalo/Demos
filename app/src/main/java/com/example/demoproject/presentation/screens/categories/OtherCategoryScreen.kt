package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.presentation.navigation.Screen

@Composable
fun OtherCategoryScreen(onNavigationEvent: (Screen) -> Unit) {
    Column {
        RowItem(
            label = stringResource(R.string.permissions_handler),
            description = "Handler for requesting permission a bit easier than the built in API",
            onClick = { onNavigationEvent(Screen.Permissions) }
        )
        RowItem(
            label = "HSL Color picker",
            description = "Example of changing Hue, Saturation and Lightness on the fly",
            onClick = { onNavigationEvent(Screen.HSLColorPicker) }
        )
        RowItem(
            label = "Connectivity",
            description = "Example of a way to monitor network connectivity",
            onClick = { onNavigationEvent(Screen.Connectivity) }
        )
    }
}
