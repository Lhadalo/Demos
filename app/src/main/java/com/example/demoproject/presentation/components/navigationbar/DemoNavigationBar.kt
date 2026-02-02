package com.example.demoproject.presentation.components.navigationbar

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import com.example.demoproject.navigation.Screen
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun DemoNavigationBar(
    currentKey: NavKey,
    onNavigation: (NavKey) -> Unit
) {
    NavigationBar() {
        NavigationBarTab.tabs.forEach { destination ->
            val labelResId = destination.value.labelResId
            val iconResId = destination.value.iconResId
            val isSelected = destination.key == currentKey

            NavigationBarItem(
                label = { Text(stringResource(labelResId)) },
                icon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(iconResId),
                        null
                    )
                },
                selected = isSelected,
                onClick = { onNavigation(destination.key) }
            )
        }
    }
}

@Preview(showBackground = false, showSystemUi = false)
@Composable
private fun DemoNavigationBarPreview() {
    DemoProjectTheme() {
        DemoNavigationBar(
            currentKey = Screen.Animations,
            onNavigation = {}
        )
    }
}