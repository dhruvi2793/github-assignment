@file:OptIn(ExperimentalMaterial3Api::class)

package com.app.assignment.ui.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.assignment.ui.screens.Home
import com.app.assignment.ui.screens.RepoDetails
import com.app.assignment.ui.viewmodel.UserViewModel

/*
This navigation graph handles:
- Home screen
- Details screen
- Argument passing
*/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNav(viewModel: UserViewModel = hiltViewModel()) {

    val navController = rememberNavController()

    // Navigation graph defining Home and Repo Details screens
    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            Home(viewModel, navController)
        }

        composable("details/{name}/{forks}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val forks = backStackEntry.arguments?.getString("forks")?.toIntOrNull() ?: 0
            RepoDetails(name, forks, navController)
        }
    }
}