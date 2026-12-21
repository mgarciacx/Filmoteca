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
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun FilmListScreen(navController: NavController) {
    Scaffold(
        topBar = {
            BarraSuperiorComun(
                navController,
                stringResource(R.string.listaPeliculas),
                false,
                actions = {
                    var menuExpanded by remember { mutableStateOf(false) }
                    val tituloPredef=stringResource(R.string.peliculaPredef)
                    val directorPredef=stringResource(R.string.directorPredef)
                    Box {
                        IconButton(onClick = { menuExpanded = true }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Más opciones"
                            )
                        }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.añadirPelicula))},
                                onClick = {
                                    val nueva= Film()
                                    nueva.id= FilmDataSource.films.size
                                    nueva.title=tituloPredef
                                    nueva.director=directorPredef
                                    nueva.imageResId=R.drawable.pred_image
                                    nueva.format=0
                                    nueva.genre=0
                                    nueva.year=1997
                                    nueva.imdbUrl
                                    nueva.comments
                                    FilmDataSource.films.add(nueva)
                                    menuExpanded=false
                                }
                            )
                            DropdownMenuItem(
                                text = {Text( stringResource(R.string.acercaDe)) },
                                onClick = {
                                    navController.navigate("about")
                                    menuExpanded = false
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(FilmDataSource.films) { film ->
                    ShowFilm(navController, film)
                }

            }
            /* Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button(onClick ={navController.navigate("data/Pelicula A")} ) {Text(stringResource(R.string.btnPeliculaA)) }
            }
            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button(onClick ={navController.navigate("data/Pelicula B")} ) {Text(stringResource(R.string.btnPeliculaB)) }

            Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
                Button (onClick = {navController.navigate("about")}) {Text(stringResource(R.string.acercaDe))} }
        }*/}
        }
    }
    @Composable
    fun ShowFilm(navController: NavController, film: Film) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .clickable(onClick = { navController.navigate("datos/${film.id}") }),
            verticalAlignment = Alignment.CenterVertically

        ) {
            Image(
                painter = painterResource(film.imageResId),
                contentDescription = stringResource(R.string.cartelPelicula),
                modifier = Modifier.padding(9.dp).size(75.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                film.title?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = MaterialTheme.typography.titleMedium.fontSize
                    )
                }
                film.director?.let {
                    Text(
                        text = it,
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
