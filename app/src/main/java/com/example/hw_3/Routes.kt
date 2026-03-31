package com.example.hw_3

sealed class Routes(val route: String) {
    object Welcome : Routes("welcome")
    object Quotes : Routes("quotes")
    object Favorites : Routes("favorites")
    object Profile : Routes("profile")
    object ProfileEdit : Routes("profile_edit")
    object Settings : Routes("settings")
    object QuoteDetail : Routes("detail/{quoteId}") {
        fun createRoute(quoteId: Int) = "detail/$quoteId"
    }
}