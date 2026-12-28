package vn.edu.yersin.danhba

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Mau = lightColorScheme(
    primary = Color(0xFF1F6F5C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD8EFE7),
    onPrimaryContainer = Color(0xFF002117),
    secondary = Color(0xFF4C635B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCFE9E0),
    onSecondaryContainer = Color(0xFF08201A),
    surface = Color(0xFFFBFBFA),
    onSurface = Color(0xFF17181A),
    surfaceVariant = Color(0xFFDCE5E0),
    onSurfaceVariant = Color(0xFF404944),
    surfaceContainerLow = Color(0xFFF5F7F4),
    surfaceContainer = Color(0xFFEFF1EE),
    surfaceContainerHigh = Color(0xFFE9ECE8),
    surfaceContainerHighest = Color(0xFFE3E8E4),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    background = Color(0xFFFBFBFA),
    surfaceDim = Color(0xFFDCE0DC),
    surfaceBright = Color(0xFFFBFBFA),
    outline = Color(0xFF707974),
    outlineVariant = Color(0xFFC0C9C3),
    surfaceTint = Color(0xFF1F6F5C),
)

private val MauToi = darkColorScheme(
    primary = Color(0xFF86D7BE),
    onPrimary = Color(0xFF00382C),
    primaryContainer = Color(0xFF0B5245),
    onPrimaryContainer = Color(0xFFA2F2D8),
    secondary = Color(0xFFB3CCC2),
    onSecondary = Color(0xFF1F352E),
    secondaryContainer = Color(0xFF354B44),
    onSecondaryContainer = Color(0xFFCFE9E0),
    surface = Color(0xFF0E1512),
    onSurface = Color(0xFFE0E4DF),
    surfaceVariant = Color(0xFF3F4944),
    onSurfaceVariant = Color(0xFFBFC9C2),
    surfaceContainerLow = Color(0xFF161D1A),
    surfaceContainer = Color(0xFF1A211E),
    surfaceContainerHigh = Color(0xFF242B28),
    surfaceContainerHighest = Color(0xFF2E3532),
    surfaceContainerLowest = Color(0xFF090F0D),
    background = Color(0xFF0E1512),
    surfaceDim = Color(0xFF0E1512),
    surfaceBright = Color(0xFF343B38),
    outline = Color(0xFF89938D),
    outlineVariant = Color(0xFF3F4944),
    surfaceTint = Color(0xFF86D7BE),
)

private val Chu = Typography()
private val Bo = Shapes()

@Composable
fun YersinTheme(toi: Boolean = false, noidung: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (toi) MauToi else Mau,
        typography = Chu,
        shapes = Bo,
        content = noidung,
    )
}
