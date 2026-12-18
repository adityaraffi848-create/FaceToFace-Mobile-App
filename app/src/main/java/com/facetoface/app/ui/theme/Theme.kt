package com.facetoface.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val FaceToFaceColorScheme = lightColorScheme(
    primary = F2FColors.ElectricBlue,
    onPrimary = F2FColors.PureWhite,
    secondary = F2FColors.DeepBlue,
    onSecondary = F2FColors.PureWhite,
    tertiary = F2FColors.AccentCyan,
    background = F2FColors.SoftWhite,
    onBackground = F2FColors.CharcoalText,
    surface = F2FColors.PureWhite,
    onSurface = F2FColors.CharcoalText,
    surfaceVariant = F2FColors.LightGraySurface,
    onSurfaceVariant = F2FColors.MutedText,
    outline = F2FColors.BorderDefault,
    error = F2FColors.DangerRed
)

@Composable
fun FaceToFaceTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FaceToFaceColorScheme,
        typography = F2FTypography,
        content = content
    )
}
