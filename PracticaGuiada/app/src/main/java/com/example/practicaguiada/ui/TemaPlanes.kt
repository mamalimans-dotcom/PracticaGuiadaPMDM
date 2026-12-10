package com.example.practicaguiada.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun TemaPlanes(content: @Composable () -> Unit) {
    val colores = if (isSystemInDarkTheme()){
        darkColorScheme(primary = Color(0xFFA5D6A7),
            onPrimary = Color(0xFF12371B))
    }else {
        lightColorScheme(primary = Color(0xFF15803D),
            onPrimary = Color.White)
    }
    MaterialTheme(colorScheme = colores, content = content)
}