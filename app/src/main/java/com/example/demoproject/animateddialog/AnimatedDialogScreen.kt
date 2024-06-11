package com.example.demoproject.animateddialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AnimatedDialogScreen() {
    var isShowingDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { isShowingDialog = true }) {
            Text(text = "Open Dialog")
        }

        if (isShowingDialog) {
            AnimatedDialog(
                onDismiss = { isShowingDialog = false }
            ) { triggerDismiss ->
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            text = "\uD83D\uDE3A Cat Alert Dialog \uD83D\uDE3A",
                            color = MaterialTheme.colorScheme.contentColorFor(MaterialTheme.colorScheme.surface),
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Please show your appreciation for all cats by pressing the button.",
                            color = MaterialTheme.colorScheme.contentColorFor(MaterialTheme.colorScheme.surface),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(Modifier.height(16.dp))

                        TextButton(
                            onClick = { triggerDismiss() },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Meow")
                        }
                    }
                }
            }
        }
    }
}


@Preview
@Composable
private fun AnimatedDialogScreenPreview() {
    AnimatedDialogScreen()
}