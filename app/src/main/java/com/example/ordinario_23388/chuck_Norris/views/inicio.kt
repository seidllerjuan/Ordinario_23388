package com.example.ordinario_23388.chuck_Norris.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.ordinario_23388.chuck_Norris.datastorage.ChisteDataStore

@Composable
fun HomeViwe(navegar: NavHostController) {
    val context = LocalContext.current
    val chisteFlow = remember(context) { ChisteDataStore.leerChiste(context) }
    val chisteGuardado = chisteFlow.collectAsState(initial = "")

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = com.example.ordinario_23388.R.drawable.fondo),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Spacer(modifier = Modifier.height(32.dp))

            Image(
                painter = painterResource(id = com.example.ordinario_23388.R.drawable.chuck),
                contentDescription = "Perfil",
                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Chuck Norris",
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontSize = 32.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Marzo 10, 1940 - Marzo 19, 2026",
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontSize = 22.sp
                ),
                textAlign = TextAlign.Center
            )


            Spacer(modifier = Modifier.height(4.dp))


            if (chisteGuardado.value.isNotBlank()) {
                Text(
                    text = chisteGuardado.value,
                    color = Color.White,
                    style = TextStyle(
                        fontStyle = FontStyle.Italic,
                        fontSize = 10.sp
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(8.dp))



            Button(
                onClick = { navegar.navigate("View2") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF5E7C16),
                    contentColor = Color.White
                )
            ) {
                Text("Iniciar", color = Color.White)
            }

            Text(
                text = "Desarrollado por el mismisimo Chuck Norris",
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}
