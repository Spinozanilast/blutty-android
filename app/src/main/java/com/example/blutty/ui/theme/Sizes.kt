package com.example.blutty.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class Paddings(
    val xs: Dp,
    val sm: Dp,
    val md: Dp,
    val lg: Dp
)

data class Radius(
    val xs: Dp,
    val sm: Dp,
    val md: Dp,
    val lg: Dp
)

data class Gap(
    val sm: Dp,
    val md: Dp,
)

data class Border(
    val thin: Dp,
)

object Sizes {
    val paddings = Paddings(4.dp, 8.dp, 16.dp, 24.dp)
    val radius = Radius(3.dp, 6.dp, 12.dp, 12.dp)
    val gap = Gap(4.dp, 8.dp)
    val border = Border(2.dp)
}