package com.example.lenskartapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lenskartapp.ui.screens.CartScreen
import com.example.lenskartapp.ui.screens.HomeScreen
import com.example.lenskartapp.ui.screens.ProductDetailScreen
import com.example.lenskartapp.ui.theme.ShopAppTheme
import com.example.lenskartapp.viewmodel.ShopViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShopAppTheme {
                val navController = rememberNavController()
                val viewModel: ShopViewModel = viewModel()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            viewModel = viewModel,
                            onNavigateToCart = { navController.navigate("cart") },
                            onNavigateToDetail = { productId -> navController.navigate("detail/$productId") }
                        )
                    }
                    composable("cart") {
                        CartScreen(
                            viewModel = viewModel,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        route = "detail/{productId}",
                        arguments = listOf(navArgument("productId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val productId = backStackEntry.arguments?.getInt("productId") ?: return@composable
                        ProductDetailScreen(
                            productId = productId,
                            viewModel = viewModel,
                            onNavigateBack = { navController.popBackStack() },
                            onNavigateToCart = { navController.navigate("cart") }
                        )
                    }
                }
            }
        }
    }
}
