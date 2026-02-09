package com.example.demoproject.util

import android.util.Log

object AppLogger {
    fun debug(tag: String, message: String) {
        Log.d(tag, message)
    }

    fun debug(message: String) {
        Log.d("LogDebug", message)
    }

    fun testHej(message: String) {
        Log.d("TestHej", message)
    }
}