package com.example.jatrenammapridejayanth.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColors = lightColorScheme(

    primary = PrimaryPurple,

    secondary = RoyalGold,

    background = BackgroundColor,

    surface = CardWhite
)

@Composable
fun JatreTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = AppColors,
        content = content
    )
}