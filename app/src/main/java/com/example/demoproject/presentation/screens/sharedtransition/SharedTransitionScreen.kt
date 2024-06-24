package com.example.demoproject.presentation.screens.sharedtransition

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.sharedtransition.model.Recipe
import com.example.demoproject.presentation.screens.sharedtransition.model.exampleRecipes
import com.example.demoproject.presentation.screens.sharedtransition.utils.AnimatedImageWrapper
import com.example.demoproject.presentation.screens.sharedtransition.utils.getForegroundContrastColor
import com.example.demoproject.presentation.theme.sugar
import com.example.demoproject.presentation.theme.yellow

sealed class State {
    data object List : State()
    data class Details(val item: Recipe) : State()
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScreen() {
    val listState = rememberLazyListState()
    var state by remember { mutableStateOf<State>(State.List) }

    SharedTransitionLayout(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            state,
            label = "",
            contentKey = { it.javaClass },
            transitionSpec = {
                if (initialState == State.List) {
                    slideInVertically { -it } + fadeIn() togetherWith slideOutVertically { it } + fadeOut()
                } else {
                    slideInVertically { it } + fadeIn() togetherWith slideOutVertically { -it } + fadeOut()
                }
            }
        ) { item ->
            when (item) {
                State.List -> {
                    LazyColumn(
                        state = listState,
                        contentPadding = PaddingValues(vertical = 16.dp)
                    ) {
                        items(exampleRecipes) { recipe ->
                            Box(modifier = Modifier) {
                                val foreground = remember {
                                    getForegroundContrastColor(recipe.bgColor)
                                }
                                Box(
                                    modifier = Modifier
                                        .padding(16.dp)
                                        .fillMaxWidth()
                                        .height(300.dp)
                                        .background(
                                            recipe.bgColor,
                                            RoundedCornerShape(35.dp)
                                        )
                                        .clip(RoundedCornerShape(35.dp))
                                        .clickable {
                                            state = State.Details(recipe)
                                        }

                                ) {
                                    Column(
                                        Modifier
                                            .fillMaxHeight()
                                            .padding(16.dp)
                                            .padding(bottom = 16.dp)
                                            .fillMaxWidth(),
                                        verticalArrangement = Arrangement.Bottom
                                    ) {
                                        Text(
                                            text = recipe.title,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = foreground,
                                            modifier = Modifier.sharedElement(
                                                rememberSharedContentState(
                                                    key = "item-title${recipe.id}"
                                                ),
                                                this@AnimatedContent,
                                            )
                                        )

                                        Text(
                                            text = recipe.description,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = foreground,
                                            maxLines = 5,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier
                                                .padding(top = 8.dp)
                                                .sharedElement(
                                                    rememberSharedContentState(
                                                        key = "item-description${recipe.id}"
                                                    ),
                                                    this@AnimatedContent,
                                                )
                                        )
                                    }
                                }
                                AnimatedImageWrapper(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .fillMaxWidth(0.45f)
                                        .aspectRatio(1f)
                                        .padding(bottom = 16.dp)
                                ) {
                                    Box(modifier = Modifier) {
                                        Image(
                                            painter = painterResource(id = recipe.image),
                                            contentDescription = recipe.title,
                                            modifier = Modifier
                                                .sharedElement(
                                                    rememberSharedContentState(
                                                        key = "item-image${recipe.id}"
                                                    ),
                                                    this@AnimatedContent,
                                                )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                is State.Details -> {
                    val recipe = item.item
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(if (recipe.bgColor == sugar) yellow else sugar)
                    ) {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            recipe.bgColor,
                                            RoundedCornerShape(
                                                bottomStart = 35.dp,
                                                bottomEnd = 35.dp
                                            )
                                        )
                                        .height(360.dp)
                                        .fillMaxWidth()
                                        .clip(
                                            RoundedCornerShape(
                                                bottomStart = 35.dp,
                                                bottomEnd = 35.dp
                                            )
                                        )
                                        .clickable {
                                            state = State.List
                                        }
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .aspectRatio(1f)
                                            .align(Alignment.Center)
                                    ) {
                                        Image(
                                            painter = painterResource(id = recipe.image),
                                            contentDescription = recipe.title,
                                            modifier = Modifier
                                                .aspectRatio(1f)
                                                .padding(16.dp)
                                                .background(Color.Transparent, CircleShape)
                                                .sharedElement(
                                                    rememberSharedContentState(key = "item-image${recipe.id}"),
                                                    this@AnimatedContent
                                                )
                                                .fillMaxWidth()
                                        )
                                    }
                                }
                            }

                            item {
                                Text(
                                    text = recipe.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier
                                        .padding(top = 16.dp)
                                        .padding(horizontal = 16.dp)
                                        .sharedElement(
                                            rememberSharedContentState(key = "item-title${recipe.id}"),
                                            this@AnimatedContent,
                                        )
                                )
                                Text(
                                    text = recipe.description,
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier
                                        .padding(
                                            top = 8.dp, start = 16.dp, end = 32.dp
                                        )
                                        .sharedElement(
                                            rememberSharedContentState(key = "item-description${recipe.id}"),
                                            this@AnimatedContent,
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

//@OptIn(ExperimentalSharedTransitionApi::class)
//@Composable
//fun SharedTransitionScope.DetailsLayout(
//    recipe: Recipe,
//    visibilityScope: AnimatedVisibilityScope) {
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(if (recipe.bgColor == sugar) yellow else sugar)
//    ) {
//        LazyColumn(modifier = Modifier.fillMaxSize()) {
//            item {
//                Box(
//                    modifier = Modifier
//                        .background(
//                            recipe.bgColor,
//                            RoundedCornerShape(
//                                bottomStart = 35.dp,
//                                bottomEnd = 35.dp
//                            )
//                        )
//                        .height(360.dp)
//                        .fillMaxWidth()
//                        .clip(
//                            RoundedCornerShape(
//                                bottomStart = 35.dp,
//                                bottomEnd = 35.dp
//                            )
//                        )
//                        .clickable {
//                            state = Screen.List
//                        }
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .aspectRatio(1f)
//                            .align(Alignment.Center)
//                    ) {
//                        Image(
//                            painter = painterResource(id = recipe.image),
//                            contentDescription = recipe.title,
//                            modifier = Modifier
//                                .aspectRatio(1f)
//                                .padding(16.dp)
//                                .background(Color.Transparent, CircleShape)
//                                .sharedElement(
//                                    rememberSharedContentState(key = "item-image${recipe.id}"),
//                                    visibilityScope
//                                )
//                                .fillMaxWidth()
//                        )
//                    }
//                }
//            }
//
//            item {
//                Text(
//                    text = recipe.title,
//                    style = MaterialTheme.typography.titleLarge,
//                    modifier = Modifier
//                        .padding(top = 16.dp)
//                        .padding(horizontal = 16.dp)
//                        .sharedElement(
//                            rememberSharedContentState(key = "item-title${recipe.id}"),
//                            visibilityScope
//                        )
//                )
//                Text(
//                    text = recipe.description,
//                    style = MaterialTheme.typography.bodyLarge,
//                    modifier = Modifier
//                        .padding(
//                            top = 8.dp, start = 16.dp, end = 32.dp
//                        )
//                        .sharedElement(
//                            rememberSharedContentState(key = "item-description${recipe.id}"),
//                            visibilityScope
//                        )
//                )
//            }
//        }
//    }
//}
