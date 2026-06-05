package app.example.cryptotracker.domain.use_case.toggle_favorite

import app.example.cryptotracker.domain.repository.CoinRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    suspend operator fun invoke(coinId: String) {
        repository.toggleFavorite(coinId)
    }
}
