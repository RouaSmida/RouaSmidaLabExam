package com.example.labexam.navigation

/**
 * Sealed class defining all navigation routes in the app
 * Provides type-safe navigation with arguments
 */
sealed class NavigationRoute(val route: String) {
    /**
     * Splash screen shown on app launch
     */
    object Splash : NavigationRoute("splash")

    /**
     * Main menu screen with quiz categories
     */
    object Menu : NavigationRoute("menu")

    /**
     * Category selection screen
     */
    object Category : NavigationRoute("category")

    /**
     * Difficulty selection screen
     */
    object Difficulty : NavigationRoute("difficulty")

    /**
     * Quiz playing screen
     * @param category Category name being played (Islamic)
     */
    class Quiz(category: String = "Islamic", difficulty: String = "Easy") : NavigationRoute("quiz/$category/$difficulty") {
        companion object {
            const val BASE_ROUTE = "quiz/{category}/{difficulty}"
            const val CATEGORY_ARG = "category"
            const val DIFFICULTY_ARG = "difficulty"
        }
    }

    /**
     * Results screen shown after quiz completion
     */
    object Result : NavigationRoute("result")

    companion object {
        /**
         * Get all top-level routes for bottom navigation
         */
        fun getTopLevelRoutes(): List<String> = listOf(
            Splash.route,
            Menu.route,
            Category.route,
            Result.route
        )
    }
}

