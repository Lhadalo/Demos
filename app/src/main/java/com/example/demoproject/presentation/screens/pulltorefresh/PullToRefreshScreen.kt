@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.demoproject.presentation.screens.pulltorefresh

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demoproject.presentation.theme.DemoProjectTheme
import kotlin.math.roundToInt

@Composable
fun PullToRefreshScreen(viewModel: PullToRefreshViewModel = viewModel()) {
    PullToRefreshScreenContent(
        items = viewModel.items,
        isLoading = viewModel.isLoading,
        onRefreshAction = {
            viewModel.refreshItems()
        }
    )
}

@Composable
private fun PullToRefreshScreenContent(
    items: List<Item>,
    isLoading: Boolean,
    onRefreshAction: () -> Unit
) {
    val refreshState = rememberPullToRefreshState()
    val listState = rememberLazyListState()

    LaunchedEffect(items.size) {
        listState.scrollToItem(0)
        Log.d("TestHej", items.size.toString())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .pullToRefresh(
                isRefreshing = isLoading,
                state = refreshState,
                threshold = 150.dp,
                onRefresh = onRefreshAction
            )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height((refreshState.distanceFraction * 100).roundToInt().dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator()
            } else {
                CircularProgressIndicator(
                    progress = { refreshState.distanceFraction },
                    trackColor = Color.Transparent
                )
            }
        }
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(items, key = { it.id }) { item ->
                Text(
                    text = "Item ${item.value}",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview()
@Composable
private fun PullToRefreshScreenPreview() {
    DemoProjectTheme {
        PullToRefreshScreenContent(
            items = List(100) { Item(it) },
            isLoading = true,
            onRefreshAction = {}
        )
    }
}