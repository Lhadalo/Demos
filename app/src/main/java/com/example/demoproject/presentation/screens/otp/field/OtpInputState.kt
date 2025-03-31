package com.example.demoproject.presentation.screens.otp.field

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

    internal var validationState: ValidationState by mutableStateOf(ValidationState.NORMAL)
        private set

    val password: String
        get() {
            return currentCode
                .mapNotNull { it }
                .joinToString("")
        }

    fun setCurrentCode(code: String): Boolean {
        val cleanValues = getCleanOtpCodeOrNull(code) ?: return false
        currentCode = cleanValues
        return true
    }

    fun setValidationState(state: ValidationState) {
        validationState = state
    }

    fun clear() {
        val emptyCode = currentCode.map { null }
        currentCode = emptyCode
        focusedIndex = null
        validationState = ValidationState.NORMAL
    }

    internal fun updateCode(value: Char?, index: Int) {
        val updatedCode = currentCode.mapIndexed { currentIndex, currentValue ->
            if (currentIndex == index) value else currentValue
        }

        val updatedFocusedIndex = updateFocusedIndex(value, index)

        currentCode = updatedCode
        focusedIndex = updatedFocusedIndex
    }

    internal fun updateOnKeyboardBack() {
        val previousIndex = focusedIndex?.minus(1)?.coerceAtLeast(0)
        focusedIndex = previousIndex
    }

    internal fun updateFocusedIndex(index: Int) {
        focusedIndex = index
    }

    private fun updateFocusedIndex(
        value: Char?,
        index: Int
    ): Int? {
        val wasValueRemoved = value == null
        val alreadyHasValue = currentCode.getOrNull(index) != null

        return if (wasValueRemoved || alreadyHasValue) focusedIndex
        else getNextFocusedCellIndexOrNull(
            maxLength = currentCode.size - 1,
            currentFocusedIndex = focusedIndex
        )
    }

    private fun getNextFocusedCellIndexOrNull(
        maxLength: Int,
        currentFocusedIndex: Int?
    ): Int? {
        val currentIndex = currentFocusedIndex ?: return null
        if (currentIndex == maxLength) {
            return currentIndex
        }

        return getFirstEmptyCellIndexAfterFocusedIndex(currentFocusedIndex)
    }

    private fun getFirstEmptyCellIndexAfterFocusedIndex(currentFocusedIndex: Int): Int {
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

    private fun getCleanOtpCodeOrNull(rawCode: String): List<Char>? {
        val cleanCode = rawCode
            .filter { !it.isWhitespace() }
            .map { it.uppercaseChar() }

        if (cleanCode.size != otpLength) {
            return null
        }

        if (!cleanCode.all { it.isLetterOrDigit() }) {
            return null
        }

        return cleanCode
    }
}