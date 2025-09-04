@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.demoproject.presentation.screens.animatedbottomsheet

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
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

sealed interface SheetContent {
    data object Primary : SheetContent
    data object Secondary : SheetContent
}

@Composable
fun AnimatedBottomSheetScreen() {
    val isPresentingBottomSheet = remember { mutableStateOf(false) }
    val sheetContentState = remember { mutableStateOf<SheetContent?>(null) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { isPresentingBottomSheet.value = true }) {
                Text("Simple Bottom Sheet")
            }
            Button(onClick = { sheetContentState.value = SheetContent.Primary }) {
                Text("Data Bottom Sheet")
            }
        }

        AnimatedBottomSheet(
            isVisible = isPresentingBottomSheet.value,
            onDismissRequest = { isPresentingBottomSheet.value = false }
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("This is sheet!")
                Button(onClick = { isPresentingBottomSheet.value = false }) {
                    Text("Close")
                }
            }
        }

        AnimatedBottomSheet(
            value = sheetContentState.value,
            onDismissRequest = { sheetContentState.value = null }
        ) { sheetContent ->
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AnimatedContent(sheetContent) {
                    when (it) {
                        SheetContent.Primary -> {
                            Column {
                                Text("Primary")
                                Button(onClick = {
                                    sheetContentState.value = SheetContent.Secondary
                                }) {
                                    Text("Show Secondary")
                                }
                            }
                        }
                        SheetContent.Secondary -> {
                            Column {
                                Text("Secondary")
                                Text("Description")
                                Button(onClick = {
                                    sheetContentState.value = SheetContent.Primary
                                }) {
                                    Text("Show Primary")
                                }
                            }
                        }
                    }
                }
                Button(onClick = { sheetContentState.value = null }) {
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
        AnimatedBottomSheetScreen()
    }
}