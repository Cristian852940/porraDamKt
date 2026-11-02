package com.example.porradam.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.R
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.GolesSelector

@Composable
fun Jornada(modifier: Modifier = Modifier) {
    // Estados de los goles para cada partido
    var p1Local by remember { mutableStateOf(0) }
    var p1Vis by remember { mutableStateOf(3) }

    var p2Local by remember { mutableStateOf(3) }
    var p2Vis by remember { mutableStateOf(0) }

    var p3Local by remember { mutableStateOf(1) }
    var p3Vis by remember { mutableStateOf(1) }

    var p4Local by remember { mutableStateOf(2) }
    var p4Vis by remember { mutableStateOf(1) }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Background(
            modifier = Modifier
                .fillMaxSize()
                .blur(16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(top = 16.dp)
        ) {
            // Cabecera superior
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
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

            Spacer(modifier = Modifier.height(20.dp))

            // Título de la jornada
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Jornada 1",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Tu porra para esta jornada",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Calendario",
                        tint = Color.White.copy(alpha = 0.9f),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Se cierra el: Sáb 12 oct · 16:00",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // LazyColumn para que todo el contenido ocupe el centro con scroll y se pinte bien
            Column (
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        color = Color.White.copy(alpha = 0.95f)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {

                            // Partido 1
                            PartidoRow(
                                equipo1 = "Atlético Madrid", logo1 = R.drawable.atletico, goles1 = p1Local, onGoles1Changed = { p1Local = it },
                                equipo2 = "Real Madrid", logo2 = R.drawable.atletico, goles2 = p1Vis, onGoles2Changed = { p1Vis = it }
                            )

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                            Spacer(modifier = Modifier.height(14.dp))

                            // Partido 2
                            PartidoRow(
                                equipo1 = "FC Barcelona", logo1 = R.drawable.atletico, goles1 = p2Local, onGoles1Changed = { p2Local = it },
                                equipo2 = "Villarreal CF", logo2 = R.drawable.atletico, goles2 = p2Vis, onGoles2Changed = { p2Vis = it }
                            )

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                            Spacer(modifier = Modifier.height(14.dp))

                            //  Partido 3
                            PartidoRow(
                                equipo1 = "Sevilla FC", logo1 = R.drawable.atletico, goles1 = p3Local, onGoles1Changed = { p3Local = it },
                                equipo2 = "Real Sociedad", logo2 = R.drawable.atletico, goles2 = p3Vis, onGoles2Changed = { p3Vis = it }
                            )

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                            Spacer(modifier = Modifier.height(14.dp))

                            // Partido 4
                            PartidoRow(
                                equipo1 = "Real Betis", logo1 = R.drawable.atletico ,goles1 = p4Local, onGoles1Changed = { p4Local = it },
                                equipo2 = "Valencia CF",logo2 = R.drawable.atletico, goles2 = p4Vis, onGoles2Changed = { p4Vis = it }
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            // Botón de Guardar pronóstico
                            Button(
                                onClick = {},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                shape = RoundedCornerShape(25.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.Black
                                )
                            ) {
                                Text(
                                    text = "Guardar pronóstico",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }


@Composable
fun PartidoRow(
    equipo1: String, logo1: Int, goles1: Int, onGoles1Changed: (Int) -> Unit,
    equipo2: String, logo2: Int, goles2: Int, onGoles2Changed: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Local
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = logo1),
                contentDescription = null,
                modifier = Modifier.size(43.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = equipo1,
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            GolesSelector(
                goles = goles1,
                onGolesChanged = onGoles1Changed
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        // Visitante
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = logo2),
                contentDescription = null,
                modifier = Modifier.size(43.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = equipo2,
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            GolesSelector(
                goles = goles2,
                onGolesChanged = onGoles2Changed
            )
        }
    }
}