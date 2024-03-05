package com.example.demoproject.core.extensions

import android.util.Log

fun Float.formatDecimals(scale: Int): String {
    if (scale < 0) {
        Log.e("formatDecimals", "The scale value must be greater than 0")
        return "nAn"
    }
    return String.format("%.${scale}f", this)
}

fun Float.percentageOf(maxValue: Float) = (this / maxValue) * 100