package com.chemistrylab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF81C784),
    onPrimary = Color(0xFF001D00),
    primaryContainer = Color(0xFF004307),
    onPrimaryContainer = Color(0xFFA5D6A7),
    secondary = Color(0xFF9CCC9C),
    onSecondary = Color(0xFF001D00),
    secondaryContainer = Color(0xFF1B4D1B),
    onSecondaryContainer = Color(0xFFB2D8B2),
    tertiary = Color(0xFF72D8DD),
    onTertiary = Color(0xFF001D1E),
    tertiaryContainer = Color(0xFF00474A),
    onTertiaryContainer = Color(0xFF9EE9F2),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF410E0B),
    errorContainer = Color(0xFF601410),
    onErrorContainer = Color(0xFFF9DEDC),
    background = Color(0xFF191C18),
    onBackground = Color(0xFFE3E4E0),
    surface = Color(0xFF191C18),
    onSurface = Color(0xFFE3E4E0),
    surfaceVariant = Color(0xFF434841),
    onSurfaceVariant = Color(0xFFC3C9C0),
    outline = Color(0xFF8D938A),
    outlineVariant = Color(0xFF434841),
    shadow = Color(0xFF000000),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFFE3E4E0),
    inverseOnSurface = Color(0xFF191C18),
    inversePrimary = Color(0xFF1B5E20)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1B5E20),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFA5D6A7),
    onPrimaryContainer = Color(0xFF001D00),
    secondary = Color(0xFF33691E),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFB2D8B2),
    onSecondaryContainer = Color(0xFF001D00),
    tertiary = Color(0xFF006064),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF9EE9F2),
    onTertiaryContainer = Color(0xFF001D1E),
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    background = Color(0xFFF9FBE7),
    onBackground = Color(0xFF191C18),
    surface = Color(0xFFF9FBE7),
    onSurface = Color(0xFF191C18),
    surfaceVariant = Color(0xFFDDE5D8),
    onSurfaceVariant = Color(0xFF434841),
    outline = Color(0xFF737971),
    outlineVariant = Color(0xFFC3C9C0),
    shadow = Color(0xFF000000),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF2E312D),
    inverseOnSurface = Color(0xFFF0F1ED),
    inversePrimary = Color(0xFF81C784)
)

@Composable
fun ChemistryLabTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}