package com.example.porradam.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import com.example.porradam.data.DatosJson
import com.example.porradam.domain.puntosDe
import com.example.porradam.model.Marcador
import com.example.porradam.model.Partido

/** De momento la app solo tiene la jornada 1. */
const val JORNADA_ACTUAL = 1

class PartidosViewModel(app: Application) : AndroidViewModel(app) {

    val partidos = mutableStateListOf<Partido>()

    init {
        partidos.addAll(DatosJson.partidos(app))
    }

    // Estado derivado: se calcula al leerlo
    val puntosTotales: Int
        get() = partidos.sumOf { puntosDe(it) ?: 0 }

    /** EDITAR: se crea otro Partido con copy, y Compose redibuja. */
    fun cambiarPronostico(id: Int, nuevo: Marcador) {
        cambiar(id) { it.copy(pronostico = nuevo) }
    }

    /** BORRAR el pronóstico (el partido se queda, sin pronóstico). */
    fun borrarPronostico(id: Int) {
        cambiar(id) { it.copy(pronostico = null) }
    }

    private fun cambiar(id: Int, transformar: (Partido) -> Partido) {
        val i = partidos.indexOfFirst { it.id == id }
        if (i >= 0) partidos[i] = transformar(partidos[i])
    }
}