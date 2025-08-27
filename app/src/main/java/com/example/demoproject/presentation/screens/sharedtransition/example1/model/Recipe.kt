package com.example.demoproject.presentation.screens.sharedtransition.example1.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class Recipe(
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    @DrawableRes val image: Int,
    @DrawableRes val bgImage: Int? = null,
    @DrawableRes val bgImageLarge: Int? = null,
    val bgColor: Color
)