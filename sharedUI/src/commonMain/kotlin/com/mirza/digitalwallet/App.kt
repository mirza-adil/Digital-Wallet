package com.mirza.digitalwallet

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.mirza.digitalwallet.ui.theme.WalletTheme
import com.mirza.digitalwallet.ui.welcome.WelcomeScreen

@Composable
@Preview
fun App() {
    WalletTheme {
        WelcomeScreen(
            onGetStarted = { /* TODO: navigate to sign-up flow */ },
            onSignIn = { /* TODO: navigate to sign-in flow */ },
        )
    }
}
