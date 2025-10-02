package com.readymon.bookstore.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.readymon.bookstore.ui.screens.*
import com.readymon.bookstore.viewmodel.AuthViewModel
import com.readymon.bookstore.viewmodel.FavoritesViewModel

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object Home : Screen("home")
    object Detail : Screen("detail/{bookId}") {
        fun createRoute(bookId: String) = "detail/$bookId"
    }
    object Favorites : Screen("favorites")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()


    val authState by authViewModel.authState.collectAsState()
    val favoritesViewModel: FavoritesViewModel = viewModel(
        key = if (authState.isAuthenticated) "authenticated" else "anonymous"
    )

    NavHost(
        navController = navController,
        startDestination = Screen.Auth.route
    ) {
        composable(Screen.Auth.route) {
            AuthScreen(
                authViewModel = authViewModel,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onBookClick = { bookId ->
                    navController.navigate(Screen.Detail.createRoute(bookId))
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                },
                onLogout = {
                    authViewModel.signOut()
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId") ?: ""
            DetailScreen(
                bookId = bookId,
                favoritesViewModel = favoritesViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                favoritesViewModel = favoritesViewModel,
                onBookClick = { bookId ->
                    navController.navigate(Screen.Detail.createRoute(bookId))
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}