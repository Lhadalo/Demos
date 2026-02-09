package com.example.demoproject.presentation.screens.sharedtransition.example2

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.demoproject.presentation.screens.sharedtransition.example2.data.FakeDataProvider
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.AlbumWithColor
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.SharedTransitionScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.screens.AlbumDetailScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.screens.AlbumsScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

sealed interface AlbumsState {
    data object Loading : AlbumsState
    data class Success(val albums: List<AlbumWithColor>) : AlbumsState
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionNavHost() {
    val backStack = rememberNavBackStack(SharedTransitionScreen.Albums)
    val albumsState = remember { mutableStateOf<AlbumsState>(AlbumsState.Loading) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        // Generating palette takes a significant amount of time.
        launch(Dispatchers.Default) {
            val albumsWithColor = FakeDataProvider.getAlbums()
                .map { it.toAlbumWithColor(context) }

            albumsState.value = AlbumsState.Success(albumsWithColor)
        }
    }

    SharedTransitionLayout {
        NavDisplay(
            backStack = backStack,
            entryProvider = entryProvider {
                entry<SharedTransitionScreen.Albums> {
                    AlbumsScreen(
                        state = albumsState.value,
                        onAlbumClicked = { album ->
                            backStack.add(SharedTransitionScreen.AlbumDetail(album.id))
                        }
                    )
                }
                entry<SharedTransitionScreen.AlbumDetail> { entry ->
                    val albumId = entry.albumId
                    val albumsWithColor = albumsState.value as AlbumsState.Success
                    val albumWithColor = albumsWithColor.albums.first { it.album.id == albumId }
                    AlbumDetailScreen(
                        albumWithColor = albumWithColor,
                        onBackClicked = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}