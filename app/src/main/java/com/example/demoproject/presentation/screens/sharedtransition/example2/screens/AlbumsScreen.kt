@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.demoproject.presentation.screens.sharedtransition.example2.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoproject.presentation.screens.sharedtransition.example2.AlbumsState
import com.example.demoproject.presentation.screens.sharedtransition.example2.data.FakeDataProvider
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.Album
import com.example.demoproject.presentation.theme.DemoProjectTheme
import com.example.demoproject.presentation.theme.albumBoundsTransform
import com.example.demoproject.presentation.theme.shimmerable

@Composable
fun SharedTransitionScope.AlbumsScreen(
    state: AlbumsState,
    onAlbumClicked: (Album) -> Unit,
    animatedVisibilityScope: AnimatedVisibilityScope,
    modifier: Modifier = Modifier
) {
    val placeholderAlbums = remember { FakeDataProvider.getAlbums() }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
    ) {
        when (state) {
            AlbumsState.Loading -> {
                items(placeholderAlbums, key = { it.id }) { fakeAlbum ->
                    AlbumItem(
                        album = fakeAlbum,
                        onAlbumClicked = {},
                        modifier = Modifier
                            .shimmerable(enabled = true)
                    )
                }
            }
            is AlbumsState.Success -> {
                items(state.albums, key = { it.album.id }) { item ->
                    AlbumItem(
                        album = item.album,
                        onAlbumClicked = onAlbumClicked,
                        modifier = Modifier
                            .sharedElement(
                                sharedContentState = rememberSharedContentState(item.album.id),
                                animatedVisibilityScope = animatedVisibilityScope,
                                boundsTransform = albumBoundsTransform
                            )
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun AlbumsScreenPreview() {
    val albums = FakeDataProvider.getAlbumsWithColor()
    DemoProjectTheme {
        SharedTransitionLayout {
            AnimatedVisibility(true) {
                AlbumsScreen(
                    state = AlbumsState.Success(albums),
                    onAlbumClicked = {},
                    animatedVisibilityScope = this
                )
            }
        }
    }
}

// region AlbumItem
@Composable
private fun AlbumItem(
    album: Album,
    onAlbumClicked: (Album) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Image(
            painter = painterResource(album.cover),
            contentDescription = album.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .aspectRatio(1f)
                .clip(MaterialTheme.shapes.medium)
                .clickable(onClick = { onAlbumClicked(album) })
        )
    }
}

@Preview
@Composable
private fun AlbumItemPreview() {
    val album = FakeDataProvider.getAlbums().first()
    DemoProjectTheme {
        AlbumItem(
            album = album,
            onAlbumClicked = {}
        )
    }
}
// endregion AlbumItem