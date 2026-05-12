package com.example.ordinario_23388.chuck_Norris.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import android.widget.Toast
import com.example.ordinario_23388.chuck_Norris.api.cuchNorrisViewModel
import com.example.ordinario_23388.chuck_Norris.classes.peliculasSeries
import com.example.ordinario_23388.chuck_Norris.datastorage.ChisteDataStore
import kotlinx.coroutines.launch

@Composable
fun View2(
    navegar: NavHostController,
    peliculas: List<peliculasSeries>,
    chucApi: cuchNorrisViewModel
) {
    val chisteActual = chucApi.chisteActual
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        if (chisteActual == null) chucApi.fetchChistes()
    }

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Series y Peliculas",
                modifier = Modifier.padding(horizontal = 12.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
        ) {
            items(peliculas) { contenido ->
                Card(
                    modifier = Modifier
                        .width(140.dp)
                        .height(250.dp)
                        .clickable { },
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = contenido.Imagen),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp),
                            contentScale = ContentScale.FillBounds
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Gray)
                                .padding(horizontal = 8.dp, vertical = 12.dp)
                        ) {
                            Text(
                                text = contenido.Nombre,
                                color = Color.White,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth(),
                                softWrap = true,
                                overflow = TextOverflow.Visible
                            )
                        }
                    }
                }
            }
        }

        Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = "Icono de favorito",
            tint = Color.Red,
            modifier = Modifier.padding(start = 20.dp, top = 8.dp)
        )

        if (chisteActual != null) {

            Text(
                text = "\"${chisteActual.value}\"",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                fontStyle = FontStyle.Italic
            )
            Text(
                text = " ${chisteActual.id}",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                fontWeight = FontWeight.Bold
            )
        } else {
            Text(
                text = "Presiona refrescar para cargar un chiste",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { navegar.navigate("Home") },
                contentPadding = PaddingValues(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = "Icono de volver",
                    tint = Color.Black
                )
            }

            Button(
                onClick = {
                    chisteActual?.let { chiste ->
                        scope.launch {
                            ChisteDataStore.guardarChiste(
                                context,
                                "\"${chiste.value}\""
                            )
                        }
                        Toast.makeText(context, "chiste guardado", Toast.LENGTH_SHORT).show()
                    }
                },
                contentPadding = PaddingValues(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                //USTED MAEstroE ME DIJO QUE LE HICIERA UNA NOTA, NO ENCONTRE EL ICONO GUARDARR
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Icono de Guardar",
                    tint = Color.Black
                )
            }

            Button(
                onClick = { chucApi.fetchChistes() },
                contentPadding = PaddingValues(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Refresh,
                    contentDescription = "Icono de recargar chiste",
                    tint = Color.Black
                )
            }
        }
    }
}
