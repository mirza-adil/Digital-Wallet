package com.mirza.digitalwallet

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import com.mirza.digitalwallet.ui.home.HomeScreen
import com.mirza.digitalwallet.ui.theme.WalletTheme
import com.mirza.digitalwallet.ui.welcome.WelcomeScreen

private enum class Screen { Welcome, Home }

@Composable
@Preview
fun App() {
    WalletTheme {
        var screen by remember { mutableStateOf(Screen.Welcome) }
        AnimatedContent(
            targetState = screen,
            transitionSpec = {
                val forward = initialState == Screen.Welcome && targetState == Screen.Home
                val direction = if (forward) 1 else -1
                val spec = tween<IntOffset>(durationMillis = 420)
                val fadeSpec = tween<Float>(durationMillis = 420)
                (slideInHorizontally(animationSpec = spec) { full -> direction * full } +
                    fadeIn(animationSpec = fadeSpec))
                    .togetherWith(
                        slideOutHorizontally(animationSpec = spec) { full -> -direction * full } +
                            fadeOut(animationSpec = fadeSpec)
                    )
            },
            label = "screen",
        ) { target ->
            when (target) {
                Screen.Welcome -> WelcomeScreen(
                    onGetStarted = { screen = Screen.Home },
                    onSignIn = { screen = Screen.Home },
                )
                Screen.Home -> HomeScreen(onBack = { screen = Screen.Welcome })
            }
        }
    }
}
