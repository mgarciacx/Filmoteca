package screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.campusdigitalfp.filmoteca.R
import common.BarraSuperiorComun

@Composable
fun FilmListScreen(navController: NavController){
    Scaffold(
        topBar = { BarraSuperiorComun(navController, stringResource(R.string.listaPeliculas), false)}
    ) { innerPadding->
        Column(
            Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button(onClick ={navController.navigate("data/Pelicula A")} ) {Text(stringResource(R.string.btnPeliculaA)) }
            }
            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button(onClick ={navController.navigate("data/Pelicula B")} ) {Text(stringResource(R.string.btnPeliculaB)) }
            }
            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button (onClick = {navController.navigate("about")}) {Text(stringResource(R.string.acercaDe))} }
        }
    }
}