package app.example.cryptotracker.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = CryptoTeal,
    onPrimary = Color.White,
    secondary = CryptoGold,
    onSecondary = Ink,
    background = ScreenBackground,
    onBackground = Ink,
    surface = SurfaceWhite,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE8EDF3),
    onSurfaceVariant = MutedInk,
    error = NegativeRed,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF4FD1C5),
    onPrimary = Color(0xFF003E3D),
    secondary = CryptoGold,
    onSecondary = Ink,
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFE5E7EB),
    surface = Color(0xFF172033),
    onSurface = Color(0xFFE5E7EB),
    surfaceVariant = Color(0xFF253147),
    onSurfaceVariant = Color(0xFFCBD5E1),
    error = Color(0xFFFF8A8A),
    onError = Color(0xFF3B0606)
)

@Composable
fun CryptoTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
