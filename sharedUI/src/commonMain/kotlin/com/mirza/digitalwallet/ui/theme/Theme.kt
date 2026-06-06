package com.mirza.digitalwallet.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val WalletColorScheme = lightColorScheme(
    primary = Purple,
    onPrimary = OnPurple,
    primaryContainer = PurpleLight,
    secondary = InkBlack,
    onSecondary = OnPurple,
    background = LavenderMid,
    onBackground = InkBlack,
    surface = SurfaceWhite,
    onSurface = InkBlack,
    onSurfaceVariant = InkMuted,
)

@Composable
fun WalletTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WalletColorScheme,
        typography = WalletTypography,
        content = content,
    )
}
