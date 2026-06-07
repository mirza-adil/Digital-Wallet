package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.icons.ArrowDownLeftIcon
import com.mirza.digitalwallet.ui.home.icons.ArrowUpRightIcon
import com.mirza.digitalwallet.ui.home.icons.PlusIcon
import com.mirza.digitalwallet.ui.theme.TkxelBlue
import com.mirza.digitalwallet.ui.theme.TkxelBlueDark
import com.mirza.digitalwallet.ui.theme.TkxelBlueLight
import com.mirza.digitalwallet.ui.theme.interFontFamily

@Composable
fun BalanceSection(
    totalBalance: String,
    modifier: Modifier = Modifier,
    onTopUp: () -> Unit = {},
    onSend: () -> Unit = {},
    onRequest: () -> Unit = {},
) {
    val inter = interFontFamily()
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 22.dp,
                shape = RoundedCornerShape(14.dp),
                clip = false,
                ambientColor = TkxelBlue,
                spotColor = TkxelBlue,
            )
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(TkxelBlueLight, TkxelBlue, TkxelBlueDark),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
                )
            )
            .drawWithCache {
                val sheen = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * 0.1f),
                    radius = size.maxDimension * 0.7f,
                )
                onDrawBehind { drawRect(sheen) }
            }
            .padding(22.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Total balance",
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = inter,
                color = Color.White.copy(alpha = 0.75f),
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = totalBalance,
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                fontFamily = inter,
                color = Color.White,
            )
            Spacer(Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QuickAction(
                    label = "Top up",
                    modifier = Modifier.weight(1f),
                    onClick = onTopUp,
                ) { PlusIcon(color = Color.White, size = 18.dp) }
                QuickAction(
                    label = "Send",
                    modifier = Modifier.weight(1f),
                    onClick = onSend,
                ) { ArrowUpRightIcon(color = Color.White, size = 18.dp) }
                QuickAction(
                    label = "Request",
                    modifier = Modifier.weight(1f),
                    onClick = onRequest,
                ) { ArrowDownLeftIcon(color = Color.White, size = 18.dp) }
            }
        }
    }
}

@Composable
private fun QuickAction(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    val inter = interFontFamily()
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White.copy(alpha = 0.16f))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center,
        ) { icon() }
        Spacer(Modifier.size(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontFamily = inter,
            color = Color.White,
        )
    }
}
