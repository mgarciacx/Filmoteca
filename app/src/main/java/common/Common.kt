package common


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.campusdigitalfp.filmoteca.R

/**
 * Implementa una TopAppBar común para todas las pantallas
 * @param navController el controlador de navegación
 * @param titulo el nombre de cada pantalla
 * @param atras controla si aparecen la flecha para volver a atrás y el icono para volver a la principal
 * @param onBack vuelve hacia atrás con popBackStack()
 * @param actions implementado en FilmListScreen()
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperiorComun (
    navController: NavController,
    titulo: String,
    atras: Boolean=true,
    onBack: () -> Unit = { navController.popBackStack() },
    actions: @Composable RowScope.()->Unit={}
){
    TopAppBar(
        title={
            Text(text=titulo)
        },
         navigationIcon = {
             if (atras){
                 Row{
                     IconButton(onClick = onBack) {
                         Icon(
                             imageVector= Icons.AutoMirrored.Filled.ArrowBack,
                             contentDescription=(stringResource(R.string.btnVolver))
                         )
                     }
                     Spacer(Modifier.padding(4.dp))
                     Box(
                         modifier = Modifier
                         .size(32.dp)
                         .clickable(onClick = {navController.popBackStack("list", false)})
                         .align(Alignment.CenterVertically)
                     ){
                         Image(
                             painter= painterResource(R.drawable.pred_image),
                             contentDescription = stringResource(R.string.descripcionPred_image),
                             contentScale = ContentScale.Crop

                         )
                     }
                 }

             }
         },
        actions = actions
    )
}
