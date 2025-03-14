package com.example.demoproject.presentation.screens.otp.field

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp

@Composable
fun OtpInputCell(
    value: Char?,
    focusRequester: FocusRequester,
    validationState: ValidationState,
    textStyle: TextStyle,
    onFocusChanged: (Boolean) -> Unit,
    onValueChanged: (Char?) -> Unit,
    onBackPressed: () -> Unit,
    onValuePasted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val textFieldValue by remember(value) {
        mutableStateOf(
            TextFieldValue(
                text = value?.toString() ?: "",
                selection = TextRange(
                    index = if (value != null) 1 else 0
                )
            )
        )
    }

    var isFocused by remember { mutableStateOf(false) }
    val borderColor = rememberBorderColor(isFocused, validationState)
    val containerColor = rememberContainerColor(validationState)

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .border(1.dp, borderColor, MaterialTheme.shapes.medium)
            .background(containerColor)
    ) {
        BasicTextField(
            value = textFieldValue,
            onValueChange = { value ->
                val newValue = value.text
                if (newValue.length <= 1) {
                    if (newValue.length == 1 && newValue[0].isLetterOrDigit()) {
                        // User has entered a value from keyboard
                        val uppercaseDigit = newValue.toUpperCase(Locale.current)
                        onValueChanged(uppercaseDigit[0])
                    } else {
                        // User has removed a value from keyboard
                        onValueChanged(null)
                    }
                } else {
                    // User has pasted a value
                    onValuePasted(newValue)
                }
            },
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            singleLine = true,
            textStyle = textStyle,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            decorationBox = { innerTextField ->
                innerTextField()
            },
            modifier = Modifier
                .padding(8.dp)
                .focusRequester(focusRequester)
                .onFocusChanged { state ->
                    isFocused = state.isFocused
                    onFocusChanged(state.isFocused)
                }
                .onKeyEvent { event ->
                    if (event.key == Key.Backspace && value == null) {
                        onBackPressed()
                        return@onKeyEvent true
                    }
                    false
                }
        )
    }
}

@Composable
private fun rememberBorderColor(isFocused: Boolean, validationState: ValidationState): Color {
    val defaultColor = MaterialTheme.colorScheme.primaryContainer
    val highlightColor = MaterialTheme.colorScheme.primary
    val errorColor = MaterialTheme.colorScheme.error
    val successColor = Color(0xFF66BB6A)

    return remember(isFocused, validationState) {
        when (validationState) {
            ValidationState.NORMAL -> {
                if (isFocused) highlightColor else defaultColor
            }
            ValidationState.ERROR -> {
                if (isFocused) errorColor else errorColor.copy(alpha = 0.5f)
            }
            ValidationState.SUCCESS -> {
                if (isFocused) successColor else successColor.copy(alpha = 0.5f)
            }
        }
    }
}

@Composable
private fun rememberContainerColor(validationState: ValidationState): Color {
    val normalColor = MaterialTheme.colorScheme.surfaceContainer
    val errorColor = MaterialTheme.colorScheme.errorContainer
    val successColor = Color(0x1A66BB6A)

    return remember(validationState) {
        when (validationState) {
            ValidationState.NORMAL -> normalColor
            ValidationState.ERROR -> errorColor
            ValidationState.SUCCESS -> successColor
        }
    }
}