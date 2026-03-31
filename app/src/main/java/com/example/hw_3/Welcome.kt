package com.example.hw_3

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.hw_3.ui.theme.QuotePrimary

@Composable
fun Welcome(navController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Фон с картинкой
        Image(
            painter = painterResource(id = R.drawable.welcome_background),
            contentDescription = "Фон Атака Титанов",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Тёмный оверлей для читаемости текста
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.5f))
        )

        // Контент
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Логотип (картинка) — вместо пульсирующей иконки
            Image(
                painter = painterResource(id = R.drawable.aot_logo),
                contentDescription = "Логотип Атаки Титанов",
                modifier = Modifier
                    .width(280.dp)
                    .height(120.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Цитаты из легендарного аниме",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(64.dp))

            Button(
                onClick = {
                    navController.navigate(BottomNavigationItems.Quotes.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = QuotePrimary
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 4.dp
                )
            ) {
                Text(
                    text = "Начать путь ⚔️",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Слова, которые заставляют сердце биться быстрее",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )
        }
    }
}