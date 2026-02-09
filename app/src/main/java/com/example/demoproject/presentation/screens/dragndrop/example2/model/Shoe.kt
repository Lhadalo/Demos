package com.example.demoproject.presentation.screens.dragndrop.example2.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.Color.Companion.Magenta
import androidx.compose.ui.graphics.Color.Companion.Red

data class Shoe(
    var id: Int = 0,
    var title: String = "",
    var price: Float = 0f,
    var width: String = "",
    var drawable: Int = 0,
    var color: Color = Color.Transparent
) {
    companion object {
        fun forPreview(): Shoe {
            return allShoes.first()
        }
    }
}

val allShoes = arrayOf(
    Shoe(
        id = 0,
        title = "Nike Air Max 270",
        price = 199.8f,
        width = "2X Wide",
//        drawable = R.drawable.ic_shoes_1,
        color = Red
    ),
    Shoe(
        id = 1,
        title = "Nike Joyride Run V",
        price = 249.1f,
        width = "3X Wide",
//        drawable = R.drawable.ic_shoes_2,
        color = Blue
    ),
    Shoe(
        id = 2,
        title = "Nike Space Hippie 04",
        price = 179.7f,
        width = "Extra Wide",
//        drawable = R.drawable.ic_shoes_3,
        color = Magenta
    )
)