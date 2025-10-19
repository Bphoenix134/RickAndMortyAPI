package com.example.rickandmortyapi.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmortyapi.presentation.ui.screen.CharacterDetailScreen
import com.example.rickandmortyapi.presentation.ui.screen.CharactersScreen
import com.example.rickandmortyapi.presentation.ui.screen.FilterScreen

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = "characters"
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable("characters") {
            CharactersScreen(
                onCharacterClick = { id ->
                    navController.navigate("detail/$id")
                },
                onFilterClick = {
                    navController.navigate("filters")
                }
            )
        }
        composable("filters") {
            FilterScreen(
                navController = navController
            )
        }
        composable(
            "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            CharacterDetailScreen(
                characterId = id,
                navController = navController
            )
        }
    }
}