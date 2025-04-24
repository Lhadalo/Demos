package com.example.demoproject.presentation.screens.otp.field

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun OtpInputField(
    state: OtpInputState,
    onCompleted: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val focusRequesters = remember { List(state.otpLength) { FocusRequester() } }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(state.focusedIndex) {
        state.focusedIndex?.let { focusedIndex ->
            focusRequesters.getOrNull(focusedIndex)?.requestFocus()
        }
    }

    LaunchedEffect(state.currentCode) {
        val allDigitsEntered = state.currentCode.none { it == null }
        if (allDigitsEntered) {
            focusRequesters.forEach { it.freeFocus() }
            focusManager.clearFocus()
            onCompleted()
        }
    }

    Row(
        modifier = modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        state.currentCode.forEachIndexed { index, value ->
            OtpInputCell(
                value = value,
                focusRequester = focusRequesters[index],
                validationState = state.validation,
                textStyle = rememberOtpTextStyle(state.otpLength),
                onFocusChanged = { isFocused ->
                    if (isFocused) {
                        state.updateFocusedIndex(index)
                    }
                },
                onValueChanged = { newValue ->
                    state.updateCode(value = newValue, index = index)
                },
                onValuePasted = { pastedValue ->
                    focusManager.clearFocus()
                    val successful = state.setCurrentCode(pastedValue)
                    if (!successful) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_paste_value),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .onKeyEvent { event ->
                        if (event.key == Key.Backspace && value == null) {
                            state.updateOnKeyboardBack()
                            return@onKeyEvent true
                        }
                        false
                    }
            )
        }
    }
}


@Composable
private fun rememberOtpTextStyle(otpLength: Int): TextStyle {
    val fontSize = remember { getFontSizeForOtpLength(otpLength) }

    return TextStyle(
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.SemiBold,
        fontSize = fontSize,
        color = MaterialTheme.colorScheme.primary
    )
}

private fun getFontSizeForOtpLength(length: Int): TextUnit {
    return when (length) {
        2 -> 50.sp
        3 -> 48.sp
        4 -> 36.sp
        5 -> 32.sp
        6 -> 24.sp
        7 -> 16.sp
        8 -> 12.sp
        else -> throw IllegalStateException("The text field does not support this value")
    }
}

@Preview
@Composable
private fun OtpInputCellPreview() {
    DemoProjectTheme {
        OtpInputField(
            state = rememberOtpInputState(4),
            onCompleted = {}
        )
    }
}