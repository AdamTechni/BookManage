package com.example.bookmanage.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bookmanage.data.local.ThemeManager
import com.example.bookmanage.ui.screens.BookDetailScreen
import com.example.bookmanage.ui.screens.FavoritesScreen
import com.example.bookmanage.ui.screens.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Favorites : Screen("favorites")
    object BookDetail : Screen("book_detail/{workId}") {
        fun createRoute(workId: String) = "book_detail/$workId"
    }
}

@Composable
fun BookExplorerNavigation(themeManager: ThemeManager) {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onBookClick = { workId ->
                    navController.navigate(Screen.BookDetail.createRoute(workId))
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                },
                themeManager = themeManager
            )
        }
        
        composable(
            route = Screen.BookDetail.route,
            arguments = listOf(
                navArgument("workId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val workId = backStackEntry.arguments?.getString("workId") ?: return@composable
            BookDetailScreen(
                workId = workId,
                onBackClick = { navController.navigateUp() }
            )
        }
        
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onBookClick = { workId ->
                    navController.navigate(Screen.BookDetail.createRoute(workId))
                },
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}
