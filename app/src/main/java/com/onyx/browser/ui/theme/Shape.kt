package com.onyx.browser.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Material 3 Expressive shape system.
 *
 * Corner sizes follow the Material 3 Expressive shape tokens: extraSmall = 4dp, small = 8dp,
 * medium = 12dp, large = 16dp, extraLarge = 28dp. The increased/extraExtraLarge variants fall
 * back to the Expressive defaults (20dp / 32dp / 48dp).
 */
val OnyxShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp)
)
