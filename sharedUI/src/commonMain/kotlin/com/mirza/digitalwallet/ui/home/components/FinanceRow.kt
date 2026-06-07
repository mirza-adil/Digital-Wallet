package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.FinanceAccent
import com.mirza.digitalwallet.ui.home.FinanceItem
import com.mirza.digitalwallet.ui.home.icons.WalletGlyphIcon
import com.mirza.digitalwallet.ui.theme.BadgePink
import com.mirza.digitalwallet.ui.theme.BadgePinkSoft
import com.mirza.digitalwallet.ui.theme.BadgePurple
import com.mirza.digitalwallet.ui.theme.BadgePurpleSoft
import com.mirza.digitalwallet.ui.theme.BadgeTeal
import com.mirza.digitalwallet.ui.theme.BadgeTealSoft
import com.mirza.digitalwallet.ui.theme.TileSurface
import com.mirza.digitalwallet.ui.theme.interFontFamily

@Composable
fun FinanceRow(
    items: List<FinanceItem>,
    onItemClick: (FinanceItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        SectionHeader(
            title = "FINANCE",
            modifier = Modifier.padding(horizontal = 24.dp),
        )
        Spacer(Modifier.height(14.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            items(items) { item -> FinanceTile(item, onClick = { onItemClick(item) }) }
        }
    }
}

private fun FinanceAccent.iconColor(): Color = when (this) {
    FinanceAccent.Purple -> BadgePurple
    FinanceAccent.Teal -> BadgeTeal
    FinanceAccent.Pink -> BadgePink
}

private fun FinanceAccent.badgeColor(): Color = when (this) {
    FinanceAccent.Purple -> BadgePurpleSoft
    FinanceAccent.Teal -> BadgeTealSoft
    FinanceAccent.Pink -> BadgePinkSoft
}

@Composable
private fun FinanceTile(item: FinanceItem, onClick: () -> Unit) {
    val inter = interFontFamily()
    Column(
        modifier = Modifier
            .width(108.dp)
            .height(124.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(10.dp),
                clip = false,
                ambientColor = item.accent.iconColor(),
                spotColor = item.accent.iconColor(),
            )
            .clip(RoundedCornerShape(10.dp))
            .background(TileSurface)
            .clickable(onClick = onClick)
            .padding(16.dp),
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(item.accent.badgeColor()),
            contentAlignment = Alignment.Center,
        ) {
            WalletGlyphIcon(glyph = item.glyph, color = item.accent.iconColor(), size = 26.dp)
        }
        Spacer(Modifier.height(14.dp))
        Text(
            text = item.title,
            style = MaterialTheme.typography.bodyMedium,
            fontFamily = inter,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
