package com.example.bribank.utils

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.bribank.ui.theme.primaryDark
import com.example.bribank.ui.theme.primaryLight

object Gradients {
    val cardGradient = Brush.verticalGradient(
        colors = listOf(primaryLight, primaryDark),
        startY = 0.5f,
        endY = Float.POSITIVE_INFINITY
    )
}
