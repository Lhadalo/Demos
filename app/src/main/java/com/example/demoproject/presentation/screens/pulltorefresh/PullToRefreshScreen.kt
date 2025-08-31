@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.demoproject.presentation.screens.pulltorefresh

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.theme.DemoProjectTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun PullToRefreshScreen() {
    PullToRefreshScreenContent(
        items = List(100) { it }
    )
}

@Composable
private fun PullToRefreshScreenContent(
    items: List<Int>
) {
    val scope = rememberCoroutineScope()
    val isLoading = remember { mutableStateOf(false) }
    val state = rememberPullToRefreshState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
            .pullToRefresh(
                isRefreshing = isLoading.value,
                state = state,
                threshold = 150.dp,
                onRefresh = {
                    scope.launch {
                        isLoading.value = true
                        delay(3000)
                        isLoading.value = false
                    }
                }
            )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height((state.distanceFraction * 100).roundToInt().dp)
        ) {
            if (isLoading.value) {
                CircularProgressIndicator()
            } else {
                CircularProgressIndicator(
                    progress = { state.distanceFraction },
                    trackColor = Color.Transparent
                )
            }
        }
        LazyColumn {
            items(items) { item ->
                Text(
                    text = "Item $item",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFF)
@Composable
private fun PullToRefreshScreenPreview() {
    DemoProjectTheme {
        PullToRefreshScreenContent(
            items = List(100) { it }
        )
    }
}