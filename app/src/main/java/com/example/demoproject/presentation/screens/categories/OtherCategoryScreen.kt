package com.example.demoproject.presentation.screens.categories

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.navigation.Route
import com.example.demoproject.presentation.components.RowItem

@Composable
fun OtherCategoryScreen(onNavigationEvent: (Route) -> Unit) {
    Column {
        RowItem(
            label = stringResource(R.string.permissions_handler),
            description = "Handler for requesting permission a bit easier than the built in API",
            onClick = { onNavigationEvent(Route.Permissions) }
        )
        RowItem(
            label = stringResource(R.string.main_hsl_color),
            description = stringResource(R.string.hsl_description),
            onClick = { onNavigationEvent(Route.HSLColorPicker) }
        )
        RowItem(
            label = stringResource(R.string.main_connectivity),
            description = stringResource(R.string.connectivity_description),
            onClick = { onNavigationEvent(Route.Connectivity) }
        )
    }
}
