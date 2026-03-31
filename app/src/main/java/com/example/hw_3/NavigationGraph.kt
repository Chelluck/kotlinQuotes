package com.example.hw_3

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.hw_3.screens.QuotesScreen
import com.example.hw_3.screens.QuoteDetailScreen
import com.example.hw_3.screens.SettingsScreen
import com.example.hw_3.screens.FavoritesScreen
import com.example.hw_3.screens.ProfileScreen
import com.example.hw_3.screens.ProfileEditScreen
import com.example.hw_3.viewmodel.QuoteViewModel
import com.example.hw_3.viewmodel.FavoritesViewModel
import com.example.hw_3.viewmodel.SettingsViewModel
import com.example.hw_3.viewmodel.ProfileViewModel
import com.example.hw_3.viewmodel.QuoteUiState
import com.example.hw_3.data.LocalQuote

@Composable
fun NavigationGraph(
    navController: NavHostController,
    onBottomBarVisibilityChanged: (Boolean) -> Unit,
    quoteViewModel: QuoteViewModel,
    favoritesViewModel: FavoritesViewModel,
    settingsViewModel: SettingsViewModel,
    profileViewModel: ProfileViewModel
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
        composable(Routes.Favorites.route) {
            onBottomBarVisibilityChanged(true)
            FavoritesScreen(
                navController = navController,
                viewModel = favoritesViewModel
            )
        }
        composable(Routes.Profile.route) {
            onBottomBarVisibilityChanged(true)
            ProfileScreen(
                navController = navController,
                viewModel = profileViewModel
            )
        }
        composable(Routes.ProfileEdit.route) {
            onBottomBarVisibilityChanged(false)
            ProfileEditScreen(
                navController = navController,
                viewModel = profileViewModel
            )
        }
        composable(Routes.Settings.route) {
            onBottomBarVisibilityChanged(true)
            SettingsScreen(
                navController = navController,
                viewModel = settingsViewModel
            )
        }
        composable(
            route = Routes.QuoteDetail.route,
            arguments = listOf(navArgument("quoteId") { type = androidx.navigation.NavType.IntType })
        ) { backStackEntry ->
            onBottomBarVisibilityChanged(false)
            val quoteId = backStackEntry.arguments?.getInt("quoteId") ?: 0

            val uiState = quoteViewModel.uiState.value
            var quote = if (uiState is QuoteUiState.Success) {
                uiState.quotes.find { it.id == quoteId }
            } else {
                null
            }

            if (quote == null) {
                val favorite = favoritesViewModel.favorites.value.find { it.id == quoteId }
                if (favorite != null) {
                    quote = LocalQuote(
                        id = favorite.id,
                        quote = favorite.quote,
                        author = favorite.author
                    )
                }
            }

            QuoteDetailScreen(
                quoteId = quoteId,
                navController = navController,
                quote = quote,
                viewModel = quoteViewModel
            )
        }
    }
}