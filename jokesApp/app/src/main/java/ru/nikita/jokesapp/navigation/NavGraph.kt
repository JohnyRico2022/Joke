package ru.nikita.jokesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.nikita.jokesapp.ui.JokesScreen
import ru.nikita.jokesapp.ui.HomeScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onCategoryClick = { category ->
                    navController.navigate(Screen.Jokes.createRoute(category))
                }
            )
        }

        composable(
            route = Screen.Jokes.route,
            arguments = listOf(
                navArgument("category") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "IT"
            JokesScreen(
                category = category,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}