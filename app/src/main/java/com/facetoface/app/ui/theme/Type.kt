package com.facetoface.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Inter-equivalent clean geometric sans-serif typography scale from the design system
val F2FFontFamily = FontFamily.SansSerif

object F2FTextStyles {
    val Display34Bold = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 34.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.5).sp,
        color = F2FColors.CharcoalText
    )

    val Title28Bold = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.3).sp,
        color = F2FColors.CharcoalText
    )

    val Heading18Bold = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = (-0.1).sp,
        color = F2FColors.CharcoalText
    )

    val Body15Regular = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = F2FColors.CharcoalText
    )

    val Body15Medium = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = F2FColors.CharcoalText
    )

    val Body15SemiBold = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = F2FColors.CharcoalText
    )

    val Caption12Medium = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = F2FColors.MutedText
    )

    val Caption12SemiBold = TextStyle(
        fontFamily = F2FFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = F2FColors.CharcoalText
    )
}

val F2FTypography = Typography(
    displayLarge = F2FTextStyles.Display34Bold,
    headlineLarge = F2FTextStyles.Title28Bold,
    titleLarge = F2FTextStyles.Heading18Bold,
    bodyLarge = F2FTextStyles.Body15Regular,
    bodyMedium = F2FTextStyles.Body15Medium,
    labelMedium = F2FTextStyles.Caption12Medium
)
