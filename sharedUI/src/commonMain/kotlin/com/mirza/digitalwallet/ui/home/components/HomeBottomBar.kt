package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.icons.NavGlyph
import com.mirza.digitalwallet.ui.home.icons.NavIcon
import com.mirza.digitalwallet.ui.theme.InkBlack
import com.mirza.digitalwallet.ui.theme.interFontFamily

enum class HomeTab(val label: String, val glyph: NavGlyph) {
    Home("Home", NavGlyph.Home),
    Cards("Cards", NavGlyph.Cards),
    Transfers("Transfers", NavGlyph.Transfers),
    More("More", NavGlyph.More),
}

@Composable
fun HomeBottomBar(
    selected: HomeTab,
    onSelect: (HomeTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val topCorners = RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 18.dp,
                shape = topCorners,
                clip = false,
                ambientColor = InkBlack,
                spotColor = InkBlack,
            )
            .clip(topCorners)
            .background(MaterialTheme.colorScheme.surface)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(top = 14.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        HomeTab.entries.forEach { tab ->
            BottomBarItem(
                tab = tab,
                selected = tab == selected,
                onClick = { onSelect(tab) },
            )
        }
    }
}

@Composable
private fun BottomBarItem(
    tab: HomeTab,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val inter = interFontFamily()
    val tint: Color = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    val interaction = remember { MutableInteractionSource() }
    Column(
        modifier = Modifier
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        NavIcon(glyph = tab.glyph, color = tint)
        Spacer(Modifier.height(4.dp))
        Text(
            text = tab.label,
            style = MaterialTheme.typography.labelMedium,
            fontFamily = inter,
            color = tint,
        )
    }
}
