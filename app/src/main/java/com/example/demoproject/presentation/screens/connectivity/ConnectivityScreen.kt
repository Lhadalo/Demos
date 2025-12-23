package com.example.demoproject.presentation.screens.connectivity

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.getForegroundContrastColor
import org.koin.androidx.compose.koinViewModel

@Composable
fun ConnectivityScreen() {
    val viewModel = koinViewModel<ConnectivityViewModel>()
    val isConnected by viewModel.isConnected.collectAsStateWithLifecycle()

    ConnectivityScreenContent(isConnected = isConnected)
}

@Composable
private fun ConnectivityScreenContent(isConnected: Boolean) {
    val backgroundColor = if (isConnected) Color.Green else Color.Red
    val foregroundColor = remember(backgroundColor) {
        getForegroundContrastColor(backgroundColor)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
                .background(backgroundColor)
                .padding(16.dp)
        ) {
            Text(
                text =
                    if (isConnected) stringResource(R.string.we_are_connected)
                    else stringResource(R.string.we_are_disconnected),
                color = foregroundColor
            )
        }
    }
}

@Preview
@Composable
private fun ConnectivityScreenPreview() {
    ConnectivityScreenContent(
        isConnected = true
    )
}