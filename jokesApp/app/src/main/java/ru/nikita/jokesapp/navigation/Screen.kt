package ru.nikita.jokesapp.navigation

sealed class Screen(val route: String) {

    object Home : Screen ("home")
    object Jokes : Screen ("jokes/{category}") {
        fun createRoute(category:String) = "Jokes/$category"
    }
}