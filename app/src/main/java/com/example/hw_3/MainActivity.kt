package com.example.hw_3

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.hw_3.ui.theme.Hw3Theme
import com.example.hw_3.viewmodel.QuoteViewModel
import com.example.hw_3.viewmodel.FavoritesViewModel
import com.example.hw_3.viewmodel.SettingsViewModel
import com.example.hw_3.viewmodel.ProfileViewModel
import com.example.hw_3.data.PreferencesManager
import com.example.hw_3.data.ProfileDataStore
import com.example.hw_3.data.database.FavoriteDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Hw3Theme {
                MainApp(
                    appApplication = application
                )
            }
        }
    }
}

@Composable
fun MainApp(
    appApplication: Application
) {
    val navController = rememberNavController()
    var buttonsVisible by remember { mutableStateOf(true) }

    val preferencesManager = PreferencesManager(appApplication)
    val profileDataStore = ProfileDataStore(appApplication)
    val favoriteDao = FavoriteDatabase.getInstance(appApplication).favoriteDao()

    val quoteViewModel: QuoteViewModel = viewModel(
        factory = QuoteViewModel.Factory(appApplication)
    )
    val favoritesViewModel: FavoritesViewModel = viewModel(
        factory = FavoritesViewModel.Factory(favoriteDao)
    )
    val settingsViewModel: SettingsViewModel = viewModel(
        factory = SettingsViewModel.Factory(preferencesManager)
    )
    val profileViewModel: ProfileViewModel = viewModel(
        factory = ProfileViewModel.Factory(profileDataStore)
    )

    Scaffold(
        bottomBar = {
            if (buttonsVisible) {
                BottomBar(
                    navController = navController,
                    showBadge = settingsViewModel.authorFilter.value.isNotBlank(),
                    modifier = Modifier
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            NavigationGraph(
                navController = navController,
                onBottomBarVisibilityChanged = { isVisible ->
                    buttonsVisible = isVisible
                },
                quoteViewModel = quoteViewModel,
                favoritesViewModel = favoritesViewModel,
                settingsViewModel = settingsViewModel,
                profileViewModel = profileViewModel
            )
        }
    }
}