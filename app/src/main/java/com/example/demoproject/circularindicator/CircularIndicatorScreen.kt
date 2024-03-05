@file:Suppress("RedundantExplicitType")

package com.example.demoproject.circularindicator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CircularIndicatorScreen() {
    var value: Float by remember { mutableFloatStateOf(0f) }
    val maxValue: Float = 100f
    val label: String = "Data left"
    val unit: String = "GB"
    val decimals: Int = 0

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        CircularIndicator(
            value = value,
            maxValue = maxValue,
            unit = unit,
            decimals = decimals,
            label = label
        )
        Spacer(modifier = Modifier.height(16.dp))
        Slider(value = value, onValueChange = { value = it }, valueRange = 0f..maxValue)
    }
}

