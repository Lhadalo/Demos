package com.example.demoproject.strikethrough

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun StrikeThroughTextScreen() {
    val tasks = listOf(
        "Grab a coffee",
        "Find a comfy spot",
        "Write some code"
    )

    Column {
        for (task in tasks) {
            var checked by remember { mutableStateOf(false) }

            TodoItem(
                text = task,
                checked = checked,
                onCheckedChange = { isChecked -> checked = isChecked }
            )
        }
    }
}

@Composable
private fun TodoItem(
    text: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)

        AnimatedStrikethroughText(
            text = text,
            isStrikeThrough = checked,
            animateOnHide = true,
            strikethroughStyle = SpanStyle(
                color = Color.Black.copy(0.32f)
            ),
            textStyle = LocalTextStyle.current.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier.clickable(
                indication = null,
                interactionSource = MutableInteractionSource(),
                onClick = { onCheckedChange(!checked) }
            )
        )
    }
}

