package app.example.cryptotracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import app.example.cryptotracker.common.Constants
import app.example.cryptotracker.presentation.coin_detail.CoinDetailScreen
import app.example.cryptotracker.presentation.coin_list.CoinListScreen
import app.example.cryptotracker.presentation.ui.theme.CryptoTrackerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CryptoTrackerApp()
                }
            }
        }
    }
}

@Composable
private fun CryptoTrackerApp(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.CoinListScreen.route
    ) {
        composable(route = Screen.CoinListScreen.route) {
            CoinListScreen(
                onCoinClick = { coinId ->
                    navController.navigate(Screen.CoinDetailScreen.createRoute(coinId))
                }
            )
        }
        composable(
            route = "${Screen.CoinDetailScreen.route}/{${Constants.PARAM_COIN_ID}}"
        ) {
            CoinDetailScreen(onBackClick = navController::navigateUp)
        }
    }
}
