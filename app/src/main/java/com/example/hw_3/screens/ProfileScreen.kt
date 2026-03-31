package com.example.hw_3.screens

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.hw_3.Routes
import com.example.hw_3.cache.SettingsCache
import com.example.hw_3.viewmodel.ProfileViewModel
import com.example.hw_3.ui.theme.QuotePrimary
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavHostController,
    viewModel: ProfileViewModel = viewModel()
) {
    val profile by viewModel.profile.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Профиль") },
                actions = {
                    IconButton(
                        onClick = { navController.navigate(Routes.Settings.route) }
                    ) {
                        if (SettingsCache.showBadge) {
                            Badge(
                                containerColor = androidx.compose.ui.graphics.Color.Red,
                                contentColor = androidx.compose.ui.graphics.Color.White
                            ) {
                                Text("!")
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Настройки"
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Аватарка
            Box(
                modifier = Modifier.size(120.dp)
            ) {
                if (profile.avatarUri.isNotBlank()) {
                    Image(
                        painter = rememberAsyncImagePainter(File(profile.avatarUri)),
                        contentDescription = "Аватар",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(MaterialTheme.shapes.medium),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Нет фото",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            // ФИО
            Text(
                text = profile.fullName.ifBlank { "Имя не указано" },
                style = MaterialTheme.typography.headlineMedium
            )

            // Ссылка на резюме (отображение)
            if (profile.resumeUrl.isNotBlank()) {
                Text(
                    text = "Резюме: ${profile.resumeUrl}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = QuotePrimary
                )
            } else {
                Text(
                    text = "Резюме не добавлено",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Кнопка редактирования
            Button(
                onClick = { navController.navigate("profile_edit") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Редактировать профиль")
            }

            // Кнопка скачивания резюме (появляется, если есть ссылка)
            if (profile.resumeUrl.isNotBlank()) {
                Button(
                    onClick = { viewModel.downloadResume(profile.resumeUrl, context) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = QuotePrimary.copy(alpha = 0.8f))
                ) {
                    Icon(Icons.Default.Download, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Скачать резюме")
                }
            }
        }
    }
}