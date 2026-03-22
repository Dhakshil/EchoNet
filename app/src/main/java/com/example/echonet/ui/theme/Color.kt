package com.example.echonet.ui.theme

import androidx.compose.ui.graphics.Color

object AppColors {
    val cyanDark = Color(0xFF00B8BA)
    val cyanMedium = Color(0xFF00D9DC)
    val cyanLight = Color(0xFF00FFED)

    val purpleDark = Color(0xFF6454F0)
    val purpleLight = Color(0xFF6EEEFF)

    val blueDark = Color(0xFF3A3985)
    val blueLight = Color(0xFF3499FF)

    // Background Colors

    val backgroundPrimary = Color(0xFFFFFFFF)
    val backgroundSecondary = Color(0xFFF5F6FA)
    val backgroundDark = Color(0xFF121212)

    // Text Colors
    val textPrimary = Color(0xFF1A1A1A)
    val textSecondary = Color(0xFF6B6B6B)
    val textLight = Color(0xFFFFFFFF)

    // Neutral Colors
    val grayLight = Color(0xFFE5E5E5)
    val grayMedium = Color(0xFF9E9E9E)
    val grayDark = Color(0xFF424242)

    // Status Colors
    val success = Color(0xFF4CAF50)
    val warning = Color(0xFFFFC107)
    val error = Color(0xFFF44336)

    // Gradient sets for UI components
    val cyanGradient = listOf(cyanDark, cyanMedium, cyanLight)
    val purpleGradient = listOf(purpleDark, purpleLight)
    val blueGradient = listOf(blueDark, blueLight)
}