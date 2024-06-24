package com.example.demoproject.presentation.screens.animateddialog

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * A composable function that opens a dialog with a custom 3D animation and the given content.
 *
 * @param onDismiss A callback function to be executed when the dialog is dismissed.
 * @param inAnimationDuration The duration (in milliseconds) of the dialog's entry animation.
 * @param outAnimationDuration The duration (in milliseconds) of the dialog's exit animation.
 * @param properties [DialogProperties] for further customization of this dialog's behavior.
 * @param content The content to be displayed inside the dialog.
 */
@Composable
fun AnimatedDialog(
    onDismiss: () -> Unit,
    inAnimationDuration: Int = 720,
    outAnimationDuration: Int = 450,
    properties: DialogProperties = DialogProperties(),
    content: @Composable (triggerDismiss: () -> Unit) -> Unit
) {
    // Coroutine scope to handle exit animation
    val scope = rememberCoroutineScope()

    // A state to manage the animations
    var isDialogVisible by remember { mutableStateOf(false) }

    // A common animation spec which will be used among different animations
    val animationSpec = tween<Float>(
        if (isDialogVisible) inAnimationDuration else outAnimationDuration
    )

    val dialogAlpha by animateFloatAsState(
        targetValue = if (isDialogVisible) 1.0f else 0.0f,
        animationSpec = animationSpec,
        label = "dialogAlpha"
    )

    val dialogRotationX by animateFloatAsState(
        targetValue = if (isDialogVisible) 0f else -45f,
        animationSpec = animationSpec,
        label = "dialogRotationX"
    )

    val dialogScale by animateFloatAsState(
        targetValue = if (isDialogVisible) 1f else 0f,
        animationSpec = animationSpec,
        label = "dialogScale"
    )

    val dismissWithAnimation: () -> Unit = {
        scope.launch {
            // Trigger the exit animation
            isDialogVisible = false

            // Wait for completion
            delay(outAnimationDuration.toLong())

            // Trigger dialog dismiss
            onDismiss()
        }
    }

    LaunchedEffect(Unit) {
        isDialogVisible = true
    }

    Dialog(
        onDismissRequest = dismissWithAnimation,
        properties = properties
    ) {
        Box(
            modifier = Modifier
                // Apply alpha transition
                .alpha(dialogAlpha)
                // Apply scale transition
                .scale(dialogScale)
                // Apply rotation x transition
                .graphicsLayer { rotationX = dialogRotationX },
            content = {
                content(dismissWithAnimation)
            }
        )
    }
}