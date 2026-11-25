package com.example.porradam.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.model.Equipo
import com.example.porradam.model.Marcador
import com.example.porradam.model.Partido
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.CabeceraApp
import com.example.porradam.ui.theme.components.GolesSelector
import com.example.porradam.ui.theme.components.escudoRes
import com.example.porradam.viewmodel.PartidosViewModel
import com.example.porradam.viewmodel.JORNADA_ACTUAL

/** RUTA: la única que conoce el ViewModel. */
/** RUTA: la única que conoce el ViewModel. */
@Composable
fun JornadaRuta(
    modifier: Modifier = Modifier,
    vm: PartidosViewModel = viewModel()   // nunca PartidosViewModel()
) {
    val contexto = LocalContext.current
    PantallaJornada(
        partidos = vm.partidos,
        puntos = vm.puntosTotales,
        onCambio = vm::cambiarPronostico,
        onBorrar = vm::borrarPronostico,
        onGuardar = {
            Toast.makeText(contexto, "Pronóstico guardado", Toast.LENGTH_SHORT).show()
        },
        modifier = modifier
    )
}

/** PANTALLA: solo recibe valores y funciones. */
@Composable
fun PantallaJornada(
    partidos: List<Partido>,
    puntos: Int,
    onCambio: (Int, Marcador) -> Unit,
    onBorrar: (Int) -> Unit,
    onGuardar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        Background(Modifier.fillMaxSize().blur(16.dp))

        Column(Modifier.fillMaxSize()) {
            CabeceraApp(puntos = puntos)

            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                Text("Jornada $JORNADA_ACTUAL", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Tu porra para esta jornada", color = Color.White.copy(alpha = 0.8f), fontSize = 16.sp)
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DateRange, "Calendario", tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Se cierra el: Sáb 12 oct · 16:00", color = Color.White.copy(alpha = 0.9f), fontSize = 13.sp)
                }
            }

            Spacer(Modifier.height(16.dp))

            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                color = Color.White.copy(alpha = 0.95f)
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(partidos, key = { it.id }) { partido ->
                        PartidoCard(
                            partido = partido,
                            onCambio = { nuevo -> onCambio(partido.id, nuevo) },
                            onBorrar = { onBorrar(partido.id) }
                        )
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
                    }
                    item {
                        Button(
                            onClick = onGuardar,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = RoundedCornerShape(25.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                        ) {
                            Text("Guardar pronóstico", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PartidoCard(
    partido: Partido,
    onCambio: (Marcador) -> Unit,
    onBorrar: () -> Unit
) {
    val pron = partido.pronostico ?: Marcador()
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            FilaEquipo(partido.local, pron.local) { onCambio(pron.copy(local = it)) }
            Spacer(Modifier.height(10.dp))
            FilaEquipo(partido.visitante, pron.visitante) { onCambio(pron.copy(visitante = it)) }
        }
        // BORRAR el pronóstico de este partido
        IconButton(onClick = onBorrar, enabled = partido.pronostico != null) {
            Icon(
                Icons.Default.Delete, "Borrar pronóstico",
                tint = if (partido.pronostico != null) Color.Red else Color.LightGray
            )
        }
    }
}

@Composable
private fun FilaEquipo(equipo: Equipo, goles: Int, onGoles: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Image(painterResource(escudoRes(equipo.escudo)), null, Modifier.size(43.dp))
        Spacer(Modifier.width(12.dp))
        Text(equipo.nombre, color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        GolesSelector(goles = goles, onGolesChanged = onGoles)
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaJornadaPreview() {
    PantallaJornada(
        partidos = listOf(
            Partido(1, 1, Equipo("Atlético Madrid", "atletico"), Equipo("Real Madrid", "madid"), Marcador(2, 1), Marcador(1, 1))
        ),
        puntos = 3,
        onCambio = { _, _ -> }, onBorrar = {}, onGuardar = {}
    )
}