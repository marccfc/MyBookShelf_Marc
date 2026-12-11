package com.example.mybookshelf.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes: NavKey {
    @Serializable
    data object AddEdit: Routes()
    @Serializable
    data object Login: Routes()

    @Serializable
    data class Home(val name: String): Routes()
}