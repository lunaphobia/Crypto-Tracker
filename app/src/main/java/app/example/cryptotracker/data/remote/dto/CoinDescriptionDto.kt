package app.example.cryptotracker.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CoinDescriptionDto(
    val id: String?,
    val symbol: String?,
    val name: String?,
    val description: CoinDescriptionTextDto?
)

data class CoinDescriptionTextDto(
    @SerializedName("en")
    val english: String?
)
