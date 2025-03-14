package com.example.demoproject.presentation.screens.otp.field

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun rememberOtpInputState(length: Int = 6): OtpInputState {
    return remember { OtpInputState(length) }
}

class OtpInputState(val otpLength: Int) {

    init {
        if (otpLength < 2) {
            throw IllegalStateException("The OtpInputField has a minimum length of 2 characters")
        }
        if (otpLength > 8) {
            throw IllegalStateException("The OtpInputField has a max limit of 8 characters")
        }
    }

    internal var currentCode: List<Char?> by mutableStateOf(List(otpLength) { null })
        private set

    internal var focusedIndex: Int? by mutableStateOf(null)
        private set

    internal var validation: ValidationState by mutableStateOf(ValidationState.NORMAL)
        private set

    fun getPassword(): String {
        return currentCode
            .mapNotNull { it }
            .joinToString("")
    }

    fun setCurrentCode(value: String) {
        val cleanValue = getCleanOtpCodeOrNull(value)
        if (cleanValue != null) {
            currentCode = cleanValue
        }
    }

    fun setValidationState(state: ValidationState) {
        validation = state
    }

    fun clear() {
        val emptyCode = currentCode.map { null }
        currentCode = emptyCode
        focusedIndex = null
        validation = ValidationState.NORMAL
    }

    internal fun updateCode(value: Char?, index: Int) {
        val updatedCode = currentCode.mapIndexed { currentIndex, currentDigit ->
            if (currentIndex == index) value else currentDigit
        }

        val updatedFocusedIndex = updateFocusedIndex(value, index)

        currentCode = updatedCode
        focusedIndex = updatedFocusedIndex
    }

    internal fun updateFocusedIndex(index: Int) {
        focusedIndex = index
    }

    internal fun updateOnKeyboardBack() {
        val previousIndex = focusedIndex?.minus(1)?.coerceAtLeast(0)
        focusedIndex = previousIndex
    }

    private fun updateFocusedIndex(
        digit: Char?,
        index: Int
    ): Int? {
        val wasDigitRemoved = digit == null
        val alreadyHasDigit = currentCode.getOrNull(index) != null

        return if (wasDigitRemoved || alreadyHasDigit) focusedIndex
        else getNextFocusedCellIndexOrNull(currentCode, focusedIndex)
    }

    private fun getNextFocusedCellIndexOrNull(
        currentCode: List<Char?>,
        currentFocusedIndex: Int?
    ): Int? {
        val currentIndex = currentFocusedIndex ?: return null
        if (currentIndex == currentCode.size - 1) {
            return currentIndex
        }

        return getFirstEmptyCellIndexAfterFocusedIndex(currentFocusedIndex)
    }

    private fun getFirstEmptyCellIndexAfterFocusedIndex(
        currentFocusedIndex: Int
    ): Int {
        currentCode.forEachIndexed { index, digit ->
            if (index <= currentFocusedIndex) {
                return@forEachIndexed // Move to next iteration
            }
            if (digit == null) {
                return index // Returns the cell without a value
            }
        }
        return currentFocusedIndex
    }

    private fun getCleanOtpCodeOrNull(rawValue: String): List<Char>? {
        Log.d("OtpInputState", "Pasted value: $rawValue")

        val cleanCode = rawValue
            .filter { !it.isWhitespace() }
            .map { it.uppercaseChar() }

        Log.d("OtpInputState", "Clean code: $cleanCode")

        if (cleanCode.size != otpLength) {
            return null
        }

        if (!cleanCode.all { it.isLetterOrDigit() }) {
            return null
        }

        return cleanCode
    }
}