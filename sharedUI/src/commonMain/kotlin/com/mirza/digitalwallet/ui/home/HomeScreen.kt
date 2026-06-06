package com.mirza.digitalwallet.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.components.BalanceSection
import com.mirza.digitalwallet.ui.home.components.CardsCarousel
import com.mirza.digitalwallet.ui.home.components.FinanceRow
import com.mirza.digitalwallet.ui.home.components.HomeBottomBar
import com.mirza.digitalwallet.ui.home.components.HomeTab
import com.mirza.digitalwallet.ui.home.components.HomeTopBar
import com.mirza.digitalwallet.ui.home.components.TransactionsList
import com.mirza.digitalwallet.ui.theme.LavenderTop
import com.mirza.digitalwallet.ui.theme.SurfaceWhite
import com.mirza.digitalwallet.ui.theme.WalletTheme

@Composable
fun HomeScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    state: HomeState = remember { sampleHomeState() },
) {
    var selectedTab by remember { mutableStateOf(HomeTab.Home) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0f to LavenderTop,
                    0.35f to SurfaceWhite,
                    1f to SurfaceWhite,
                )
            ),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .windowInsetsPadding(WindowInsets.statusBars),
        ) {
            Spacer(Modifier.height(12.dp))
            HomeTopBar(
                name = state.userName,
                initials = state.initials,
                onNotifications = {},
                modifier = Modifier.padding(horizontal = 24.dp),
            )

            Spacer(Modifier.height(24.dp))
            BalanceSection(
                totalBalance = state.totalBalance,
                modifier = Modifier.padding(horizontal = 24.dp),
            )

            Spacer(Modifier.height(24.dp))
            CardsCarousel(cards = state.cards, onAddCard = {})

            Spacer(Modifier.height(28.dp))
            FinanceRow(items = state.finance, onItemClick = {})

            Spacer(Modifier.height(28.dp))
            TransactionsList(transactions = state.transactions, onSeeAll = {})

            Spacer(Modifier.height(16.dp))
        }

        HomeBottomBar(
            selected = selectedTab,
            onSelect = { tab ->
                if (tab == HomeTab.More) onBack() else selectedTab = tab
            },
        )
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    WalletTheme {
        HomeScreen(onBack = {})
    }
}
