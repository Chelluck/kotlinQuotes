package com.example.hw_3.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.hw_3.Routes
import com.example.hw_3.viewmodel.SettingsViewModel
import com.example.hw_3.ui.theme.QuotePrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavHostController,
    viewModel: SettingsViewModel,
    onFilterApplied: () -> Unit
) {
    var authorText by remember { mutableStateOf(viewModel.authorFilter.value) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Настройки фильтра") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = authorText,
                onValueChange = { authorText = it },
                label = { Text("Фильтр по автору") },
                placeholder = { Text("Введите имя автора") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = true
            )

            Button(
                onClick = {
                    viewModel.saveAuthorFilter(authorText)
                    onFilterApplied()
                    navController.navigate(Routes.Quotes.route) {
                        popUpTo(Routes.Quotes.route) { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = QuotePrimary)
            ) {
                Text("Применить")
            }
        }
    }
}