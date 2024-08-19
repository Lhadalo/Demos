package com.example.demoproject.presentation.screens.animatedarrow

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.spacing
import kotlinx.coroutines.delay

@Composable
fun AnimatedArrowScreen() {
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(500)
        isVisible = true
    }

    Box(modifier = Modifier.padding(MaterialTheme.spacing.default)) {
        AnimatedArrowPointer(
            modifier = Modifier.size(200.dp),
            color = MaterialTheme.colorScheme.primary,
            isVisible = isVisible
        )
    }
}



