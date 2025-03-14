package com.example.demoproject.presentation.screens.otp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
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
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OtpInputField(
            state = inputState,
            onCompleted = onSubmit
        )

        Button(onClick = { onSubmit(inputState.getPassword()) }) {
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
    }
}