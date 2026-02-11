package com.example.demoproject.presentation.screens.shadow

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.example.demoproject.util.conditional

@Composable
fun DropShadowBox(
    config: ShadowConfig,
    modifier: Modifier = Modifier,
    showProperties: Boolean = false,
    size: DpSize = DpSize(200.dp, 200.dp),
    onClick: () -> Unit = {}
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val showShadow = isPressed || config.isShadowEnabled

    val currentRadius = config.animateCurrentRadius(showShadow)
    val currentSpread = config.animateCurrentSpread(showShadow)
    val currentOffsetX = config.animateCurrentOffsetX(showShadow)
    val currentOffsetY = config.animateCurrentOffsetY(showShadow)
    val currentAlpha = config.animateCurrentAlpha(showShadow)

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .conditional(!config.innerShadow) {
                dropShadow(MaterialTheme.shapes.medium) {
                    radius = currentRadius
                    spread = currentSpread
                    offset = Offset(currentOffsetX, currentOffsetY)
                    alpha = currentAlpha
                }
            }
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = MaterialTheme.shapes.medium
            )
            .conditional(config.innerShadow) {
                innerShadow(MaterialTheme.shapes.medium) {
                    radius = currentRadius
                    spread = currentSpread
                    offset = Offset(currentOffsetX, currentOffsetY)
                    alpha = currentAlpha
                }
            }
            .clickable(
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null
            )
    ) {
        if (showProperties) {
            Column {
                Text(
                    text = rememberFormattedFloat("Radius", config.currentRadius),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = rememberFormattedFloat("Spread", config.currentSpread),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = rememberFormattedFloat("Offset X", config.currentOffsetX),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = rememberFormattedFloat("Offset Y", config.currentOffsetY),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = rememberFormattedFloat("Alpha", config.currentAlpha),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Composable
private fun rememberFormattedFloat(label: String, value: Float): String {
    return remember(value) {
        derivedStateOf { "$label: %.1f".format(value) }
    }.value
}