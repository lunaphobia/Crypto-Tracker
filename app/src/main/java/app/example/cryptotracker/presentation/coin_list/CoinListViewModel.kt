package app.example.cryptotracker.presentation.coin_list

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.example.cryptotracker.common.Resource
import app.example.cryptotracker.domain.model.Coin
import app.example.cryptotracker.domain.use_case.get_coins.GetCoinsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@HiltViewModel
class CoinListViewModel @Inject constructor(
    private val getCoinsUseCase: GetCoinsUseCase
) : ViewModel() {

    private val _state = mutableStateOf(CoinListState())
    val state: State<CoinListState> = _state

    private var coinsJob: Job? = null
    private var allCoins: List<Coin> = emptyList()

    init {
        loadCoins(isRefresh = false)
    }

    fun onSearchQueryChange(query: String) {
        _state.value = _state.value.copy(
            searchQuery = query,
            coins = allCoins.filterBy(query)
        )
    }

    fun refreshCoins() {
        loadCoins(isRefresh = true)
    }

    private fun loadCoins(isRefresh: Boolean) {
        coinsJob?.cancel()
        coinsJob = getCoinsUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    allCoins = result.data ?: emptyList()
                    _state.value = _state.value.copy(
                        isLoading = false,
                        isRefreshing = false,
                        coins = allCoins.filterBy(_state.value.searchQuery),
                        error = ""
                    )
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        isRefreshing = false,
                        error = result.message ?: "An unexpected error occurred."
                    )
                }
                is Resource.Loading -> {
                    _state.value = _state.value.copy(
                        isLoading = !isRefresh && allCoins.isEmpty(),
                        isRefreshing = isRefresh,
                        error = ""
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    private fun List<Coin>.filterBy(query: String): List<Coin> {
        val normalizedQuery = query.trim()
        if (normalizedQuery.isBlank()) return this

        return filter { coin ->
            coin.name.contains(normalizedQuery, ignoreCase = true) ||
                coin.symbol.contains(normalizedQuery, ignoreCase = true)
        }
    }
}
