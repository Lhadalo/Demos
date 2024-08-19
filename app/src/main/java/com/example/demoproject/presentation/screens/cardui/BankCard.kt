package com.example.demoproject.presentation.screens.cardui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoproject.R
import com.example.demoproject.presentation.theme.LatoFont
import com.example.demoproject.presentation.theme.SpacingDefaults
import com.example.demoproject.presentation.theme.spacing

@Composable
fun BankCard(
    modifier: Modifier = Modifier,
    baseColor: Color = Color(0xFF1252c8),
    cardData: CardData
) {
    val bankCardAspectRatio = 1.586f
    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(bankCardAspectRatio),
        elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
    ) {
        Box {
            BankCardBackground(baseColor = baseColor)
            BankCardNumber(cardNumber = cardData.cardNumber)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                ) {
                    BankCardLabelAndText(
                        label = stringResource(R.string.card_card_holder),
                        text = cardData.cardHolder
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.default),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                ) {
                    BankCardLabelAndText(
                        label = stringResource(R.string.card_expires),
                        text = cardData.expires
                    )
                    BankCardLabelAndText(
                        label = stringResource(R.string.card_cvv),
                        text = cardData.cvv
                    )
                }
                Text(
                    text = cardData.cvv,
                    style = TextStyle(
                        fontFamily = LatoFont,
                        fontWeight = FontWeight.W600,
                        fontStyle = FontStyle.Italic,
                        fontSize = 22.sp,
                        letterSpacing = 1.sp,
                        color = Color.White
                    ),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                )
            }
        }
    }
}

@Composable
private fun BankCardBackground(baseColor: Color) {
    val colorSaturation75 = baseColor.setSaturation(0.7f)
    val colorSaturation50 = baseColor.setSaturation(0.5f)
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .background(baseColor)
    ) {
        drawCircle(
            color = colorSaturation75,
            center = Offset(x = size.width * 0.2f, y = size.height * 0.6f),
            radius = size.minDimension * 0.85f
        )
        drawCircle(
            color = colorSaturation50,
            center = Offset(x = size.width * 0.1f, y = size.height * 0.3f),
            radius = size.minDimension * 0.75f
        )
    }
}

@Composable
private fun BankCardNumber(cardNumber: String) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = MaterialTheme.spacing.large)
    ) {
        repeat(3) {
            BankCardDotGroup()
        }
        Text(
            text = cardNumber.takeLast(4),
            style = TextStyle(
                fontFamily = LatoFont,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                letterSpacing = 1.sp,
                color = Color.White
            )
        )
    }
}

@Composable
private fun BankCardDotGroup() {
    Canvas(modifier = Modifier.width(MaterialTheme.spacing.extraLarge)) {
        val dotRadius = 4.dp.toPx()
        val spaceBetweenDots = SpacingDefaults.SMALL.dp.toPx()
        repeat(4) { i ->
            drawCircle(
                color = Color.White,
                radius = dotRadius,
                center = Offset(
                    x = i * (dotRadius * 2 + spaceBetweenDots) + dotRadius,
                    y = center.y
                )
            )
        }

    }
}

@Composable
private fun BankCardLabelAndText(label: String, text: String) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.wrapContentSize()
    ) {
        Text(
            text = label.uppercase(),
            style = TextStyle(
                fontFamily = LatoFont,
                fontWeight = FontWeight.W300,
                fontSize = 12.sp,
                letterSpacing = 1.sp,
                color = Color.White
            )
        )
        Text(
            text = text,
            style = TextStyle(
                fontFamily = LatoFont,
                fontSize = 16.sp,
                fontWeight = FontWeight.W400,
                letterSpacing = 1.sp,
                color = Color.White
            )
        )
    }
}

@Composable
@Preview
private fun BankCardUiPreview() {
    Box(Modifier.padding(MaterialTheme.spacing.default)) {
        BankCard(
            modifier = Modifier,
            baseColor = Color.Green,
            cardData = CardData.sample
        )
    }
}