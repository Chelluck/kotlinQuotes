package com.example.hw_3

sealed class Routes(val route: String) {
    object Welcome : Routes("welcome")
    object Quotes : Routes("quotes")
    object Screen2 : Routes("screen2")
    object Screen3 : Routes("screen3")
    object QuoteDetail : Routes("quote_detail/{quoteId}") {
        fun createRoute(quoteId: Int) = "quote_detail/$quoteId"
    }
}