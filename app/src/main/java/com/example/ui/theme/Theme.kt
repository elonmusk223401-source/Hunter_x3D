package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val MidnightGoldColorScheme = darkColorScheme(
    primary = ChampagneGold,
    onPrimary = Obsidian,
    secondary = AntiqueGold,
    onSecondary = Obsidian,
    background = Obsidian,
    onBackground = OffWhite,
    surface = CardBackground,
    onSurface = OffWhite,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = ChampagneGold
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Force dark theme by default for the premium "Midnight Gold" luxury feeling
    dynamicColor: Boolean = false, // Disable wallpaper colors to preserve our high-art branding
    content: @Composable () -> Unit,
) {
    val colorScheme = MidnightGoldColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
