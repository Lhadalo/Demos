package com.example.demoproject.circularindicator

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.example.demoproject.core.extensions.formatDecimals
import com.example.demoproject.core.extensions.percentageOf

@Composable
fun CircularIndicator(
    value: Float,
    maxValue: Float,
    valueDecimals: Int = 0,
    unitLabel: String? = null,
    unitLabelStyle: TextStyle = MaterialTheme.typography.bodyMedium,
    bottomLabel: String? = null,
    bottomLabelStyle: TextStyle = MaterialTheme.typography.labelLarge,
    strokeWidth: Float = 50f,
    backgroundIndicatorColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
    foregroundIndicatorColor: Color = MaterialTheme.colorScheme.primary
) {
    var allowedValue by rememberSaveable { mutableFloatStateOf(0f) }
    LaunchedEffect(value) {
        allowedValue =
            if (value < 0f) 0f
            else if (value > maxValue) maxValue
            else value
    }
    val sweepAngle by animateFloatAsState(
        targetValue = (3.6f * allowedValue.percentageOf(maxValue)),
        animationSpec = tween(1000),
        label = "sweep angle"
    )
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(100.dp)
                .drawBehind {
                    backgroundIndicator(
                        color = backgroundIndicatorColor,
                        strokeWidth = strokeWidth
                    )
                    foregroundIndicator(
                        sweepAngle = sweepAngle,
                        color = foregroundIndicatorColor,
                        strokeWidth = strokeWidth
                    )
                }
        ) {
            if (unitLabel != null) {
                val formattedValue = remember(allowedValue) {
                    String.format(
                        "%s %s",
                        allowedValue.formatDecimals(valueDecimals),
                        unitLabel
                    )
                }
                Text(
                    text = formattedValue,
                    style = unitLabelStyle
                )
            }
        }
        if (bottomLabel != null) {
            Text(
                text = bottomLabel.uppercase(),
                style = bottomLabelStyle,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

private fun DrawScope.backgroundIndicator(
    color: Color,
    strokeWidth: Float
) {
    drawArc(
        color = color,
        startAngle = 270f,
        sweepAngle = 360f,
        useCenter = false,
        style = Stroke(
            width = strokeWidth,
            cap = StrokeCap.Butt
        )
    )
}

private fun DrawScope.foregroundIndicator(
    sweepAngle: Float,
    color: Color,
    strokeWidth: Float
) {
    drawArc(
        color = color,
        startAngle = 270f,
        sweepAngle = sweepAngle,
        useCenter = false,
        style = Stroke(
            width = strokeWidth,
            cap = StrokeCap.Round
        )
    )
}

