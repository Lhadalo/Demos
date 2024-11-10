package com.example.demoproject.presentation.screens.strikethrough

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import com.example.demoproject.R

@Composable
fun StrikeThroughTextScreen() {
    val tasks = listOf(
        stringResource(R.string.grab_a_coffee),
        stringResource(R.string.find_a_comfy_spot),
        stringResource(R.string.write_some_code),
        stringResource(R.string.question_marks),
        stringResource(R.string.profit)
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
            strikethroughStyle = SpanStyle(color = MaterialTheme.colorScheme.onSurface.copy(0.32f)),
            textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
            modifier = Modifier.clickable(
                indication = null,
                interactionSource = null,
                onClick = { onCheckedChange(!checked) }
            )
        )
    }
}

