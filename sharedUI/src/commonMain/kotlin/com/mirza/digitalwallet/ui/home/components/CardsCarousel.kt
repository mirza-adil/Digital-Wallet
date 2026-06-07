package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.CardStyle
import com.mirza.digitalwallet.ui.home.WalletCard
import com.mirza.digitalwallet.ui.theme.DarkCardEnd
import com.mirza.digitalwallet.ui.theme.DarkCardStart
import com.mirza.digitalwallet.ui.theme.PinkCardEnd
import com.mirza.digitalwallet.ui.theme.PinkCardStart
import com.mirza.digitalwallet.ui.theme.Purple
import com.mirza.digitalwallet.ui.theme.PurpleCardEnd
import com.mirza.digitalwallet.ui.theme.PurpleCardStart
import com.mirza.digitalwallet.ui.theme.interFontFamily

@Composable
fun CardsCarousel(
    cards: List<WalletCard>,
    onAddCard: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        SectionHeader(
            title = "CARDS",
            action = SectionAction.Add,
            onAction = onAddCard,
            modifier = Modifier.padding(horizontal = 24.dp),
        )
        Spacer(Modifier.height(14.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            items(cards) { card -> WalletCardItem(card) }
        }
    }
}

private fun CardStyle.gradient(): List<Color> = when (this) {
    CardStyle.Purple -> listOf(PurpleCardStart, PurpleCardEnd)
    CardStyle.Dark -> listOf(DarkCardStart, DarkCardEnd)
    CardStyle.Pink -> listOf(PinkCardStart, PinkCardEnd)
}

@Composable
private fun WalletCardItem(card: WalletCard) {
    val inter = interFontFamily()
    Box(
        modifier = Modifier
            .width(180.dp)
            .height(160.dp)
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(12.dp),
                clip = false,
                ambientColor = card.style.gradient().last(),
                spotColor = card.style.gradient().last(),
            )
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.linearGradient(card.style.gradient()))
            .drawWithCache {
                val sheen = Brush.linearGradient(
                    colors = listOf(Color.White.copy(alpha = 0.25f), Color.Transparent),
                    start = Offset(0f, size.height),
                    end = Offset(size.width, 0f),
                )
                val glow = Brush.radialGradient(
                    colors = listOf(Purple.copy(alpha = 0.65f), Color.Transparent),
                    center = Offset(size.width * 0.95f, size.height * 0.95f),
                    radius = size.maxDimension * 0.75f,
                )
                onDrawBehind {
                    if (card.style == CardStyle.Dark) drawRect(glow) else drawRect(sheen)
                }
            },
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
        ) {
            Text(
                text = "VISA",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic,
                ),
                fontFamily = inter,
                color = Color.White,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = card.label,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = inter,
                color = Color.White.copy(alpha = 0.85f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = card.amount,
                style = MaterialTheme.typography.titleLarge,
                fontFamily = inter,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = card.maskedNumber,
                    style = MaterialTheme.typography.labelMedium,
                    fontFamily = inter,
                    color = Color.White.copy(alpha = 0.85f),
                )
                Text(
                    text = card.expiry,
                    style = MaterialTheme.typography.labelMedium,
                    fontFamily = inter,
                    color = Color.White.copy(alpha = 0.85f),
                )
            }
        }
    }
}
