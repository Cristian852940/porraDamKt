package com.example.porradam.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.domain.puntosDe
import com.example.porradam.model.Partido
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.CabeceraApp
import com.example.porradam.ui.theme.components.ResultadoPartidoRow
import com.example.porradam.ui.theme.components.escudoRes
import com.example.porradam.viewmodel.PartidosViewModel

@Composable
fun ResultadosRuta(
    modifier: Modifier = Modifier,
    vm: PartidosViewModel = viewModel()   // la misma instancia que usa Jornada
) {
    PantallaResultados(
        partidos = vm.partidos,
        puntosTotales = vm.puntosTotales,
        modifier = modifier
    )
}

@Composable
fun PantallaResultados(
    partidos: List<Partido>,
    puntosTotales: Int,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        Background(Modifier.fillMaxSize().blur(16.dp))

        Column(Modifier.fillMaxSize()) {
            CabeceraApp(puntos = puntosTotales)

            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                color = Color.White.copy(alpha = 0.95f)
            ) {
                Column(Modifier.fillMaxSize().padding(16.dp)) {
                    Text("Resultados", color = Color.Black, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Resultados oficiales y puntos obtenidos", color = Color.Gray, fontSize = 12.sp)
                    Spacer(Modifier.height(14.dp))

                    // LazyColumn dentro de una Column: weight(1f) para que ocupe lo que sobra
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(partidos, key = { it.id }) { p ->
                            val pts = puntosDe(p)
                            ResultadoPartidoRow(
                                equipo1 = p.local.nombre,
                                goles1 = p.resultado?.local?.toString() ?: "-",
                                escudo1ResId = escudoRes(p.local.escudo),
                                equipo2 = p.visitante.nombre,
                                goles2 = p.resultado?.visitante?.toString() ?: "-",
                                escudo2ResId = escudoRes(p.visitante.escudo),
                                puntos = pts?.let { "+$it" } ?: "–",   // «–» si no hay puntos
                                puntosColor = when {
                                    pts == null -> Color(0xFFEEEEEE)
                                    pts > 0 -> Color(0xFFC8E6C9)
                                    else -> Color(0xFFFFCDD2)
                                },
                                puntosTextColor = when {
                                    pts == null -> Color(0xFF757575)
                                    pts > 0 -> Color(0xFF2E7D32)
                                    else -> Color(0xFFC62828)
                                }
                            )
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Total Jornada", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFC8E6C9),
                            modifier = Modifier.size(width = 64.dp, height = 40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("+$puntosTotales", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF2E7D32))
                            }
                        }
                    }
                }
            }
        }
    }
}