package com.nallanudi.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Nalla Nudi Brand Colors
val SaffronDeep   = Color(0xFFE8631A)
val SaffronLight  = Color(0xFFFF8C42)
val KannadaGold   = Color(0xFFF5A623)
val EarthGreen    = Color(0xFF2D7D46)
val EarthGreenLight = Color(0xFF4CAF50)
val DeepNavy      = Color(0xFF1A237E)
val SoftCream     = Color(0xFFFFF8F0)
val WarmWhite     = Color(0xFFFFFBF5)
val TextPrimary   = Color(0xFF1C1B1F)
val TextSecondary = Color(0xFF49454F)
val ScienceBlue   = Color(0xFF1565C0)
val MathGreen     = Color(0xFF2E7D32)
val CommercePurple = Color(0xFF6A1B9A)
val CardSurface   = Color(0xFFFFFFFF)
val DividerColor  = Color(0xFFE7E0EC)

private val LightColorScheme = lightColorScheme(
    primary         = SaffronDeep,
    onPrimary       = Color.White,
    primaryContainer = Color(0xFFFFDBCC),
    onPrimaryContainer = Color(0xFF380E00),
    secondary       = EarthGreen,
    onSecondary     = Color.White,
    secondaryContainer = Color(0xFFB8F0C7),
    onSecondaryContainer = Color(0xFF002110),
    tertiary        = DeepNavy,
    background      = SoftCream,
    surface         = WarmWhite,
    onBackground    = TextPrimary,
    onSurface       = TextPrimary,
    outline         = Color(0xFFCAC4D0)
)

val NallaNudiTypography = Typography(
    displayLarge  = TextStyle(fontWeight = FontWeight.Bold,   fontSize = 32.sp, lineHeight = 40.sp),
    displayMedium = TextStyle(fontWeight = FontWeight.Bold,   fontSize = 28.sp, lineHeight = 36.sp),
    headlineLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 24.sp, lineHeight = 32.sp),
    headlineMedium= TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp, lineHeight = 28.sp),
    headlineSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 18.sp, lineHeight = 26.sp),
    titleLarge    = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 24.sp),
    titleMedium   = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    bodyLarge     = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium    = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall     = TextStyle(fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge    = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    labelMedium   = TextStyle(fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    labelSmall    = TextStyle(fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 16.sp),
)

@Composable
fun NallaNudiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography  = NallaNudiTypography,
        content     = content
    )
}
