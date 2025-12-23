package com.example.demoproject.presentation.screens.disclosure

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DisclosureDemoScreen() {
    val state = rememberDisclosureState(initial = true)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = { state.toggle() }) {
                Text("Toggle")
            }
            Button(onClick = { state.open() }) {
                Text("Open")
            }
            Button(onClick = { state.close() }) {
                Text("Close")
            }
        }
        DisclosureItem(
            state = state,
            header = if (state.isOpen) "Collapse" else "Expand",
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Eiusmod elit elit minim fugiat ut ad ullamco duis ut laboris et officia sunt eu. Occaecat ad sit elit. Sunt deserunt aliquip fugiat tempor sit occaecat dolore aliqua do esse velit. Excepteur commodo irure nostrud amet labore incididunt sint occaecat elit et reprehenderit incididunt.")
        }

    }
}