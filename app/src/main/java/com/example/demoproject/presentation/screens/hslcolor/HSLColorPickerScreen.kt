package com.example.demoproject.presentation.screens.hslcolor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HSLColorPickerScreen() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .systemBarsPadding()
    ) {
        val hue = remember { mutableFloatStateOf(0f) }
        val saturation = remember { mutableFloatStateOf(1f) }
        val lightness = remember { mutableFloatStateOf(0.5f) }

        ColorBox(
            hue = hue.floatValue,
            saturation = saturation.floatValue,
            lightness = lightness.floatValue
        )

        Spacer(Modifier.height(32.dp))

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SliderItem(
                value = hue.floatValue,
                onValueChange = { hue.floatValue = it },
                valueRange = 0f..360f,
                decimals = 0,
                label = "Hue"
            )

            SliderItem(
                value = saturation.floatValue,
                onValueChange = { saturation.floatValue = it },
                label = "Saturation"
            )

            SliderItem(
                value = lightness.floatValue,
                onValueChange = { lightness.floatValue = it },
                label = "Lightness"
            )
        }
    }
}

@Composable
private fun SliderItem(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    decimals: Int = 2,
    label: String
) {
    Column {
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            modifier = Modifier.fillMaxWidth()
        )

        Text("$label: ${String.format("%.${decimals}f", value)}")
    }
}

@Composable
private fun ColorBox(
    hue: Float,
    saturation: Float,
    lightness: Float
) {
    val background = Color.hsl(hue, saturation, lightness)
    Box(
        modifier = Modifier
            .size(200.dp)
            .background(background)
    )
}