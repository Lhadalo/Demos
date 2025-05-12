package com.example.demoproject.presentation.screens.look_ahead_scope.versions

import androidx.compose.animation.core.DeferredTargetAnimation
import androidx.compose.animation.core.ExperimentalAnimatableApi
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.LookaheadScope
import androidx.compose.ui.layout.approachLayout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.round

val attributeColors = listOf(
    Color(0xFFFF928D),
    Color(0xFFFFDB8D),
    Color(0xFFA7E5FF),
    Color(0xFFB6E67F)
)

@Composable
fun ContainerTransformScreen() {
    var isExpanded by remember { mutableStateOf(false) }

    LookaheadScope {
        val headerImage = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier> { modifier ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .then(modifier)
                        .drawBehind {
                            drawCircle(Color(0xFF949494))
                        }
                )
            }
        }
        val headerTitle = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier> { modifier ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .then(modifier)
                        .graphicsLayer {
                            clip = true
                            shape = RoundedCornerShape(100)
                        }
                        .background(Color(0xFFACACAC))
                )
            }
        }
        val headerSubtitle = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier> { modifier ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .then(modifier)
                        .graphicsLayer {
                            clip = true
                            shape = RoundedCornerShape(100)
                        }
                        .background(Color(0xFFC2C2C2))
                )
            }
        }

        val headerContainer = remember {
            movableContentWithReceiverOf<LookaheadScope, @Composable () -> Unit> { content ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .padding(16.dp)
                        .graphicsLayer {
                            clip = true
                            shape = RoundedCornerShape(10)
                        }
                        .background(Color(0xFFE7E7E7)),
                    content = { content() }
                )
            }
        }
        val attributes = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier, @Composable () -> Unit> { modifier, content ->
                attributeColors.forEach { color ->
                    Box(
                        Modifier
                            .animateLayout(this@LookaheadScope)
                            .graphicsLayer {
                                clip = true
                                shape = RoundedCornerShape(10)
                            }
                            .background(color)
                            .then(modifier)
                    ) {
                        content()
                    }
                }
            }
        }
        // TODO: This makes everything crash
        val attributeImage = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier> { modifier ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .size(64.dp)
                        .drawBehind {
                            drawCircle(Color(0x99FFFFFF))
                        }
                )
            }
        }
        val attributeTitle = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier> { modifier ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .then(modifier)
                        .graphicsLayer {
                            clip = true
                            shape = RoundedCornerShape(100)
                        }
                        .background(Color(0x99FFFFFF))
                )
            }
        }
        val attributeSubtitle = remember {
            movableContentWithReceiverOf<LookaheadScope, Modifier> { modifier ->
                Box(
                    modifier = Modifier
                        .animateLayout(this@LookaheadScope)
                        .then(modifier)
                        .graphicsLayer {
                            clip = true
                            shape = RoundedCornerShape(100)
                        }
                        .background(Color(0x99FFFFFF))
                )
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .clickable { isExpanded = !isExpanded }
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(if (isExpanded) 1f else 4f),
                    contentAlignment = if (isExpanded) Alignment.TopStart else Alignment.Center
                ) {
                    if (isExpanded) {
                        headerContainer {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                headerImage(Modifier.size(48.dp))
                                Spacer(Modifier.width(16.dp))
                                Column {
                                    headerTitle(
                                        Modifier
                                            .height(20.dp)
                                            .width(280.dp)
                                    )
                                    Spacer(Modifier.height(16.dp))
                                    headerSubtitle(
                                        Modifier
                                            .height(20.dp)
                                            .width(172.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        headerContainer {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                headerImage(Modifier.size(120.dp))
                                Spacer(Modifier.height(32.dp))
                                headerTitle(
                                    Modifier
                                        .height(24.dp)
                                        .width(280.dp)
                                )
                                Spacer(Modifier.height(16.dp))
                                headerSubtitle(
                                    Modifier
                                        .height(24.dp)
                                        .width(172.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalAnimatableApi::class)
private fun Modifier.animateLayout(lookaheadScope: LookaheadScope): Modifier = composed {
    val sizeAnim = remember { DeferredTargetAnimation(IntSize.VectorConverter) }
    val offsetAnim = remember { DeferredTargetAnimation(IntOffset.VectorConverter) }
    val coroutineScope = rememberCoroutineScope()

    this.approachLayout(
        isMeasurementApproachInProgress = { lookaheadSize ->
            sizeAnim.updateTarget(lookaheadSize, coroutineScope, tween(1000))
            !sizeAnim.isIdle
        },
        isPlacementApproachInProgress = { lookaheadCoordinates ->
            val target = with(lookaheadScope) {
                lookaheadScopeCoordinates.localLookaheadPositionOf(lookaheadCoordinates).round()
            }
            offsetAnim.updateTarget(target, coroutineScope, tween(1000))
            !offsetAnim.isIdle
        },
        approachMeasure = { measurable, _ ->
            val animationSize = sizeAnim.updateTarget(lookaheadSize, coroutineScope)
            measurable.measure(Constraints.fixed(animationSize.width, animationSize.height)).run {
                layout(width, height) {
                    coordinates?.let { layoutCoordinates ->
                        val targetOffset = with(lookaheadScope) {
                            lookaheadScopeCoordinates.localLookaheadPositionOf(layoutCoordinates)
                                .round()
                        }
                        val animationOffset = offsetAnim.updateTarget(targetOffset, coroutineScope)
                        val currentOffset = with(lookaheadScope) {
                            lookaheadScopeCoordinates.localPositionOf(
                                layoutCoordinates,
                                Offset.Zero
                            ).round()
                        }

                        val offsetDelta = animationOffset - currentOffset
                        place(offsetDelta.x, offsetDelta.y)
                    } ?: place(0, 0)
                }
            }

        }
    )
}