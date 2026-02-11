package com.example.demoproject.presentation.screens.shadow

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun ShadowPreferences(config: ShadowConfig) {
    Column {
        ShadowSwitch(
            label = "Show shadow",
            isChecked = config.isShadowEnabled,
            onCheckedChange = { config.isShadowEnabled = it }
        )

        ShadowSwitch(
            label = "Inner shadow",
            isChecked = config.innerShadow,
            onCheckedChange = { config.innerShadow = it }
        )

        ShadowSlider(
            label = "Radius",
            value = config.currentRadius,
            onValueChange = { config.currentRadius = it },
            modifier = Modifier.padding(top = 8.dp)
        )

        ShadowSlider(
            label = "Spread",
            value = config.currentSpread,
            onValueChange = { config.currentSpread = it },
            modifier = Modifier.padding(top = 8.dp)
        )

        ShadowSlider(
            label = "Offset X",
            value = config.currentOffsetX,
            onValueChange = { config.currentOffsetX = it },
            modifier = Modifier.padding(top = 8.dp)
        )

        ShadowSlider(
            label = "Offset Y",
            value = config.currentOffsetY,
            onValueChange = { config.currentOffsetY = it },
            modifier = Modifier.padding(top = 8.dp)
        )

        ShadowSlider(
            label = "Alpha",
            value = config.currentAlpha,
            onValueChange = { config.currentAlpha = it },
            valueRange = 0f..1f,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
private fun ShadowSwitch(
    label: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()

    ) {
        Text(text = label)
        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun ShadowSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..100f
) {
    Column(modifier) {
        Text(text = label)
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun ShadowPreferencesPreview() {
    DemoProjectTheme {
        ShadowPreferences(
            config = ShadowConfig(
                radius = 40f,
                spread = 20f,
                offset = Offset(10f, 20f),
                alpha = .4f
            )
        )
    }
}