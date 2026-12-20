package screens


import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.campusdigitalfp.filmoteca.R
import common.BarraSuperiorComun

@Composable
fun FilmDataScreen(
    navController: NavController,
    peliculaId: String,
){
    val savedStateHandle=navController.currentBackStackEntry?.savedStateHandle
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
                Text(peliculaId)
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {navController.navigate("data/Película C")}) {Text(stringResource(R.string.peliculaRelacionada)) }
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {navController.navigate("edit")}) {Text(stringResource(R.string.editarPelicula)) }
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {navController.popBackStack("list", true)}) {Text(stringResource(R.string.volverPrincipal)) }
            }
    }
    }
}
