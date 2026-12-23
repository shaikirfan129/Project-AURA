package com.aura.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.isSystemInDarkTheme

private val AuraLightColors = lightColorScheme(
    primary = AuraPrimary,
    onPrimary = AuraOnPrimary,
    secondary = AuraSecondary,
    onSecondary = AuraSurface,
    tertiary = AuraAccent,
    background = AuraCanvas,
    onBackground = AuraInk,
    surface = AuraSurface,
    onSurface = AuraInk,
    onSurfaceVariant = AuraMutedInk,
    outline = AuraOutline
)

private val AuraDarkColors = darkColorScheme(
    primary = AuraDarkPrimary,
    onPrimary = AuraDarkOnPrimary,
    secondary = AuraAccent,
    onSecondary = AuraDarkCanvas,
    tertiary = AuraSecondary,
    background = AuraDarkCanvas,
    onBackground = AuraDarkInk,
    surface = AuraDarkSurface,
    onSurface = AuraDarkInk,
    onSurfaceVariant = AuraDarkMutedInk,
    outline = AuraDarkOutline
)

@Composable
fun AuraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) AuraDarkColors else AuraLightColors,
        typography = AuraTypography,
        shapes = AuraShapes,
        content = content
    )
}
