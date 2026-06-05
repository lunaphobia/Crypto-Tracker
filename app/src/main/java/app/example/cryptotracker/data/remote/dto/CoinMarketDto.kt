package app.example.cryptotracker.data.remote.dto

import app.example.cryptotracker.domain.model.Coin
import app.example.cryptotracker.domain.model.CoinDetail
import com.google.gson.annotations.SerializedName

data class CoinMarketDto(
    val id: String,
    val symbol: String,
    val name: String,
    val image: String?,
    @SerializedName("current_price")
    val currentPrice: Double?,
    @SerializedName("market_cap")
    val marketCap: Long?,
    @SerializedName("market_cap_rank")
    val marketCapRank: Int?,
    @SerializedName("high_24h")
    val high24h: Double?,
    @SerializedName("low_24h")
    val low24h: Double?,
    @SerializedName("price_change_percentage_24h")
    val priceChangePercentage24h: Double?
)

fun CoinMarketDto.toCoin(isFavorite: Boolean): Coin {
    return Coin(
        id = id,
        name = name,
        symbol = symbol.uppercase(),
        imageUrl = image.orEmpty(),
        currentPrice = currentPrice,
        priceChangePercentage24h = priceChangePercentage24h,
        isFavorite = isFavorite
    )
}

fun CoinMarketDto.toCoinDetail(description: String, isFavorite: Boolean): CoinDetail {
    return CoinDetail(
        id = id,
        name = name,
        symbol = symbol.uppercase(),
        imageUrl = image.orEmpty(),
        currentPrice = currentPrice,
        marketCap = marketCap,
        marketCapRank = marketCapRank,
        high24h = high24h,
        low24h = low24h,
        priceChangePercentage24h = priceChangePercentage24h,
        description = description,
        isFavorite = isFavorite
    )
}
