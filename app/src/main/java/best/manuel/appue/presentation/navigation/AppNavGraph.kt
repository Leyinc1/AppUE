package best.manuel.appue.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import best.manuel.appue.presentation.auth.LoginScreen
import best.manuel.appue.presentation.auth.RegisterScreen
import best.manuel.appue.presentation.home.HomeScreen
@Composable
fun AppNavGraph(){

    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "login"){

        composable ("register"){ RegisterScreen(navController) }
        composable ("login"){ LoginScreen(navController) }
        composable ("home"){ HomeScreen(navController) }
    }
}