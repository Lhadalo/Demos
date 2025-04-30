package com.example.demoproject.presentation.screens.permission.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RationaleDialog(
    rationals: List<String>,
    onRetry: () -> Unit
) {
        BasicAlertDialog(onDismissRequest = {}) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(MaterialTheme.spacing.medium)
            ) {
                Text(
                    text = "Access Denied",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.height(MaterialTheme.spacing.small))

                rationals.forEachIndexed { index, item ->
                    Text(
                        text = "${index + 1}) $item",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                Spacer(Modifier.height(MaterialTheme.spacing.default))

                TextButton(
                    onClick = onRetry,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Grant Permission")
                }
            }
        }
    }
}