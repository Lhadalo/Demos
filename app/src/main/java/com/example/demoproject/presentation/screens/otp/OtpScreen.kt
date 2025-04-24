package com.example.demoproject.presentation.screens.otp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.demoproject.R
import com.example.demoproject.presentation.screens.otp.field.OtpInputField
import com.example.demoproject.presentation.screens.otp.field.OtpInputState
import com.example.demoproject.presentation.screens.otp.field.ValidationState
import com.example.demoproject.presentation.screens.otp.field.rememberOtpInputState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val VALID_OTP = "ABC123"

@Composable
fun OtpScreen() {
    val inputState = rememberOtpInputState()
    val (isLoading, setIsLoading) = remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    fun validatePassword(password: String) {
        val isValid = password == VALID_OTP
        inputState.setValidationState(
            if (isValid) ValidationState.SUCCESS
            else ValidationState.ERROR
        )
    }

    OtpScreenContent(
        inputState = inputState,
        isLoading = isLoading,
        onSubmit = { password ->
            coroutineScope.launch {
                setIsLoading(true)
                delay(1000)
                validatePassword(password)
                setIsLoading(false)
            }
        }
    )
}

@Composable
private fun OtpScreenContent(
    inputState: OtpInputState,
    isLoading: Boolean,
    onSubmit: (password: String) -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        OtpInputField(
            state = inputState,
            onCompleted = { onSubmit(inputState.password) }
        )

        Button(onClick = { onSubmit(inputState.password) }) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Text(stringResource(R.string.submit))
            }
        }

        Button(onClick = { inputState.clear() }) {
            Text(stringResource(R.string.clear))
        }

        Column(
            modifier = Modifier.padding(top = 32.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ClipboardButton("123456789")

            ClipboardButton("1<!%%%")

            ClipboardButton("G J   7 9 1    2")

            ClipboardButton("abc 123")
        }

    }
}

@Composable
fun ClipboardButton(value: String) {
    val clipboardManager = LocalClipboardManager.current
    TextButton(onClick = { clipboardManager.setText(AnnotatedString(value)) }) {
        Icon(painter = painterResource(R.drawable.ic_content_copy), contentDescription = "Copy")
        Spacer(Modifier.width(16.dp))
        Text(value, style = MaterialTheme.typography.titleLarge)
    }
}