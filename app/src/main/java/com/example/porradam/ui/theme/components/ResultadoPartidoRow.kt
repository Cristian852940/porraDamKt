package com.example.porradam.ui.theme.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ResultadoPartidoRow(
    equipo1: String,
    goles1: String,
    escudo1ResId: Int,
    equipo2: String,
    goles2: String,
    escudo2ResId: Int,
    puntos: String,
    puntosColor: Color = Color(0xFFC8E6C9),
    puntosTextColor: Color = Color(0xFF2E7D32)
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Columna con los equipos, goles y porra
        Column(modifier = Modifier.weight(1f)) {
            // Local
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = escudo1ResId),
                    contentDescription = equipo1,
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = equipo1,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = goles1,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(end = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Visitante
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Imagen del escudo visitante
                Image(
                    painter = painterResource(id = escudo2ResId),
                    contentDescription = equipo2,
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = equipo2,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = goles2,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(end = 16.dp)
                )
            }
        }

        // Caja de puntos de la derecha
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = puntosColor,
            modifier = Modifier.size(width = 54.dp, height = 40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = puntos,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = puntosTextColor
                )
            }
        }
    }
}