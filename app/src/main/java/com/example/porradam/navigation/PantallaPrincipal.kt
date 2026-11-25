package com.example.porradam.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.porradam.screens.ClasificacionRuta
import com.example.porradam.screens.JornadaRuta
import com.example.porradam.screens.ResultadosRuta

@Composable
fun PantallaPrincipal(alias: String, modifier: Modifier = Modifier) {
    var pestana by rememberSaveable { mutableStateOf(Pestanas.JORNADA) }

    BackHandler(enabled = pestana != Pestanas.JORNADA) {
        pestana = Pestanas.JORNADA
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                Pestanas.entries.forEach { p ->
                    NavigationBarItem(
                        selected = pestana == p,
                        onClick = { pestana = p },
                        icon = { Icon(p.icono, contentDescription = null) },
                        label = { Text(p.titulo) }
                    )
                }
            }
        }
    ) { innerPadding ->
        // Sin padding superior: las pantallas ya pintan bajo la barra de estado
        val sinTop = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        when (pestana) {
            Pestanas.JORNADA -> JornadaRuta(sinTop)
            Pestanas.RESULTADOS -> ResultadosRuta(sinTop)
            Pestanas.CLASIFICACION -> ClasificacionRuta(sinTop)
        }
    }
}