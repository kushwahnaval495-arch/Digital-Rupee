package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DigitalRupeeColorScheme = lightColorScheme(
    primary = BrandPurple,
    onPrimary = SurfaceWhite,
    primaryContainer = SurfaceSubtle,
    onPrimaryContainer = BrandIndigo,
    secondary = RupeeEmerald,
    onSecondary = SurfaceWhite,
    secondaryContainer = RupeeEmeraldLight,
    onSecondaryContainer = RupeeEmerald,
    tertiary = BrandMagenta,
    onTertiary = SurfaceWhite,
    background = SurfaceCanvas,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceSubtle,
    onSurfaceVariant = TextSecondary,
    error = AlertRed,
    onError = SurfaceWhite,
    errorContainer = AlertRedSoft,
    onErrorContainer = AlertRed,
    outline = DividerSubtle
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun DigitalRupeeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DigitalRupeeColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
