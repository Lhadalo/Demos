package com.example.demoproject.presentation.screens.strikethrough

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration

@Composable
fun AnimatedStrikethroughText(
    text: String,
    isStrikeThrough: Boolean,
    modifier: Modifier = Modifier,
    animateOnHide: Boolean = true,
    spec: AnimationSpec<Int> = tween(text.length * 10, easing = FastOutSlowInEasing),
    strikethroughStyle: SpanStyle = SpanStyle(),
    textStyle: TextStyle = LocalTextStyle.current
) {
    var textToDisplay: AnnotatedString by remember { mutableStateOf(AnnotatedString(text)) }
    val strikeThroughLength: Animatable<Int, AnimationVector1D> = remember {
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
    addStyle(strikethroughStyle, start = 0, end = strikeThroughLength)
}