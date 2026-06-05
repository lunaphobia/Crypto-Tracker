package app.example.cryptotracker.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.favoriteCoinDataStore by preferencesDataStore(name = "favorite_coins")

@Singleton
class FavoriteCoinStorage @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val favoriteIdsKey = stringSetPreferencesKey("favorite_coin_ids")

    val favoriteIds: Flow<Set<String>> = context.favoriteCoinDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[favoriteIdsKey] ?: emptySet()
        }

    suspend fun toggleFavorite(coinId: String) {
        context.favoriteCoinDataStore.edit { preferences ->
            val currentIds = preferences[favoriteIdsKey] ?: emptySet()
            preferences[favoriteIdsKey] = if (coinId in currentIds) {
                currentIds - coinId
            } else {
                currentIds + coinId
            }
        }
    }
}
