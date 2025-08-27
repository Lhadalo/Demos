package com.example.demoproject.presentation.screens.sharedtransition.example2.model

import kotlinx.serialization.Serializable

sealed interface SharedTransitionScreen {
    @Serializable
    data object Albums : SharedTransitionScreen

    @Serializable
    data class AlbumDetail(val albumId: Int) : SharedTransitionScreen
}