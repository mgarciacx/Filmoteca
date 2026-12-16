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
        composable ("data/{nombre}",
            arguments=listOf(navArgument("nombre") {type = NavType.StringType}))
            {backStackEntry ->
                val peliculaId =backStackEntry.arguments?.getString("nombre")?:""
                FilmDataScreen(navController, peliculaId)
            }
        composable("edit"){screens.FilmEditScreen(navController)}
    }
}