package app.example.cryptotracker.data.repository

import app.example.cryptotracker.data.local.FavoriteCoinStorage
import app.example.cryptotracker.data.remote.CoinGeckoApi
import app.example.cryptotracker.data.remote.dto.CoinDescriptionDto
import app.example.cryptotracker.data.remote.dto.CoinMarketDto
import app.example.cryptotracker.domain.repository.CoinRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinGeckoApi,
    private val favoriteCoinStorage: FavoriteCoinStorage
) : CoinRepository {

    override suspend fun getCoins(): List<CoinMarketDto> {
        return api.getCoinMarkets()
    }

    override suspend fun getCoinMarketById(coinId: String): CoinMarketDto? {
        return api.getCoinMarkets(ids = coinId, perPage = 1).firstOrNull()
    }

    override suspend fun getCoinDescription(coinId: String): CoinDescriptionDto {
        return api.getCoinDescription(coinId)
    }

    override fun observeFavoriteIds(): Flow<Set<String>> {
        return favoriteCoinStorage.favoriteIds
    }

    override suspend fun toggleFavorite(coinId: String) {
        favoriteCoinStorage.toggleFavorite(coinId)
    }
}
