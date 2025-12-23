package com.example.demoproject.presentation.screens.disclosure

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class DisclosureState(initial: Boolean) {
    var isOpen by mutableStateOf(initial)
        private set

    fun toggle() {
        isOpen = !isOpen
    }

    fun open() {
        isOpen = true
    }

    fun close() {
        isOpen = false
    }
}

@Composable
fun rememberDisclosureState(initial: Boolean = false): DisclosureState {
    return remember { DisclosureState(initial) }
}