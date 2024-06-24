package com.example.demoproject.presentation.screens.animatedarrow

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.atan2

@Composable
fun AnimatedArrowPointer(
    modifier: Modifier,
    color: Color,
    isVisible: Boolean = true,
    strokeWidth: Dp = 2.dp,
    pointerSize: Dp = 12.dp,
    dashLength: Dp? = 4.dp,
    strokeCap: StrokeCap = StrokeCap.Round,
    pointerShape: Shape = SimpleArrowShape,
    animationSpec: AnimationSpec<Float> = tween(3000),
) {
    // Define an Animatable for the animation progress value
    val pathCompletion = remember { Animatable(0f) }

    // Launch the animation based on the visibility state change
    LaunchedEffect(isVisible) {
        if (isVisible) {
            // Animate path
            pathCompletion.animateTo(1f, animationSpec)
        } else {
            // Stop animation
            pathCompletion.snapTo(0f)
        }
    }

    // Draw the arrow pointer on the canvas
    Canvas(
        modifier = modifier.aspectRatio(0.6f)
    ) {
        // Create the path for the arrow based on the canvas size
        val arrowPath = createArrowPath(size.width, size.height)

        // Measure the path to get its length and segment information
        val pathMeasure = PathMeasure().apply {
            setPath(arrowPath, false)
        }

        // Create a path segment based on the current animation progress
        val pathSegment = Path()
        val stopDistance = pathCompletion.value * pathMeasure.length
        pathMeasure.getSegment(0f, stopDistance, pathSegment, true)

        // Draw the current segment of the arrow path with the specified properties
        drawPathSegment(
            path = pathSegment,
            color = color,
            strokeWidth = strokeWidth,
            strokeCap = strokeCap,
            dashLength = dashLength
        )

        // If the path has been drawn to some extent, draw the arrowhead
        if (pathCompletion.value > 0f) {
            drawPointerHead(pathMeasure, stopDistance, pointerSize, color, pointerShape)
        }
    }
}

private fun createArrowPath(width: Float, height: Float): Path {
    return Path().apply {
        moveTo(width * 0.2f, 0f)
        // First curve
        cubicTo(
            x1 = 0f, y1 = height * 0.25f, // Control point
            x2 = width * 0.1f, y2 = height * 0.7f, // Control point
            x3 = width * 0.65f, y3 = height * 0.6f // End point
        )
        // Second curve
        cubicTo(
            x1 = width, y1 = height * 0.5f, // Control point
            x2 = width * 0.48f, y2 = height * 0.2f, // Control point
            x3 = width * 0.3f, y3 = height * 0.5f // End point
        )
        // Third curve
        cubicTo(
            x1 = width * 0.2f, y1 = height * 0.7f, // Control point
            x2 = width * 0.5f, y2 = height, // Control point
            x3 = width, y3 = height // End point
        )
    }
}

fun DrawScope.drawPathSegment(
    path: Path,
    color: Color,
    strokeWidth: Dp,
    strokeCap: StrokeCap,
    dashLength: Dp? = null
) {
    drawPath(
        path = path,
        color = color,
        style = Stroke(
            width = strokeWidth.toPx(),
            cap = strokeCap,
            // To draw dashed strokes
            pathEffect = dashLength?.let { dash ->
                PathEffect.dashPathEffect(
                    floatArrayOf(dash.toPx(), dash.toPx())
                )
            }
        )
    )
}

fun DrawScope.drawPointerHead(
    pathMeasure: PathMeasure,
    stopDistance: Float,
    pointerSize: Dp,
    color: Color,
    pointerShape: Shape
) {
    // Calculate the point and tangent at the specified distance
    val headPoint = pathMeasure.getPosition(stopDistance)
    val tangent = pathMeasure.getTangent(stopDistance)

    // Calculate the rotation angle of the arrowhead based on the tangent
    val rotationAngle =
        atan2(tangent.y.toDouble(), tangent.x.toDouble()).toFloat() / Math.PI.toFloat()

    // Define the size and outline of the arrowhead
    val headSize = Size(pointerSize.toPx(), pointerSize.toPx())
    val headOutline = pointerShape.createOutline(headSize, layoutDirection, this)

    // Translate and rotate the canvas to position and orient the arrowhead
    translate(headPoint.x - (headSize.width / 2), headPoint.y - (headSize.height / 2)) {
        rotate(rotationAngle, pivot = headSize.center) {
            // Draw the arrowhead outline
            drawOutline(headOutline, color = color)
        }
    }
}