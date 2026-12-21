package screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.campusdigitalfp.filmoteca.R
import com.campusdigitalfp.filmoteca.ui.theme.FilmotecaTheme
import common.BarraSuperiorComun
import data.Film
import data.FilmDataSource

@Composable
fun FilmListScreen(navController: NavController){
    Scaffold(
        topBar = { BarraSuperiorComun(navController, stringResource(R.string.listaPeliculas), false)}
    ) { innerPadding->

        Column(
            Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            LazyColumn(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()) {
                items(FilmDataSource.films){film->
                    ShowFilm(navController, film)
                }

            }
           /* Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button(onClick ={navController.navigate("data/Pelicula A")} ) {Text(stringResource(R.string.btnPeliculaA)) }
            }
            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button(onClick ={navController.navigate("data/Pelicula B")} ) {Text(stringResource(R.string.btnPeliculaB)) }
            }*/
            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button (onClick = {navController.navigate("about")}) {Text(stringResource(R.string.acercaDe))} }
        }
    }
}
@Composable
fun ShowFilm(navController: NavController, film: Film){
    Row(
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = {navController.navigate("datos/${film.id}")}),
        verticalAlignment = Alignment.CenterVertically

    ){
        Image(
            painter= painterResource(film.imageResId),
            contentDescription=stringResource(R.string.cartelPelicula),
            modifier = Modifier.padding(9.dp).size(75.dp)
        )
        Column(modifier = Modifier.weight(1f)){
            film.title?.let {
                Text(
                    text=it,
                    color= MaterialTheme.colorScheme.primary,
                    fontSize = MaterialTheme.typography.titleMedium.fontSize
                )
            }
            film.director?.let {
                Text(
                    text=it,
                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                )
            }

        }
    }
}


@Preview(showBackground = true)
@Composable
fun FilmListScreenPreview() {
    FilmotecaTheme {
        FilmListScreen(rememberNavController())
    }
}