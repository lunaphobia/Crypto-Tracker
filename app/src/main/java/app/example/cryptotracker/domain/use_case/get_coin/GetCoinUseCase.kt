package app.example.cryptotracker.domain.use_case.get_coin

import app.example.cryptotracker.common.Resource
import app.example.cryptotracker.data.remote.dto.toCoinDetail
import app.example.cryptotracker.domain.model.CoinDetail
import app.example.cryptotracker.domain.repository.CoinRepository
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException

class GetCoinUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(coinId: String): Flow<Resource<CoinDetail>> = flow<Resource<CoinDetail>> {
        emit(Resource.Loading())
        val marketCoin = repository.getCoinMarketById(coinId)
            ?: throw IllegalArgumentException("Coin not found.")
        val description = runCatching {
            repository.getCoinDescription(coinId)
                .description
                ?.english
                ?.toPlainPreview()
        }.getOrNull()
            ?.takeIf { it.isNotBlank() }
            ?: "Description is temporarily unavailable."

        emitAll(
            repository.observeFavoriteIds().map { favoriteIds ->
                Resource.Success(
                    marketCoin.toCoinDetail(
                        description = description,
                        isFavorite = coinId in favoriteIds
                    )
                )
            }
        )
    }.catch { throwable ->
        emit(Resource.Error(message = throwable.toUserMessage()))
    }

    private fun String.toPlainPreview(): String {
        val text = replace(Regex("<[^>]*>"), " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&nbsp;", " ")
            .replace(Regex("\\s+"), " ")
            .trim()

        return if (text.length > DESCRIPTION_LIMIT) {
            text.take(DESCRIPTION_LIMIT).trimEnd() + "..."
        } else {
            text
        }
    }

    private fun Throwable.toUserMessage(): String {
        return when (this) {
            is HttpException -> "Could not load coin details. Error code: ${code()}."
            is IOException -> "No internet connection. Check your network."
            else -> localizedMessage ?: "An unexpected error occurred."
        }
    }

    private companion object {
        const val DESCRIPTION_LIMIT = 700
    }
}
