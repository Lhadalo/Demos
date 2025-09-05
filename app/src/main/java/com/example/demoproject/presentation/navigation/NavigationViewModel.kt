package com.example.demoproject.presentation.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class NavigationViewModel : ViewModel() {
    private val _backStack = mutableStateListOf<Screen>(Screen.Main)
    val backStack: List<Screen> = _backStack

    val canNavigateBack: Boolean
        get() = _backStack.size > 1

    fun navigate(toScreen: Screen) {
        _backStack.add(toScreen)
    }

    fun navigateBack() {
        _backStack.removeLastOrNull()
    }
}