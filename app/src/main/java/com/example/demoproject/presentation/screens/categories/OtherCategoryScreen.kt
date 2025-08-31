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
            label = stringResource(R.string.main_fading_edge),
            onClick = { onNavigationEvent(Screen.FadingEdge) }
        )
        RowItem(
            label = stringResource(R.string.permissions_handler),
            onClick = { onNavigationEvent(Screen.Permissions) }
        )
        RowItem(
            label = "HSL Color picker",
            description = "Example of changing Hue, Saturation and Lightness on the fly",
            onClick = { onNavigationEvent(Screen.HSLColorPicker) }
        )
        RowItem(
            label = "Connectivity",
            onClick = { onNavigationEvent(Screen.Connectivity) }
        )
    }
}
