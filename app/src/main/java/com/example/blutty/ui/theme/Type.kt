package com.example.blutty.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.blutty.R

val departureMonoFontFamily = FontFamily(
    Font(R.font.departuremono, FontWeight.Normal),
)

val rubikFontFamily = FontFamily(
    Font(R.font.rubik_variable, FontWeight.Normal),
)

val pixelifyFontFamily = FontFamily(
    Font(R.font.pixelifysans_variable, FontWeight.Normal),
)


val baseline = Typography()

val AppTypography = Typography(
    displayLarge = baseline.displayLarge.copy(fontFamily = departureMonoFontFamily),
    displayMedium = baseline.displayMedium.copy(fontFamily = departureMonoFontFamily),
    displaySmall = baseline.displaySmall.copy(fontFamily = departureMonoFontFamily),
    headlineLarge = baseline.headlineLarge.copy(fontFamily = departureMonoFontFamily),
    headlineMedium = baseline.headlineMedium.copy(fontFamily = departureMonoFontFamily),
    headlineSmall = baseline.headlineSmall.copy(fontFamily = departureMonoFontFamily),
    titleLarge = baseline.titleLarge.copy(fontFamily = departureMonoFontFamily),
    titleMedium = baseline.titleMedium.copy(fontFamily = departureMonoFontFamily),
    titleSmall = baseline.titleSmall.copy(fontFamily = departureMonoFontFamily),
    bodyLarge = baseline.bodyLarge.copy(fontFamily = rubikFontFamily),
    bodyMedium = baseline.bodyMedium.copy(fontFamily = rubikFontFamily),
    bodySmall = baseline.bodySmall.copy(fontFamily = rubikFontFamily),
    labelLarge = baseline.labelLarge.copy(fontFamily = rubikFontFamily),
    labelMedium = baseline.labelMedium.copy(fontFamily = rubikFontFamily),
    labelSmall = baseline.labelSmall.copy(fontFamily = rubikFontFamily),
)
