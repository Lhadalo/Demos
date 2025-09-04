@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.demoproject.presentation.screens.animatedbottomsheet

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun AnimatedBottomSheetScreen() {
    val isPresentingBottomSheet = remember { mutableStateOf(false) }

    AnimatedBottomSheetScreenContent(
        isPresentingSheet = isPresentingBottomSheet.value,
        onShowButtonSheetClick = { isPresentingBottomSheet.value = true },
        onDismissRequest = { isPresentingBottomSheet.value = false }
    )
}

@Composable
private fun AnimatedBottomSheetScreenContent(
    isPresentingSheet: Boolean,
    onShowButtonSheetClick: () -> Unit,
    onDismissRequest: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Button(onClick = onShowButtonSheetClick) {
            Text("Animated Bottom Sheet")
        }

        AnimatedBottomSheet(
            isVisible = isPresentingSheet,
            onDismissRequest = onDismissRequest
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("This is sheet!")
                Button(onDismissRequest) {
                    Text("Close")
                }
            }
        }
    }
}

@Preview
@Composable
private fun AnimatedBottomSheetScreenPreview() {
    DemoProjectTheme {
        AnimatedBottomSheetScreenContent(
            isPresentingSheet = false,
            onShowButtonSheetClick = {},
            onDismissRequest = {}
        )
    }
}