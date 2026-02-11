package com.example.demoproject.util

import androidx.compose.ui.Modifier

inline fun Modifier.conditional(
    condition: Boolean,
    block: Modifier.() -> Modifier
): Modifier = if (condition) {
    then(block(Modifier))
} else {
    then(Modifier)
}