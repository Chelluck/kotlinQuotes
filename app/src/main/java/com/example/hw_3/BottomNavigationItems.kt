package com.example.hw_3

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavigationItems(
    val route: String,
    val title: String? = null,
    val icon: ImageVector? = null
) {
    object Quotes : BottomNavigationItems(
        route = "quotes",
        title = "Цитаты",
        icon = Icons.Filled.FormatQuote
    )
    object Favorites : BottomNavigationItems(
        route = "favorites",
        title = "Избранное",
        icon = Icons.Filled.Favorite
    )
    object Settings : BottomNavigationItems(
        route = "settings",
        title = "Настройки",
        icon = Icons.Filled.Settings
    )
}