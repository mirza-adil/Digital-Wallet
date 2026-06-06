package com.mirza.digitalwallet.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font

import digitalwallet.sharedui.generated.resources.Res
import digitalwallet.sharedui.generated.resources.inter_bold
import digitalwallet.sharedui.generated.resources.inter_medium
import digitalwallet.sharedui.generated.resources.inter_regular
import digitalwallet.sharedui.generated.resources.inter_semibold

/**
 * The Inter font family loaded from bundled Compose resources.
 * Must be called from a composable scope since resource fonts resolve at composition time.
 */
@Composable
fun interFontFamily(): FontFamily = FontFamily(
    Font(Res.font.inter_regular, FontWeight.Normal, FontStyle.Normal),
    Font(Res.font.inter_medium, FontWeight.Medium, FontStyle.Normal),
    Font(Res.font.inter_semibold, FontWeight.SemiBold, FontStyle.Normal),
    Font(Res.font.inter_bold, FontWeight.Bold, FontStyle.Normal),
)
