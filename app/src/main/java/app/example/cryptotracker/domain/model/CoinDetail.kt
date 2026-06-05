package app.example.cryptotracker.domain.model

data class CoinDetail(
    val id: String,
    val name: String,
    val symbol: String,
    val imageUrl: String,
    val currentPrice: Double?,
    val marketCap: Long?,
    val marketCapRank: Int?,
    val high24h: Double?,
    val low24h: Double?,
    val priceChangePercentage24h: Double?,
    val description: String,
    val isFavorite: Boolean
)
