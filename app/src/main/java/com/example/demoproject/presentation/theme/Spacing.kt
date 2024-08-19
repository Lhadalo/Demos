package com.example.demoproject.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data object SpacingDefaults {
    internal const val TINY = 2
    internal const val EXTRA_SMALL = 4
    internal const val SMALL = 8
    internal const val MEDIUM = 16
    internal const val MEDIUM_LARGE = 24
    internal const val LARGE = 32
    internal const val EXTRA_LARGE = 48
    internal const val DEFAULT = MEDIUM
}

data class Spacing(
    val default: Dp = SpacingDefaults.DEFAULT.dp,
    val tiny: Dp = SpacingDefaults.TINY.dp,
    val extraSmall: Dp = SpacingDefaults.EXTRA_SMALL.dp,
    val small: Dp = SpacingDefaults.SMALL.dp,
    val medium: Dp = SpacingDefaults.MEDIUM.dp,
    val mediumLarge: Dp = SpacingDefaults.MEDIUM_LARGE.dp,
    val large: Dp = SpacingDefaults.LARGE.dp,
    val extraLarge: Dp = SpacingDefaults.EXTRA_LARGE.dp,
)

val LocalSpacing = staticCompositionLocalOf { Spacing() }

typealias Theme = MaterialTheme

val Theme.spacing: Spacing
    @Composable
    @ReadOnlyComposable
    get() = LocalSpacing.current

