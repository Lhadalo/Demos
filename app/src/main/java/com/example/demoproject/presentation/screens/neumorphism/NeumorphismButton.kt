package com.example.demoproject.presentation.screens.neumorphism

import android.R.attr.fontWeight
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.ColorUtils
import com.example.demoproject.presentation.theme.DemoProjectTheme

@Composable
fun NeumorphismButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    baseColor: Color = Color(0xffe5e5e5)
) {
    val darkenedBaseColor = remember { darkenColor(baseColor, 0.08f) }

    val shape = RoundedCornerShape(50)
    val width = 200.dp
    val height = 72.dp

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val offset by animateIntAsState(if (isPressed) 5 else 30)
    val blur by animateDpAsState(if (isPressed) 4.dp else 10.dp)

    Box(
        Modifier
            .fillMaxWidth()
            .height(height)
            .offset { IntOffset(0, -offset + 7) }
            .blur(blur, edgeTreatment = BlurredEdgeTreatment.Unbounded)
            .background(Color.White.copy(alpha = .6f), shape)
    )

    Box(
        Modifier
            .fillMaxWidth()
            .height(height)
            .offset { IntOffset(0, offset) }
            .blur(blur, edgeTreatment = BlurredEdgeTreatment.Unbounded)
            .background(Color.Black.copy(alpha = .13f), shape)
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        baseColor,
                        darkenedBaseColor
                    )
                ),
                shape = shape
            )
            .background(
                color = baseColor,
                shape = shape
            )
            .border(
                width = 2.dp,
                shape = shape,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White,
                        Color.Black.copy(alpha = .15f)
                    )
                )
            )
            .clickable(
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null
            )
    ) {
        Text(
            text = "Click me".uppercase(),
            color = Color(0x6A000000),
            style = MaterialTheme.typography.titleLarge,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview
@Composable
private fun NeumorphismButtonPreview() {
    DemoProjectTheme() {
        val background = Color(0xFFF6F5F0)

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(16.dp)
        ) {
            NeumorphismButton(
                text = "Click me",
                onClick = {},
                baseColor = background
            )
        }
    }
}

private fun darkenColor(color: Color, amount: Float): Color {
    val hsl = FloatArray(3)
    ColorUtils.colorToHSL(color.toArgb(), hsl)

    // hsl[2] is Lightness (0.0 to 1.0)
    // We reduce it to make it darker
    hsl[2] = (hsl[2] - amount).coerceIn(0f, 1f)

    return Color(ColorUtils.HSLToColor(hsl))
}