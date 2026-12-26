/**
 * Muvibe minimalist surface palette.
 * The upstream source remains licensed under GPL-3.0; see LICENSE.
 */
package com.metrolist.shared.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.material3.ColorScheme
import androidx.compose.ui.unit.dp

/** Flat backdrop for the minimalist theme. */
fun muvibeBackdropBrush(darkTheme: Boolean): Brush =
    SolidColor(if (darkTheme) Color(0xFF101012) else Color(0xFFFAFAFA))

val MuvibeBackdropBrush: Brush = muvibeBackdropBrush(darkTheme = true)

/** Neutral, opaque surfaces; the selected accent color is left untouched. */
fun ColorScheme.withMuvibeGlassSurfaces(darkTheme: Boolean): ColorScheme =
    if (darkTheme) {
        copy(
            background = Color(0xFF101012),
            surface = Color(0xFF101012),
            surfaceDim = Color(0xFF0C0C0E),
            surfaceBright = Color(0xFF2E2E33),
            surfaceContainerLowest = Color(0xFF0C0C0E),
            surfaceContainerLow = Color(0xFF161619),
            surfaceContainer = Color(0xFF1B1B1E),
            surfaceContainerHigh = Color(0xFF232327),
            surfaceContainerHighest = Color(0xFF2B2B30),
            surfaceVariant = Color(0xFF232327),
            outline = Color(0xFF8E8E96),
            outlineVariant = Color(0xFF303036),
        )
    } else {
        copy(
            background = Color(0xFFFAFAFA),
            surface = Color(0xFFFAFAFA),
            surfaceDim = Color(0xFFE4E4E7),
            surfaceBright = Color(0xFFFFFFFF),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF5F5F6),
            surfaceContainer = Color(0xFFF0F0F2),
            surfaceContainerHigh = Color(0xFFEAEAED),
            surfaceContainerHighest = Color(0xFFE4E4E7),
            surfaceVariant = Color(0xFFEFEFF1),
            outline = Color(0xFF75757D),
            outlineVariant = Color(0xFFDCDCE0),
        )
    }

fun muvibeGlassBorder(accent: Color): BorderStroke =
    BorderStroke(width = 1.dp, color = accent.copy(alpha = 0.16f))
