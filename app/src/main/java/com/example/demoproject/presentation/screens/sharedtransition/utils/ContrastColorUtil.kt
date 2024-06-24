package com.example.demoproject.presentation.screens.sharedtransition.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.example.demoproject.presentation.theme.text
import kotlin.math.max
import kotlin.math.min

fun getForegroundContrastColor(background: Color): Color {
    val contrast = calculateContrastRatio(Color.Black, background)
    return if (contrast < 10) Color.White else text
}

fun calculateContrastRatio(foreground: Color, background: Color): Float {
    val foregroundLuminance = foreground.luminance() + 0.05f
    val backgroundLuminance = background.luminance() + 0.05f

    return max(foregroundLuminance, backgroundLuminance) /
            min(foregroundLuminance, backgroundLuminance)
}
