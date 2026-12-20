package screens


import android.app.Activity.RESULT_CANCELED
import android.app.Activity.RESULT_OK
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
fun FilmEditScreen(navController: NavController){
    Scaffold(
        topBar = { BarraSuperiorComun(navController, titulo = stringResource(R.string.editarPelicula), onBack = { cerrarResultado(navController, RESULT_CANCELED) }) }
    ) { innerPadding->
        Column(
            Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally){
            Row(Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically){
                Text(stringResource(R.string.editandoPelicula))
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {cerrarResultado(navController,RESULT_OK)}) {Text(stringResource(R.string.guardar)) }
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(onClick = {cerrarResultado(navController, RESULT_CANCELED)}) {Text(stringResource(R.string.cancelar)) }
            }
        }
    }

}
fun cerrarResultado(navController: NavController, resultado: Int?){
    navController.previousBackStackEntry?.savedStateHandle?.set("key_result", resultado)
    navController.popBackStack()
}