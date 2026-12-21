package screens


import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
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
fun FilmDataScreen(
    navController: NavController,
    filmId: Int,
){
    val savedStateHandle=navController.currentBackStackEntry?.savedStateHandle
    val context=LocalContext.current
    val generoList=context.resources.getStringArray(R.array.genero_list)
    val formatoList=context.resources.getStringArray(R.array.formato_list)
    val film: Film= FilmDataSource.films[filmId]


    Scaffold(
        topBar = { BarraSuperiorComun(navController, stringResource(R.string.datosPelicula)) },
    ){innerPadding ->
        Column(
            Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally){
            Row(Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically){

                if (savedStateHandle!= null){
                    val result by savedStateHandle.getLiveData<Int>("key_result").observeAsState()
                    if(result == Activity.RESULT_OK){
                        Text(stringResource(R.string.peliculaEditada), fontSize = MaterialTheme.typography.bodySmall.fontSize)
                    }
                }
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(stringResource(R.string.datosPelicula))
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Image(
                        painter= painterResource(id= film.imageResId),
                        stringResource(R.string.cartelPelicula),
                        modifier = Modifier
                            .size(100.dp)
                            .clip(RectangleShape)

                    )
                }
                Column {
                    Text(
                        text= film.title.toString(),
                        color=MaterialTheme.colorScheme.primary,
                        fontSize = MaterialTheme.typography.titleMedium.fontSize,
                        modifier = Modifier.padding(bottom = 10.dp)

                    )
                    Text(film.year.toString())
                    Text(film.director.toString())
                    Text(generoList[film.genre])
                    Text(formatoList[film.format])
                    Text(film.comments.toString())
                    Button(
                        onClick = {
                            abrirPaginaWeb(film.imdbUrl.toString(),
                                context)
                        },
                    ){ Text(stringResource(R.string.imdb))}

                }
            }
          /*  Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {navController.navigate("data/Película C")}) {Text(stringResource(R.string.peliculaRelacionada)) }
            }*/
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {navController.navigate("edit/$filmId")}) {Text(stringResource(R.string.editarPelicula)) }
                Button(onClick = {navController.popBackStack("list", false)}) {Text(stringResource(R.string.volverPrincipal)) }
            }
    }
    }
}
@Preview(showBackground = true)
@Composable
fun FilmDataScreenPreview() {
    FilmotecaTheme {
        FilmDataScreen(rememberNavController(),0)
    }
}
