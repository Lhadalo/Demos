package com.example.demoproject.presentation.screens.cardui

import androidx.compose.runtime.Stable

@Stable
data class CardData(
    val cardNumber: String,
    val cardHolder: String,
    val expires: String,
    val cvv: String,
    val brand: String
) {
    companion object {
        val sample = CardData(
            cardNumber = "1234567890123456",
            cardHolder = "John Doe",
            expires = "01/29",
            cvv = "123",
            brand = "WISA"
        )
    }
}