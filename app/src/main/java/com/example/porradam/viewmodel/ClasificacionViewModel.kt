package com.example.porradam.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.porradam.data.DatosJson
import com.example.porradam.model.FiltroRanking
import com.example.porradam.model.Jugador

class ClasificacionViewModel(app: Application) : AndroidViewModel(app) {

    val jugadores = mutableStateListOf<Jugador>()

    var filtro by mutableStateOf(FiltroRanking.GENERAL)
        private set

    init {
        jugadores.addAll(DatosJson.jugadores(app))
    }

    /** La lista visible se calcula: el filtro no borra datos. */
    val visibles: List<Jugador>
        get() {
            val ordenados = jugadores.sortedByDescending { it.puntos }
            return filtro.limite?.let { ordenados.take(it) } ?: ordenados
        }

    fun seleccionar(nuevo: FiltroRanking) { filtro = nuevo }

    /** EDITAR */
    fun editarAlias(id: Int, nuevo: String) {
        if (nuevo.isBlank()) return
        val i = jugadores.indexOfFirst { it.id == id }
        if (i >= 0) jugadores[i] = jugadores[i].copy(alias = nuevo.trim())
    }

    /** BORRAR por id: se quita exactamente uno. */
    fun borrar(id: Int) {
        jugadores.removeAll { it.id == id }
    }
}