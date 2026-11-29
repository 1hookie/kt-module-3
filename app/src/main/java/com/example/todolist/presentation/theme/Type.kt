package com.example.todolist.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.todolist.R

@OptIn(ExperimentalTextApi::class)
private val manrope = FontFamily(
    Font(
        resId = R.font.manrope,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(FontVariation.weight(400))
    ),
    Font(
        resId = R.font.manrope,
        weight = FontWeight.SemiBold,
        variationSettings = FontVariation.Settings(FontVariation.weight(600))
    )
)

private val baseline = Typography()

internal val ModuleTypography = Typography(
    displayLarge = baseline.displayLarge.copy(fontFamily = manrope),
    displayMedium = baseline.displayMedium.copy(fontFamily = manrope),
    displaySmall = baseline.displaySmall.copy(fontFamily = manrope),
    headlineLarge = baseline.headlineLarge.copy(fontFamily = manrope),
    headlineMedium = baseline.headlineMedium.copy(fontFamily = manrope),
    headlineSmall = baseline.headlineSmall.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
    titleLarge = baseline.titleLarge.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
    titleMedium = baseline.titleMedium.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
    titleSmall = baseline.titleSmall.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
    bodyLarge = baseline.bodyLarge.copy(fontFamily = manrope),
    bodyMedium = baseline.bodyMedium.copy(fontFamily = manrope, lineHeight = 21.sp),
    bodySmall = baseline.bodySmall.copy(fontFamily = manrope),
    labelLarge = baseline.labelLarge.copy(fontFamily = manrope, fontWeight = FontWeight.SemiBold),
    labelMedium = baseline.labelMedium.copy(fontFamily = manrope),
    labelSmall = baseline.labelSmall.copy(fontFamily = manrope)
)
