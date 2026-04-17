package com.example.faridaagilrahmadani_2407051018_utpmobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary = BluePrimary,
    secondary = BlueSecondary,
    background = LightBackground,
    surface = CardSurface,
    onPrimary = OnPrimaryText,
    primaryContainer = Color(0xFFDEE8FF)
)

@Composable
fun FaridaAgilRahmadani_2407051018_UTPMOBILETheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}