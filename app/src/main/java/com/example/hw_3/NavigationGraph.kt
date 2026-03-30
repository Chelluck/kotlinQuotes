package com.example.hw_3

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.hw_3.screens.QuotesScreen
import com.example.hw_3.screens.QuoteDetailScreen
import com.example.hw_3.viewmodel.QuoteViewModel
import com.example.hw_3.viewmodel.QuoteUiState

@Composable
fun NavigationGraph(
    navController: NavHostController,
    onBottomBarVisibilityChanged: (Boolean) -> Unit,
    quoteViewModel: QuoteViewModel
) {
    NavHost(navController, startDestination = Routes.Welcome.route) {
        composable(Routes.Welcome.route) {
            onBottomBarVisibilityChanged(false)
            Welcome(navController = navController)
        }
        composable(Routes.Quotes.route) {
            onBottomBarVisibilityChanged(true)
            QuotesScreen(navController = navController, viewModel = quoteViewModel)
        }
        composable(Routes.Screen2.route) {
            onBottomBarVisibilityChanged(true)
            Screen2()
        }
        composable(Routes.Screen3.route) {
            onBottomBarVisibilityChanged(true)
            Screen3()
        }
        composable(
            route = "detail/{quoteId}",
            arguments = listOf(navArgument("quoteId") { type = androidx.navigation.NavType.IntType })
        ) { backStackEntry ->
            onBottomBarVisibilityChanged(false)
            val quoteId = backStackEntry.arguments?.getInt("quoteId") ?: 0

            // Получаем цитату из состояния ViewModel
            val uiState = quoteViewModel.uiState.value
            val quote = if (uiState is QuoteUiState.Success) {
                uiState.quotes.find { it.id == quoteId }
            } else {
                null
            }

            QuoteDetailScreen(
                quoteId = quoteId,
                navController = navController,
                quote = quote
            )
        }
    }
}