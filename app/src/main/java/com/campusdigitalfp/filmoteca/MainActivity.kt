package com.campusdigitalfp.filmoteca

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.campusdigitalfp.filmoteca.ui.theme.FilmotecaTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FilmotecaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AboutScreen()
                }
            }
        }
    }
}


@Composable
fun AboutScreen() {
    val context= LocalContext.current
    val funcionalidad: String = stringResource(R.string.funcionalidad_no_implementada)
    val url = "https://www.filmaffinity.com/es/main.html"
    val email ="mgarciacx@fpvirtualaragon.es"

    Column(
        Modifier.fillMaxSize(),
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
                Button(onClick = {mandarEmail(context, email, context.getString(R.string.incidencia_con_filmoteca))}) { Text(stringResource(R.string.btnSoporte)) }
            }
            Button(onClick = {showToast(context, funcionalidad)}) { Text(stringResource(R.string.btnVolver)) }


    }
}

fun showToast(context: Context, message: String){
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}
fun abrirPaginaWeb(url: String, context: Context){
    val intent = Intent(Intent.ACTION_VIEW).apply{
        data = Uri.parse(url)
    }
    context.startActivity(intent)
}
fun mandarEmail(context: Context, email: String, asunto: String){
    val intent =Intent(Intent.ACTION_SENDTO).apply {
        data= Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, asunto)
    }
    context.startActivity(intent)
}
@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    FilmotecaTheme {
        AboutScreen()
    }
}