package com.example.lenskartapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Lenskart Brand Colors
val LenskartTeal = Color(0xFF00BAC6)
val LenskartDarkTeal = Color(0xFF008F99)
val LenskartNavy = Color(0xFF1A1A2E)
val LenskartGold = Color(0xFFFFB347)
val LenskartRed = Color(0xFFE53935)
val SoftWhite = Color(0xFFF5F7FA)
val CardWhite = Color(0xFFFFFFFF)
val TextDark = Color(0xFF1A1A2E)
val TextGray = Color(0xFF6B7280)
val LightGray = Color(0xFFF3F4F6)
val StarYellow = Color(0xFFFFB800)
val GreenSuccess = Color(0xFF22C55E)
val BadgeRed = Color(0xFFE53935)

private val LightColorScheme = lightColorScheme(
    primary = LenskartTeal,
    onPrimary = Color.White,
    secondary = LenskartNavy,
    onSecondary = Color.White,
    background = SoftWhite,
    onBackground = TextDark,
    surface = CardWhite,
    onSurface = TextDark,
    surfaceVariant = LightGray,
    onSurfaceVariant = TextGray,
    error = LenskartRed,
    outline = Color(0xFFE5E7EB)
)

@Composable
fun ShopAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
