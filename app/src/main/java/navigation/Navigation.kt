package navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import screens.FilmDataScreen


@Composable
fun Navigation(){
    val navController= rememberNavController()
    NavHost(navController=navController, startDestination = "list") {
        composable("list"){screens.FilmListScreen(navController) }
        composable("about"){screens.AboutScreen(navController)}
        composable ("datos/{filmId}",
            arguments=listOf(navArgument("filmId") {type = NavType.IntType}))
            {backStackEntry ->
                val peliculaId =backStackEntry.arguments?.getInt("filmId")?:0
                FilmDataScreen(navController, peliculaId)
            }
        composable("edit/{filmId}",
            arguments=listOf(navArgument("filmId") {type = NavType.IntType}))
            {backStackEntry ->
            val filmId =backStackEntry.arguments?.getInt("filmId")?:0
            screens.FilmEditScreen(navController, filmId)}
    }
}