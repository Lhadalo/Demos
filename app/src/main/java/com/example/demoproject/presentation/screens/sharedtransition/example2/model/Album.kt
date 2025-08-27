package com.example.demoproject.presentation.screens.sharedtransition.example2.model

import android.content.Context
import android.graphics.BitmapFactory
import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.palette.graphics.Palette
import com.example.demoproject.presentation.theme.getForegroundContrastColor

data class Album(
    val id: Int,
    val title: String,
    val author: String,
    val year: Int,
    val description: String,
    @DrawableRes val cover: Int
) {
    val authorAndYear: String
        get() = "$author $year"

    @Composable
    fun toAlbumWithColor(): AlbumWithColor {
        val context = LocalContext.current
        return remember {
            val bitmap = BitmapFactory.decodeResource(context.resources, this.cover)
            val palette = Palette.from(bitmap).generate()

            val darkVibrant: Palette.Swatch? = palette.darkVibrantSwatch
            val vibrant: Palette.Swatch? = palette.lightVibrantSwatch

            val accent = darkVibrant?.rgb?.let { Color(it) } ?: Color.Magenta
            val background = vibrant?.rgb?.let { Color(it) } ?: Color.LightGray
            val content = getForegroundContrastColor(background)

            val albumColor = AlbumColor(
                background = background,
                accent = accent,
                content = content
            )

            AlbumWithColor(
                album = this,
                color = albumColor
            )
        }
    }

    fun toAlbumWithColor(context: Context): AlbumWithColor {
        val bitmap = BitmapFactory.decodeResource(context.resources, this.cover)
        val palette = Palette.from(bitmap).generate()

        val darkVibrant: Palette.Swatch? = palette.darkMutedSwatch
        val vibrant: Palette.Swatch? = palette.lightVibrantSwatch

        val darkAccent = darkVibrant?.rgb?.let { Color(it) } ?: Color.DarkGray
        val background = vibrant?.rgb?.let { Color(it) } ?: Color.LightGray
        val content = getForegroundContrastColor(background)

        val albumColor = AlbumColor(
            background = background,
            accent = darkAccent,
            content = content
        )

        return AlbumWithColor(
            album = this,
            color = albumColor
        )
    }
}


