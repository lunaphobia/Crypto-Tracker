package app.example.cryptotracker.presentation.coin_list

import app.example.cryptotracker.domain.model.Coin

data class CoinListState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val coins: List<Coin> = emptyList(),
    val searchQuery: String = "",
    val error: String = ""
)
