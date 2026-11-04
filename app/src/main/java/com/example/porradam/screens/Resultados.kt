package com.example.porradam.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.R
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.ResultadoPartidoRow

@Composable
fun Resultados(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Fondo con desenfoque ocupando toda la pantalla
        Background(
            modifier = Modifier
                .fillMaxSize()
                .blur(16.dp)
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Cabecera superior de la app
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menú",
                    tint = Color.White,
                    modifier = Modifier.align(Alignment.CenterStart)
                )
                Text(
                    text = "Porra DAM",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(alignment = Alignment.Center)
                )

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFC8E6C9),
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Text(
                        text = "18 pts",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontSize = 10.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjeta blanca principal de resultados estirada hacia abajo
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                color = Color.White.copy(alpha = 0.95f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Resultados",
                            color = Color.Black,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF1F3F4)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Jornada 1",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.ArrowDropDown,
                                    contentDescription = null,
                                    tint = Color.Black,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = "Resultados oficiales y puntos obtenidos",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))


                    ResultadoPartidoRow(
                        equipo1 = "Atelico Madrid",
                        goles1 = "2",
                        escudo1ResId = R.drawable.atletico,
                        equipo2 = "Real Madrid",
                        goles2 = "1",
                        escudo2ResId = R.drawable.atletico,
                        puntos = "+8",
                        puntosColor = Color(0xFFC8E6C9),
                        puntosTextColor = Color(0xFF2E7D32)
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                    Spacer(modifier = Modifier.height(14.dp))

                    ResultadoPartidoRow(
                        equipo1 = "Barcelona",
                        goles1 = "6",
                        escudo1ResId = R.drawable.atletico,
                        equipo2 = "Villareal",
                        goles2 = "1",
                        escudo2ResId = R.drawable.atletico,
                        puntos = "+8",
                        puntosColor = Color(0xFFC8E6C9),
                        puntosTextColor = Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                    Spacer(modifier = Modifier.height(14.dp))
                    ResultadoPartidoRow(
                        equipo1 = "Sevilla",
                        goles1 = "0",
                        escudo1ResId = R.drawable.atletico,
                        equipo2 = "Real Sociedad",
                        goles2 = "4",
                        escudo2ResId = R.drawable.atletico,
                        puntos = "+8",
                        puntosColor = Color(0xFFC8E6C9),
                        puntosTextColor = Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                    Spacer(modifier = Modifier.height(14.dp))
                    ResultadoPartidoRow(
                        equipo1 = "Elche",
                        goles1 = "5",
                        escudo1ResId = R.drawable.atletico,
                        equipo2 = "Hercules",
                        goles2 = "0",
                        escudo2ResId = R.drawable.atletico,
                        puntos = "+8",
                        puntosColor = Color(0xFFC8E6C9),
                        puntosTextColor = Color(0xFF2E7D32)
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total Jornada",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFC8E6C9),
                                modifier = Modifier.size(width = 64.dp, height = 40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "+32",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = Color(0xFF2E7D32)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}