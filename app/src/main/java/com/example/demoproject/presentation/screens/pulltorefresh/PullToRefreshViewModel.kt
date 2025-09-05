package com.example.demoproject.presentation.screens.pulltorefresh

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.UUID
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

data class Item(
    val id: UUID,
    val value: Int
) {
    constructor(value: Int) : this(
        id = UUID.randomUUID(),
        value = value
    )
}

class PullToRefreshViewModel : ViewModel() {
    private val initialItems = Array(100, init = { Item(randomNumber()) })

    private val _items = mutableStateListOf(*initialItems)
    val items: List<Item> = _items

    var isLoading: Boolean by mutableStateOf(false)
        private set

    fun refreshItems() {
        viewModelScope.launch {
            isLoading = true
            delay(3.seconds)
            _items.add(0, Item(randomNumber()))
            isLoading = false
        }
    }

    private fun randomNumber(): Int {
        return Random.nextInt(10, 500)
    }
}