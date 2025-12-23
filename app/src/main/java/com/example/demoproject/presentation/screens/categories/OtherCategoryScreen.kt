package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.components.RowItem
import com.example.demoproject.navigation.Screen

@Composable
fun OtherCategoryScreen(onNavigationEvent: (Screen) -> Unit) {
    Column {
        RowItem(
            label = stringResource(R.string.permissions_handler),
            description = "Handler for requesting permission a bit easier than the built in API",
            onClick = { onNavigationEvent(Screen.Permissions) }
        )
        RowItem(
            label = stringResource(R.string.main_hsl_color),
            description = stringResource(R.string.hsl_description),
            onClick = { onNavigationEvent(Screen.HSLColorPicker) }
        )
        RowItem(
            label = stringResource(R.string.main_connectivity),
            description = stringResource(R.string.connectivity_description),
            onClick = { onNavigationEvent(Screen.Connectivity) }
        )
    }
}
