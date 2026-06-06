package com.mirza.digitalwallet.ui.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.icons.ChevronRightIcon
import com.mirza.digitalwallet.ui.home.icons.PlusIcon
import com.mirza.digitalwallet.ui.theme.interFontFamily

enum class SectionAction { None, Add, SeeAll }

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    action: SectionAction = SectionAction.None,
    onAction: () -> Unit = {},
) {
    val inter = interFontFamily()
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            fontFamily = inter,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        when (action) {
            SectionAction.None -> Unit
            SectionAction.Add -> Row(
                modifier = Modifier
                    .clickable(onClick = onAction)
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Add",
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = inter,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.width(4.dp))
                PlusIcon(color = MaterialTheme.colorScheme.primary, size = 14.dp)
            }
            SectionAction.SeeAll -> Row(
                modifier = Modifier
                    .clickable(onClick = onAction)
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "See all",
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = inter,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.width(4.dp))
                ChevronRightIcon(color = MaterialTheme.colorScheme.primary, size = 14.dp)
            }
        }
    }
}
