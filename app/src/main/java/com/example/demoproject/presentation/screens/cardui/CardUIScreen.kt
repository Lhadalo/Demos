package com.example.demoproject.presentation.screens.cardui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.demoproject.presentation.theme.spacing

@Composable
fun CardUIScreen() {
    Box(modifier = Modifier.padding(MaterialTheme.spacing.default)) {
        BankCard(cardData = CardData.sample)
    }
}


