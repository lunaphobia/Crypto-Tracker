package app.example.cryptotracker.domain.use_case.get_coins

import app.example.cryptotracker.common.Resource
import app.example.cryptotracker.data.remote.dto.toCoin
import app.example.cryptotracker.domain.model.Coin
import app.example.cryptotracker.domain.repository.CoinRepository
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException

class GetCoinsUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(): Flow<Resource<List<Coin>>> = flow<Resource<List<Coin>>> {
        emit(Resource.Loading())
        val marketCoins = repository.getCoins()
        emitAll(
            repository.observeFavoriteIds().map { favoriteIds ->
                Resource.Success(marketCoins.map { it.toCoin(isFavorite = it.id in favoriteIds) })
            }
        )
    }.catch { throwable ->
        emit(Resource.Error(message = throwable.toUserMessage()))
    }

    private fun Throwable.toUserMessage(): String {
        return when (this) {
            is HttpException -> "Could not load coin prices. Error code: ${code()}."
            is IOException -> "No internet connection. Check your network."
            else -> localizedMessage ?: "An unexpected error occurred."
        }
    }
}
