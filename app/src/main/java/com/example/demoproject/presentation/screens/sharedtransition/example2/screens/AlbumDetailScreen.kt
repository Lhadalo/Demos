package com.example.demoproject.presentation.screens.sharedtransition.example2.screens

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.graphics.res.animatedVectorResource
import androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter
import androidx.compose.animation.graphics.vector.AnimatedImageVector
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.ui.LocalNavAnimatedContentScope
import com.example.demoproject.R
import com.example.demoproject.presentation.screens.sharedtransition.example2.data.FakeDataProvider
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.AlbumColor
import com.example.demoproject.presentation.screens.sharedtransition.example2.model.AlbumWithColor
import com.example.demoproject.presentation.theme.DemoProjectSharedTransitionThemeWrapper
import com.example.demoproject.presentation.theme.DemoProjectTheme
import com.example.demoproject.presentation.theme.albumBoundsTransform
import com.example.demoproject.presentation.theme.animateOffsetWithFade

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.AlbumDetailScreen(
    albumWithColor: AlbumWithColor, // Just for trying out
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedVisibilityScope = LocalNavAnimatedContentScope.current
    val isPlaying = remember { mutableStateOf(false) }
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(albumWithColor.color.background)
            .sharedElement(
                sharedContentState = rememberSharedContentState(albumWithColor.album.id),
                animatedVisibilityScope = animatedVisibilityScope,
                boundsTransform = albumBoundsTransform
            ),
        content = {
            AlbumDetailScreenContent(
                albumWithColor = albumWithColor,
                onAlbumUpClicked = onBackClicked,
                isPlaying = isPlaying.value,
                onPlayButtonClicked = {
                    isPlaying.value = !isPlaying.value
                }
            )
        }
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.AlbumDetailScreenContent(
    albumWithColor: AlbumWithColor,
    onAlbumUpClicked: () -> Unit,
    isPlaying: Boolean,
    onPlayButtonClicked: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(bottom = 16.dp)
    ) {
        // Cover
        AlbumDetailCover(
            cover = painterResource(albumWithColor.album.cover),
            onUpClicked = onAlbumUpClicked
        )

        // Play Header
        PlayHeader(
            title = albumWithColor.album.title,
            subtitle = albumWithColor.album.authorAndYear,
            isPlaying = isPlaying,
            onPlayButtonClicked = onPlayButtonClicked,
            color = albumWithColor.color,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .animateOffsetWithFade(delayMillis = 100)
        )

        // About Description
        AlbumDetailDescription(
            description = albumWithColor.album.description,
            color = albumWithColor.color,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 8.dp)
                .animateOffsetWithFade(delayMillis = 200)
        )
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun AlbumDetailScreenContentPreview() {
    val albumWithColor = FakeDataProvider.getAlbums().first().toAlbumWithColor()
    DemoProjectSharedTransitionThemeWrapper {
        AlbumDetailScreenContent(
            albumWithColor = albumWithColor,
            onAlbumUpClicked = {},
            isPlaying = false,
            onPlayButtonClicked = {}
        )
    }
}

// region Cover
@Composable
private fun AlbumDetailCover(
    cover: Painter,
    onUpClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Image(
            painter = cover,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
                .clip(MaterialTheme.shapes.medium)
        )

        IconButton(
            onClick = onUpClicked,
            colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White),
            modifier = Modifier.padding(10.dp)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.arrow_back),
                contentDescription = null
            )
        }
    }
}

@Preview
@Composable
private fun AlbumDetailCoverPreview() {
    val album = FakeDataProvider.getAlbums().first()
    DemoProjectTheme {
        AlbumDetailCover(
            cover = painterResource(album.cover),
            onUpClicked = {}
        )
    }
}
// endregion Cover

// region Play Header
@Composable
fun PlayHeader(
    title: String,
    subtitle: String,
    isPlaying: Boolean,
    onPlayButtonClicked: () -> Unit,
    color: AlbumColor,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Title
                Text(
                    text = title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 24.sp,
                    color = color.content
                )
                // Author + Year
                Text(
                    text = subtitle,
                    fontSize = 20.sp,
                    color = color.content
                )
            }
            // Play Icon Button
            PlayPauseButton(
                isPlaying = isPlaying,
                onClick = onPlayButtonClicked,
                containerColor = color.accent,
                contentColor = Color.White
            )
        }
    }
}

@Composable
private fun PlayPauseButton(
    isPlaying: Boolean,
    onClick: () -> Unit,
    containerColor: Color = Color.Black,
    contentColor: Color = Color.White
) {
    val playPauseVector = AnimatedImageVector.animatedVectorResource(R.drawable.play_to_pause)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(containerColor)
            .clickable(onClick = onClick)
    ) {
        Icon(
            painter = rememberAnimatedVectorPainter(playPauseVector, atEnd = isPlaying),
            contentDescription = "Play",
            tint = contentColor,
            modifier = Modifier.size(32.dp)
        )
    }
}

@Preview
@Composable
private fun PlayPauseButtonPreview() {
    DemoProjectTheme {
        PlayPauseButton(
            isPlaying = false,
            onClick = {}
        )
    }
}

@Preview
@Composable
private fun PlayHeaderPreview() {
    val album = FakeDataProvider.getAlbums().first()
    val color = FakeDataProvider.getAlbumColor()

    DemoProjectTheme {
        PlayHeader(
            title = album.title,
            subtitle = album.authorAndYear,
            isPlaying = false,
            onPlayButtonClicked = {},
            color = color
        )
    }
}
// endregion Play Header

// region About Description
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransitionScope.AlbumDetailDescription(
    description: String,
    color: AlbumColor,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "About",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 24.sp,
            color = color.content
        )
        Text(
            text = description,
            color = color.content,
            modifier = Modifier.skipToLookaheadSize()
        )
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Preview
@Composable
private fun AlbumDetailDescriptionPreview() {
    val album = FakeDataProvider.getAlbums().first()
    val albumColor = FakeDataProvider.getAlbumColor()
    DemoProjectSharedTransitionThemeWrapper {
        AlbumDetailDescription(
            description = album.description,
            color = albumColor
        )
    }
}
// endregion About Description
