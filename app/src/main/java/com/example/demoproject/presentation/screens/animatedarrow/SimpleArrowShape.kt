package com.example.demoproject.presentation.screens.animatedarrow

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

// Simple arrow shape
object SimpleArrowShape : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val width = size.width
        val height = size.height

        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(width, height * 0.5f)
            lineTo(0f, height)
            lineTo(width * 0.5f, height * 0.5f)
            close()
        }
        return Outline.Generic(path)
    }
}