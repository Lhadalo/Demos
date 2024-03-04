package com.example.demoproject.screens.strikethrough

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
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

@Composable
private fun AnimatedStrikethroughText(
    text: String,
    modifier: Modifier = Modifier,
    isStrikeThrough: Boolean = true,
    animateOnHide: Boolean = true,
    spec: AnimationSpec<Int> = tween(text.length * 15, easing = FastOutSlowInEasing),
    strikethroughStyle: SpanStyle = SpanStyle(),
    textStyle: TextStyle = LocalTextStyle.current
) {
    var textToDisplay by remember { mutableStateOf(AnnotatedString(text)) }
    val strikeThroughLength = remember {
        Animatable(initialValue = 0, typeConverter = Int.VectorConverter)
    }

    LaunchedEffect(strikeThroughLength.value) {
        textToDisplay = text.buildStrikethrough(
            strikeThroughLength = strikeThroughLength.value,
            style = strikethroughStyle
        )
    }

    LaunchedEffect(isStrikeThrough) {
        when {
            isStrikeThrough -> strikeThroughLength.animateTo(text.length, spec)
            !isStrikeThrough && animateOnHide -> strikeThroughLength.animateTo(0, spec)
            else -> strikeThroughLength.snapTo(0)
        }
    }

    LaunchedEffect(text) {
        when {
            isStrikeThrough && text.length == strikeThroughLength.value -> {
                textToDisplay =
                    text.buildStrikethrough(strikeThroughLength.value, strikethroughStyle)
            }

            isStrikeThrough && text.length != strikeThroughLength.value -> {
                strikeThroughLength.snapTo(text.length)
            }
        }
    }

    Text(
        text = textToDisplay,
        modifier = modifier,
        style = textStyle
    )
}

private fun String.buildStrikethrough(
    strikeThroughLength: Int,
    style: SpanStyle
) = buildAnnotatedString {
    append(this@buildStrikethrough)
    val strikethroughStyle = style.copy(textDecoration = TextDecoration.LineThrough)
    addStyle(strikethroughStyle, 0, strikeThroughLength)
}