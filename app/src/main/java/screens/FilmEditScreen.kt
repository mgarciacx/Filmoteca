package screens


import android.app.Activity.RESULT_CANCELED
import android.app.Activity.RESULT_OK
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.campusdigitalfp.filmoteca.R
import com.campusdigitalfp.filmoteca.ui.theme.FilmotecaTheme
import common.BarraSuperiorComun
import data.FilmDataSource


@Composable
fun FilmEditScreen(
    navController: NavController,
    filmId:Int,
){
    //Objecto película
    val film= FilmDataSource.films[filmId]

    //Variables de los TextField
    var imagen by remember { mutableIntStateOf(film.imageResId) }
    var titulo by remember{ mutableStateOf(film.title ?:"") }
    var director by remember{ mutableStateOf(film.director ?:"") }
    var anyo by remember { mutableIntStateOf (film.year)}
    var url by remember { mutableStateOf(film.imdbUrl ?:"") }
    var comentarios by remember { mutableStateOf(film.comments ?:"") }

    //Variables del menú que selecciona el género
    var expandedGenero by remember {mutableStateOf(false)}
    var genero by remember { mutableIntStateOf(film.genre) }

    //Variables del menú que selecciona el formato
    var expandedFormato by remember { mutableStateOf(false) }
    var formato by remember { mutableIntStateOf(film.format) }

    //Lista para los items de los menus
    val context= LocalContext.current
    val generoList =context.resources.getStringArray(R.array.genero_list).toList()
    val formatoList=context.resources.getStringArray(R.array.formato_list).toList()

    //Etiqueta para filtrar en LogCat
    val tag = "FilmEditScreen"

    /**
     * Actualiza las variables con los datos recogidos en el formulario de edición
     */
    fun guardar(){
        film.title=titulo
        film.director=director
        film.year =anyo
        film.imdbUrl=url
        film.format=formato
        film.genre=genero
        film.comments=comentarios
        film.imageResId=imagen

        Log.d(tag, "Campos actualizados")
    }

    Scaffold(
        topBar = { BarraSuperiorComun(navController, titulo = stringResource(R.string.editarPelicula), onBack = { cerrarResultado(navController, RESULT_CANCELED, tag) }) }
    ) { innerPadding->
        Column(
            Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally){
            Row(Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically){

                Image(
                    painter = painterResource(imagen),
                    contentDescription = stringResource(R.string.descripcionPred_image),
                    Modifier.padding(8.dp).size(75.dp)
                )

                Button(onClick = {Log.i(tag, "Botón sin funcionalidad (tomar fotografía)")}, Modifier.padding(6.dp)){Text(stringResource(R.string.tomarFoto))}
                Button(onClick = {Log.i(tag, "Botón sin funcionalidad (seleccionar fotografía)")},  Modifier.padding(6.dp)){Text(stringResource(R.string.seleccionarFoto))}

            }

            TextField(
                value=titulo,
                label={Text(stringResource(R.string.lblTitulo))},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                onValueChange = {titulo=it}

            )

            TextField(
                value=director,
                label={Text(stringResource(R.string.lblDirector))},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                onValueChange = {director=it}
            )

            TextField(
                value=anyo.toString(),
                label= {Text(stringResource(R.string.lblAnyo))},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                onValueChange = {anyo=it.toIntOrNull() ?: anyo},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

            )
            //Menu genero: accion, drama, comedia terror y scifi

            Box(modifier = Modifier.fillMaxWidth()){
                Text(generoList[genero], modifier = Modifier
                    .padding(all = 16.dp)
                    .clickable{expandedGenero=true}
                )
                DropdownMenu(
                    expanded=expandedGenero,
                    onDismissRequest = {expandedGenero=false}

                ) {
                    generoList.forEachIndexed { index, opcion->
                        DropdownMenuItem(
                            text = {Text(opcion)},
                            onClick = {
                                genero=index
                                expandedGenero=false
                        })

                    }
                }
            }
            //menu formato: DVD, Blu-ray y online

            Box(modifier = Modifier.fillMaxWidth()){
                Text(formatoList[formato], modifier = Modifier
                    .padding(16.dp)
                    .clickable{expandedFormato=true}

                )
                DropdownMenu(
                    expanded=expandedFormato,
                    onDismissRequest = {expandedFormato=false}
                ) {formatoList.forEachIndexed { index, opcion ->
                    DropdownMenuItem(
                        text={Text(opcion)},
                        onClick = {
                            formato=index
                            expandedFormato=false
                        }
                    )
                } }
            }

            TextField(
                value = url,
                label={Text(stringResource(R.string.lblIMDB))},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                onValueChange = {url=it},
            )

            TextField(
                value=comentarios,
                label={Text(stringResource(R.string.lblComentarios))},
                modifier = Modifier.fillMaxWidth(),
                onValueChange = {comentarios=it},
                singleLine = false,
            )



            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {guardar();cerrarResultado(navController,RESULT_OK, tag)}) {Text(stringResource(R.string.guardar)) }
                Button(onClick = {cerrarResultado(navController, RESULT_CANCELED, tag)}) {Text(stringResource(R.string.cancelar)) }
            }
        }
    }

}

/**
 * Cierra la pantalla actual devolviendo una resultado a la anterior.
 * @param navController controlador de navegación
 * @param resultado
 * @param tag etiqueta para Logcat
 */
fun cerrarResultado(navController: NavController, resultado: Int?, tag: String){
    navController.previousBackStackEntry?.savedStateHandle?.set("key_result", resultado)
    navController.popBackStack()
    if (resultado == RESULT_OK) Log.d(tag, "Cambios guardados")
    else Log.d(tag, "Cambios descartados")
}
@Preview(showBackground = true)
@Composable
fun FilmEditScreenPreview() {
    FilmotecaTheme {
        FilmEditScreen(rememberNavController(), 2)
    }
}