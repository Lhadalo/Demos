package com.example.demoproject.presentation.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import kotlin.math.max
import kotlin.math.min

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val TelenorPrimary = Color(0xFF2028CD)

val primary = Color(0xff7AC5C1);
val primaryLighter = Color(0xffE6F9FF);
val white = Color(0xffffffff);
val realBlack = Color(0xff000000);
val text = Color(0xff0F1E31);
val black = Color(0xff0F1E31);
val blackLight = Color(0xff1B2C41);
val orangeDark = Color(0xffCE5A01);
val yellow = Color(0xffFFEF7D);
val sugar = Color(0xffFBF5E9);
val honey = Color(0xffDA7C16);
val pinkLight = Color(0xffF9B7B6);
val green = Color(0xffADBE56);
val red = Color(0xffCF252F);

val PLCodingGreen = Color(0xff00f15e)
val PLCodingLightGray = Color(0xff262626)
val PLCodingGray = Color(0xff1c1c1c)

fun getForegroundContrastColor(background: Color): Color {
    val contrast = calculateContrastRatio(Color.Black, background)
    return if (contrast < 10) white else text
}

fun calculateContrastRatio(foreground: Color, background: Color): Float {
    val foregroundLuminance = foreground.luminance() + 0.05f
    val backgroundLuminance = background.luminance() + 0.05f

    return max(foregroundLuminance, backgroundLuminance) /
            min(foregroundLuminance, backgroundLuminance)
}