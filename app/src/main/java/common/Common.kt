package common


import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController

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
                 IconButton(onClick = onBack) {
                     Icon(
                        imageVector= Icons.AutoMirrored.Filled.ArrowBack,
                         contentDescription=(stringResource(com.campusdigitalfp.filmoteca.R.string.btnVolver))
                     )
                 }
             }
         },
        actions = actions
    )
}
