package com.example.demoproject.presentation.screens.shadow

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.disclosure.DisclosureItem
import com.example.demoproject.presentation.screens.disclosure.rememberDisclosureState
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun DropShadowScreen() {
    val dropShadowConfig = remember {
        ShadowConfig(
            radius = 40f,
            spread = 20f,
            offset = Offset(10f, 20f),
            alpha = .4f
        )
    }

    DropShadowScreenContent(dropShadowConfig)
}

@Composable
private fun DropShadowScreenContent(config: ShadowConfig) {
    val disclosureState = rememberDisclosureState()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(43.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = 16.dp,
                vertical = 32.dp
            )
    ) {
        // Shadow
        DropShadowBox(
            config = config,
            showProperties = disclosureState.isOpen
        )

        // Shadow Preferences
        DisclosureItem(
            state = disclosureState,
            header = "Properties"
        ) {
            ShadowPreferences(
                config = config
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFF)
@Composable
private fun DropShadowScreenPreview() {
    DemoProjectTheme {
        DropShadowScreenContent(
            config = ShadowConfig(
                enabled = true,
                radius = 30f,
                spread = 10f,
                offset = Offset(10f, 20f),
                alpha = .4f
            )
        )
    }
}