package br.com.rm558179.cp03.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import br.com.rm558179.cp03.model.FiapFood
import br.com.rm558179.cp03.ui.screens.FiapFoodScreen
import br.com.rm558179.cp03.ui.screens.FoodScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {

    }
}