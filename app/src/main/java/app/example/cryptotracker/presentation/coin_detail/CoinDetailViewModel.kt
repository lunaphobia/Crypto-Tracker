package app.example.cryptotracker.presentation.coin_detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.example.cryptotracker.common.Constants
import app.example.cryptotracker.common.Resource
import app.example.cryptotracker.domain.use_case.get_coin.GetCoinUseCase
import app.example.cryptotracker.domain.use_case.toggle_favorite.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@HiltViewModel
class CoinDetailViewModel @Inject constructor(
    private val getCoinUseCase: GetCoinUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(CoinDetailState())
    val state: State<CoinDetailState> = _state

    private val coinId: String? = savedStateHandle[Constants.PARAM_COIN_ID]

    init {
        coinId?.let(::getCoin)
    }

    fun toggleFavorite() {
        val id = coinId ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(id)
        }
    }

    private fun getCoin(coinId: String) {
        getCoinUseCase(coinId).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = CoinDetailState(coin = result.data)
                }
                is Resource.Error -> {
                    _state.value = CoinDetailState(
                        error = result.message ?: "An unexpected error occurred."
                    )
                }
                is Resource.Loading -> {
                    _state.value = _state.value.copy(isLoading = true, error = "")
                }
            }
        }.launchIn(viewModelScope)
    }
}
