package com.example.demoproject.presentation.screens.sharedtransition.example2.model

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface SharedTransitionScreen : NavKey {
    @Serializable
    data object Albums : SharedTransitionScreen

    @Serializable
    data class AlbumDetail(val albumId: Int) : SharedTransitionScreen
}