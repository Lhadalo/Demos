package com.example.demoproject.presentation.screens.look_ahead_scope.versions

import androidx.compose.animation.core.DeferredTargetAnimation
import androidx.compose.animation.core.ExperimentalAnimatableApi
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.movableContentWithReceiverOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.LookaheadScope
import androidx.compose.ui.layout.approachLayout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.round
import com.example.demoproject.presentation.screens.look_ahead_scope.components.boxColors

private const val ANIMATION_DURATION = 500
private const val STIFFNESS = Spring.StiffnessLow
private const val DAMPING_RATIO = Spring.DampingRatioHighBouncy


@Composable
fun BoxPositionSizeAnimScreen() {
    var isInColumn by remember { mutableStateOf(false) }
    LookaheadScope {
        val boxes = remember {
            movableContentWithReceiverOf<LookaheadScope> {
                boxColors.forEach { color ->
                    Box(
                        modifier = Modifier
                            .padding(8.dp)
                            .size(if (isInColumn) 80.dp else 20.dp)
                            .clickable { isInColumn = !isInColumn }
                            .animateLayout(this)
                            .background(color, MaterialTheme.shapes.large)
                    )
                }
            }
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            if (isInColumn) {
                Column { boxes() }
            } else {
                Row { boxes() }
            }
        }
    }
}

@OptIn(ExperimentalAnimatableApi::class)
private fun Modifier.animateLayout(lookaheadScope: LookaheadScope): Modifier = composed {
    val offsetAnimation = remember { DeferredTargetAnimation(IntOffset.VectorConverter) }
    val sizeAnimation = remember { DeferredTargetAnimation(IntSize.VectorConverter) }
    val coroutineScope = rememberCoroutineScope()

    this.approachLayout(
        isMeasurementApproachInProgress = { lookaheadSize ->
            sizeAnimation.updateTarget(lookaheadSize, coroutineScope)
            return@approachLayout !sizeAnimation.isIdle
        },
        isPlacementApproachInProgress = { lookaheadCoordinates ->
            val target = with(lookaheadScope) {
                lookaheadScopeCoordinates.localLookaheadPositionOf(lookaheadCoordinates)
            }
            offsetAnimation.updateTarget(
                target = target.round(),
                coroutineScope = coroutineScope,
                animationSpec = spring(
                    dampingRatio = DAMPING_RATIO,
                    stiffness = STIFFNESS
                )
            )
            return@approachLayout !offsetAnimation.isIdle
        },
        approachMeasure = { measurable, _ ->
            val (animWidth, animHeight) = sizeAnimation.updateTarget(
                target = lookaheadSize,
                coroutineScope = coroutineScope,
                animationSpec = spring(
                    dampingRatio = DAMPING_RATIO,
                    stiffness = STIFFNESS
                )
            )
            measurable.measure(Constraints.fixed(animWidth, animHeight))
                .run {
                    layout(width, height) {
                        coordinates?.let {
                            val target = with(lookaheadScope) {
                                lookaheadScopeCoordinates.localLookaheadPositionOf(it).round()
                            }
                            val current = with(lookaheadScope) {
                                lookaheadScopeCoordinates.localPositionOf(it, Offset.Zero).round()
                            }
                            val animOffset = offsetAnimation.updateTarget(
                                target = target,
                                coroutineScope = coroutineScope,
                                animationSpec = spring(
                                    dampingRatio = DAMPING_RATIO,
                                    stiffness = STIFFNESS
                                )
                            )
                            val offsetDelta = animOffset - current
                            place(offsetDelta.x, offsetDelta.y)
                        } ?: place(0, 0)
                    }
                }
        }
    )
}