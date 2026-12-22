package screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.campusdigitalfp.filmoteca.R
import common.BarraSuperiorComun


@Composable
fun AboutScreen(navController: NavController) {
    val context= LocalContext.current
    val url = "https://www.filmaffinity.com/es/main.html"
    val email ="mgarciacx@fpvirtualaragon.es"
    val asunto = stringResource(R.string.incidencia_con_filmoteca)
    Scaffold(
        topBar = { BarraSuperiorComun(navController, stringResource(R.string.acercaDe)) }
    ) {innerPadding ->
        Column(
            Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp,Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.icono_about),
                contentDescription = "Icono de autor",
                modifier = Modifier.size(100.dp)
                    .clip(CircleShape)
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
            )
            Text(
                text = stringResource(R.string.creador)
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Button(onClick = {abrirPaginaWeb(url, context)}) { Text(stringResource(R.string.btnSitioWeb)) }
                Button(onClick = {mandarEmail(context, email, asunto)}) { Text(stringResource(R.string.btnSoporte)) }
            }
            Button(onClick = {navController.popBackStack()}) { Text(stringResource(R.string.btnVolver)) }


        }
    }

}

/**
 * Abre la página web
 * @param url
 * @param context
 */
fun abrirPaginaWeb(url: String, context: Context){
    val intent = Intent(Intent.ACTION_VIEW).apply{
        data = Uri.parse(url)
    }
    context.startActivity(intent)
}

/**
 * Manda el email con el asuton
 * @param context
 * @param email
 * @param asunto
 */
fun mandarEmail(context: Context, email: String, asunto: String){
    val intent =Intent(Intent.ACTION_SENDTO).apply {
        data= Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, asunto)
    }
    context.startActivity(intent)
}