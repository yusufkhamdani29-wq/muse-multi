package com.museai.container.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Palet Minimalis Putih-Biru:
 * Canvas Putih (#FFFFFF), Ink Slate (#0F172A), Biru primer (#0284C7),
 * Sky (#38BDF8), Navy (#1E3A5F), Steel/Slate abu-biru.
 * Menggantikan palet Neo-Bento lama (krem/teal/kuning/pink/lavender/oranye).
 */
object MuseColors {
    val CanvasBg = Color(0xFFFFFFFF)
    val SurfaceWhite = Color(0xFFFFFFFF)
    val SurfaceMuted = Color(0xFFF1F5F9)
    val Ink = Color(0xFF0F172A)

    val TextPrimary = Color(0xFF0F172A)
    val TextSecondary = Color(0xFF475569)
    val TextMuted = Color(0xFF94A3B8)

    val Blue = Color(0xFF0284C7)
    val BlueDeep = Color(0xFF0369A1)
    val BlueSoft = Color(0xFFBAE6FD)
    val BlueBg = Color(0xFFF0F9FF)
    val BlueInk = Color(0xFF075985)

    val Sky = Color(0xFF38BDF8)
    val SkySoft = Color(0xFFE0F2FE)
    val SkyBg = Color(0xFFF0F9FF)
    val SkyInk = Color(0xFF0C4A6E)

    val Steel = Color(0xFF64748B)
    val SteelSoft = Color(0xFFE2E8F0)
    val SteelBg = Color(0xFFF8FAFC)
    val SteelInk = Color(0xFF334155)

    val Navy = Color(0xFF1E3A5F)
    val NavySoft = Color(0xFFDBEAFE)
    val NavyBg = Color(0xFFEFF6FF)
    val NavyInk = Color(0xFF1E3A5F)

    val Slate = Color(0xFF0EA5E9)
    val SlateSoft = Color(0xFFE0F2FE)
    val SlateBg = Color(0xFFF0F9FF)
    val SlateInk = Color(0xFF0C4A6E)

    val BorderSubtle = Color(0xFFE2E8F0)
    val BorderStrong = Color(0xFFCBD5E1)

    // Chrome native workspace (floating switcher / quick-bar) — putih-biru.
    // Latar belakang WebView di belakang situs muse.ai tetap gelap (diatur di MuseWebViewManager).
    val WorkspaceBg = Color(0xFFFFFFFF)
    val WorkspaceGlass = Color(0xF2FFFFFF)
    val WorkspaceSurface = Color(0xFFFFFFFF)
    val WorkspaceTextPrimary = Color(0xFF0F172A)
    val WorkspaceTextSecondary = Color(0xFF475569)
    val WorkspaceTextMuted = Color(0xFF94A3B8)
    val WorkspaceBorder = Color(0xFFE2E8F0)

    val StatusActive = Blue
    val StatusNew = Sky
    val DangerRed = Color(0xFFE5506A)
    val DangerInk = Color(0xFF8F1530)
}

private val MuseLightColorScheme = lightColorScheme(
    primary = MuseColors.Blue,
    onPrimary = Color.White,
    primaryContainer = MuseColors.BlueBg,
    onPrimaryContainer = MuseColors.BlueInk,
    secondary = MuseColors.Sky,
    onSecondary = MuseColors.Ink,
    background = MuseColors.CanvasBg,
    onBackground = MuseColors.Ink,
    surface = MuseColors.SurfaceWhite,
    onSurface = MuseColors.Ink,
    surfaceVariant = MuseColors.SurfaceMuted,
    onSurfaceVariant = MuseColors.TextSecondary,
    outline = MuseColors.BorderSubtle,
    error = MuseColors.DangerRed,
    onError = Color.White
)

val MuseTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 32.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.8).sp,
        fontFeatureSettings = "tnum"
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 22.sp,
        lineHeight = 27.sp,
        letterSpacing = (-0.4).sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontFeatureSettings = "tnum"
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontFeatureSettings = "tnum"
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontFeatureSettings = "tnum"
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        fontFeatureSettings = "tnum"
    )
)

@Composable
fun MuseVaultTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MuseLightColorScheme,
        typography = MuseTypography,
        content = content
    )
}

@Composable
fun MonitorCanvasBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MuseColors.CanvasBg),
        content = content
    )
}

@Composable
fun BentoCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
    containerColor: Color = MuseColors.SurfaceWhite,
    borderColor: Color = MuseColors.BorderSubtle,
    borderWidth: Dp = 1.dp,
    shadowElevation: Dp = 1.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            color = containerColor,
            border = BorderStroke(borderWidth, borderColor),
            shadowElevation = shadowElevation,
            content = content
        )
    } else {
        Surface(
            modifier = modifier,
            shape = shape,
            color = containerColor,
            border = BorderStroke(borderWidth, borderColor),
            shadowElevation = shadowElevation,
            content = content
        )
    }
}
