package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.theme.interFontFamily

@Composable
fun BalanceSection(
    totalBalance: String,
    modifier: Modifier = Modifier,
) {
    val inter = interFontFamily()
    Column(modifier = modifier) {
        Text(
            text = "Total balance",
            style = MaterialTheme.typography.bodyLarge,
            fontFamily = inter,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = totalBalance,
            style = MaterialTheme.typography.displayMedium,
            fontFamily = inter,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}
