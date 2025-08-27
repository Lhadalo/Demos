package com.example.demoproject.presentation.screens.sharedtransition.example2

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.demoproject.presentation.screens.sharedtransition.example2.data.FakeDataProvider
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.AlbumWithColor
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.SharedTransitionScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.screens.AlbumDetailScreen
import com.example.demoproject.presentation.screens.sharedtransition.example2.screens.AlbumsScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed interface AlbumsState {
    data object Loading : AlbumsState
    data class Success(val albums: List<AlbumWithColor>) : AlbumsState
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionNavHost() {
    val navController = rememberNavController()
    val albumsState = remember { mutableStateOf<AlbumsState>(AlbumsState.Loading) }

    LaunchedEffect(Unit) {
        // Simulate loading + generating palette takes a significant amount of time.
        launch(Dispatchers.Default) {
            delay(3000)
            val albumsWithColor = FakeDataProvider.getAlbums()
                .map { it.toAlbumWithColor(navController.context) }

            albumsState.value = AlbumsState.Success(albumsWithColor)
        }
    }

    SharedTransitionLayout {
        NavHost(
            navController = navController,
            startDestination = SharedTransitionScreen.Albums
        ) {
            composable<SharedTransitionScreen.Albums> {
                AlbumsScreen(
                    state = albumsState.value,
                    onAlbumClicked = { album ->
                        navController.navigate(SharedTransitionScreen.AlbumDetail(album.id))
                    },
                    animatedVisibilityScope = this
                )
            }

            composable<SharedTransitionScreen.AlbumDetail> { backStackEntry ->
                val albumId = backStackEntry.toRoute<SharedTransitionScreen.AlbumDetail>().albumId
                val albumsWithColor = albumsState.value as AlbumsState.Success
                val albumWithColor = albumsWithColor.albums.first { it.album.id == albumId }

                AlbumDetailScreen(
                    albumWithColor = albumWithColor,
                    onBackClicked = { navController.navigateUp() },
                    animatedVisibilityScope = this
                )
            }
        }
    }
}