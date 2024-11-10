@file:Suppress("RedundantExplicitType")

package com.example.demoproject.presentation.screens.circularindicator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.spacing

@Composable
fun CircularIndicatorScreen() {
    var value: Float by remember { mutableFloatStateOf(0f) }
    val maxValue: Float = 100f
    val bottomLabel: String = stringResource(R.string.label_data_left)
    val unitLabel: String = "GB"

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(MaterialTheme.spacing.default)
    ) {
        CircularIndicator(
            value = value,
            maxValue = maxValue,
            unitLabel = unitLabel,
            bottomLabel = bottomLabel
        )
        Spacer(modifier = Modifier.height(MaterialTheme.spacing.default))
        Slider(value = value, onValueChange = { value = it }, valueRange = 0f..maxValue)
    }
}

