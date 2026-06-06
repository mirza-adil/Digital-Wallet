package com.mirza.digitalwallet

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.mirza.digitalwallet.ui.home.HomeScreen
import com.mirza.digitalwallet.ui.theme.WalletTheme
import com.mirza.digitalwallet.ui.welcome.WelcomeScreen

private enum class Screen { Welcome, Home }

@Composable
@Preview
fun App() {
    WalletTheme {
        var screen by remember { mutableStateOf(Screen.Welcome) }
        when (screen) {
            Screen.Welcome -> WelcomeScreen(
                onGetStarted = { screen = Screen.Home },
                onSignIn = { screen = Screen.Home },
            )
            Screen.Home -> HomeScreen(onBack = { screen = Screen.Welcome })
        }
    }
}
