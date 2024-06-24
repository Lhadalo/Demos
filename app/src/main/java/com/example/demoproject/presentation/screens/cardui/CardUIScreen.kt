package com.example.demoproject.presentation.screens.cardui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.demoproject.R

@Composable
fun CardUIScreen() {
    Box(modifier = Modifier.padding(16.dp)) {
        BankCard(cardData = CardData.sample)
    }
}


