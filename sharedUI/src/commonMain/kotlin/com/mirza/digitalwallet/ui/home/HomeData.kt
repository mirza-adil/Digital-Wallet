package com.mirza.digitalwallet.ui.home

/** Visual style of a wallet card, mapped to a gradient in the UI layer. */
enum class CardStyle { Purple, Dark, Pink }

/** Accent palette used by the finance feature tiles. */
enum class FinanceAccent { Purple, Teal, Pink }

/** Pictogram drawn for a finance tile or transaction row. */
enum class WalletGlyph { Star, Chart, Payment, Investments, Cart, Transfer }

data class WalletCard(
    val label: String,
    val amount: String,
    val maskedNumber: String,
    val expiry: String,
    val style: CardStyle,
)

data class FinanceItem(
    val title: String,
    val glyph: WalletGlyph,
    val accent: FinanceAccent,
)

data class Transaction(
    val title: String,
    val time: String,
    val amount: String,
    val category: String,
    val incoming: Boolean,
    val glyph: WalletGlyph,
)

data class HomeState(
    val userName: String,
    val initials: String,
    val totalBalance: String,
    val cards: List<WalletCard>,
    val finance: List<FinanceItem>,
    val transactions: List<Transaction>,
)

/** Static demo content mirroring the reference design. */
fun sampleHomeState(): HomeState = HomeState(
    userName = "Mirza Adil",
    initials = "MA",
    totalBalance = "$8 600",
    cards = listOf(
        WalletCard("Salary", "$2 230", "** 6917", "01/04", CardStyle.Purple),
        WalletCard("Credit card", "$5 230", "** 4433", "02/04", CardStyle.Dark),
        WalletCard("Credit card", "$ 983", "** 1788", "03/04", CardStyle.Pink),
    ),
    finance = listOf(
        FinanceItem("My bonuses", WalletGlyph.Star, FinanceAccent.Purple),
        FinanceItem("Finance analysis", WalletGlyph.Chart, FinanceAccent.Teal),
        FinanceItem("Payment", WalletGlyph.Payment, FinanceAccent.Purple),
        FinanceItem("Investments", WalletGlyph.Investments, FinanceAccent.Pink),
    ),
    transactions = listOf(
        Transaction("Supermarket", "Today, 16:40", "-40$", "payment", incoming = false, glyph = WalletGlyph.Cart),
        Transaction("Kapital Bank", "Today, 12:30", "+20$", "transfer", incoming = true, glyph = WalletGlyph.Transfer),
    ),
)
