package com.example.demoproject.presentation.components.languagebottomsheet

import androidx.annotation.DrawableRes
import com.example.demoproject.R

enum class Language(@field:DrawableRes val iconResId: Int, val label: String, val tag: String) {
    SWEDISH(R.drawable.flag_se, "Svenska", "sv-SE"),
    ENGLISH(R.drawable.flag_gb, "English", "en-GB")
}