package navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun Navigation(){
    val navController= rememberNavController()
    NavHost(navController=navController, startDestination = "list") {
        composable("list"){screens.FilmListScreen(navController) }
        composable("about"){screens.AboutScreen(navController)}
        composable ("data"){screens.FilmDataScreen(navController)}
        composable("edit"){screens.FilmEditScreen(navController)}
    }
}