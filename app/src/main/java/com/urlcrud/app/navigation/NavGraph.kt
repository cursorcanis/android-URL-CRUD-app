package com.urlcrud.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.urlcrud.app.presentation.add_edit_url.AddEditUrlScreen
import com.urlcrud.app.presentation.url_list.UrlListScreen

/**
 * Navigation routes
 */
sealed class Screen(val route: String) {
    object UrlList : Screen("url_list")
    object AddUrl : Screen("add_url")
    object EditUrl : Screen("edit_url/{urlId}") {
        fun createRoute(urlId: Long) = "edit_url/$urlId"
    }
}

/**
 * Navigation graph for the app
 */
@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.UrlList.route
    ) {
        composable(Screen.UrlList.route) {
            UrlListScreen(
                onNavigateToAddUrl = {
                    navController.navigate(Screen.AddUrl.route)
                },
                onNavigateToEditUrl = { urlId ->
                    navController.navigate(Screen.EditUrl.createRoute(urlId))
                }
            )
        }

        composable(Screen.AddUrl.route) {
            AddEditUrlScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.EditUrl.route,
            arguments = listOf(
                navArgument("urlId") {
                    type = NavType.LongType
                }
            )
        ) {
            AddEditUrlScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
