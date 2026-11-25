package com.example.porradam.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.model.FiltroRanking
import com.example.porradam.model.Jugador
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.CabeceraApp
import com.example.porradam.viewmodel.ClasificacionViewModel
import com.example.porradam.viewmodel.PartidosViewModel

@Composable
fun ClasificacionRuta(
    modifier: Modifier = Modifier,
    vm: ClasificacionViewModel = viewModel(),
    partidosVm: PartidosViewModel = viewModel()   // solo para los puntos de la cabecera
) {
    PantallaClasificacion(
        jugadores = vm.visibles,
        filtro = vm.filtro,
        puntos = partidosVm.puntosTotales,
        onFiltro = vm::seleccionar,
        onEditar = vm::editarAlias,
        onBorrar = vm::borrar,
        modifier = modifier
    )
}

@Composable
fun PantallaClasificacion(
    jugadores: List<Jugador>,
    filtro: FiltroRanking,
    puntos: Int,
    onFiltro: (FiltroRanking) -> Unit,
    onEditar: (Int, String) -> Unit,
    onBorrar: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado propio de la pantalla (solo de interfaz)
    var menuAbierto by rememberSaveable { mutableStateOf(false) }
    var editandoId by rememberSaveable { mutableStateOf<Int?>(null) }

    Box(modifier = modifier.fillMaxSize()) {
        Background(Modifier.fillMaxSize().blur(16.dp))

        Column(Modifier.fillMaxSize()) {
            CabeceraApp(puntos = puntos)

            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                color = Color.White.copy(alpha = 0.95f)
            ) {
                Column(Modifier.fillMaxSize().padding(16.dp)) {

                    // Título + selector de filtro (recorre FiltroRanking.entries)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Clasificación", color = Color.Black, fontSize = 22.sp, fontWeight = FontWeight.Bold)

                        Box {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFF1F3F4),
                                onClick = { menuAbierto = true }
                            ) {
                                Row(
                                    Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(filtro.etiqueta, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.Black)
                                    Spacer(Modifier.width(4.dp))
                                    Icon(Icons.Default.ArrowDropDown, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                                }
                            }
                            DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                                FiltroRanking.entries.forEach { f ->
                                    DropdownMenuItem(
                                        text = { Text(f.etiqueta) },
                                        onClick = { onFiltro(f); menuAbierto = false }
                                    )
                                }
                            }
                        }
                    }

                    // Cabecera de columnas
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text("#", color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.width(32.dp))
                        Text("Participante", color = Color.Gray, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        Text("Puntos", color = Color.Gray, fontSize = 13.sp)
                        Spacer(Modifier.width(96.dp))   // hueco de los iconos editar/borrar
                    }

                    Spacer(Modifier.height(10.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))

                    LazyColumn(Modifier.weight(1f)) {
                        itemsIndexed(jugadores, key = { _, j -> j.id }) { index, jugador ->
                            FilaJugador(
                                posicion = index + 1,
                                jugador = jugador,
                                onEditar = { editandoId = jugador.id },
                                onBorrar = { onBorrar(jugador.id) }
                            )
                            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.2f))
                        }
                    }
                }
            }
        }
    }

    // Diálogo EDITAR alias
    jugadores.firstOrNull { it.id == editandoId }?.let { jugador ->
        var texto by rememberSaveable(jugador.id) { mutableStateOf(jugador.alias) }
        AlertDialog(
            onDismissRequest = { editandoId = null },
            title = { Text("Editar participante") },
            text = { OutlinedTextField(value = texto, onValueChange = { texto = it }, singleLine = true) },
            confirmButton = {
                TextButton(onClick = { onEditar(jugador.id, texto); editandoId = null }) { Text("Guardar") }
            },
            dismissButton = { TextButton(onClick = { editandoId = null }) { Text("Cancelar") } }
        )
    }
}

@Composable
private fun FilaJugador(
    posicion: Int,
    jugador: Jugador,
    onEditar: () -> Unit,
    onBorrar: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(posicion.toString(), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, modifier = Modifier.width(32.dp))

        Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(jugador.color))   // aquí el Long pasa a Color
            )
            Spacer(Modifier.width(8.dp))
            Text(jugador.alias, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
        }

        Text(jugador.puntos.toString(), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)

        IconButton(onClick = onEditar) { Icon(Icons.Default.Edit, "Editar", tint = Color.Black) }
        IconButton(onClick = onBorrar) { Icon(Icons.Default.Delete, "Borrar", tint = Color.Red) }
    }
}