package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.Transaction
import com.mirza.digitalwallet.ui.home.icons.WalletGlyphIcon
import com.mirza.digitalwallet.ui.theme.AmountPositive
import com.mirza.digitalwallet.ui.theme.InkBlack
import com.mirza.digitalwallet.ui.theme.interFontFamily

@Composable
fun TransactionsList(
    transactions: List<Transaction>,
    onSeeAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(horizontal = 24.dp)) {
        SectionHeader(
            title = "LAST TRANSACTIONS",
            action = SectionAction.SeeAll,
            onAction = onSeeAll,
        )
        Spacer(Modifier.height(8.dp))
        transactions.forEach { tx ->
            TransactionRow(tx)
        }
    }
}

@Composable
private fun TransactionRow(tx: Transaction) {
    val inter = interFontFamily()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(InkBlack),
            contentAlignment = Alignment.Center,
        ) {
            WalletGlyphIcon(glyph = tx.glyph, color = Color.White, size = 22.dp)
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = tx.title,
                style = MaterialTheme.typography.titleMedium,
                fontFamily = inter,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = tx.time,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = inter,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = tx.amount,
                style = MaterialTheme.typography.titleMedium,
                fontFamily = inter,
                color = if (tx.incoming) AmountPositive else MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.End,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = tx.category,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = inter,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.End,
            )
        }
    }
}
