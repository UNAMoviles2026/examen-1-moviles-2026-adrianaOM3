package com.moviles.examenmoviles.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun NavHost(
    navController1: rememberNavController,
    startDestination: Spaces,
    modifier: Modifier,
    function: () -> composable
) {
    val navController = rememberNavController()
    var successMessage by rememberSaveable { mutableStateOf<String?>(null) }

    NavHost(
        navController = navController,
        startDestination = AppDestinations.Spaces,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(route = AppDestinations.Spaces) {
            SpaceScreen(
                onLoginClick = {
                    successMessage = "Login successful"
                    navController.navigate(AppDestinations.Spaces) {
                        popUpTo(AppDestinations.Spaces) {
                            inclusive = true
                        }
                    }
                }
            )
        }


    }
}











