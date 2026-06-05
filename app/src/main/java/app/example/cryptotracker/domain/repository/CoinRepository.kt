package app.example.cryptotracker.domain.repository

import app.example.cryptotracker.data.remote.dto.CoinDescriptionDto
import app.example.cryptotracker.data.remote.dto.CoinMarketDto
import kotlinx.coroutines.flow.Flow

interface CoinRepository {

    suspend fun getCoins(): List<CoinMarketDto>

    suspend fun getCoinMarketById(coinId: String): CoinMarketDto?

    suspend fun getCoinDescription(coinId: String): CoinDescriptionDto

    fun observeFavoriteIds(): Flow<Set<String>>

    suspend fun toggleFavorite(coinId: String)
}
