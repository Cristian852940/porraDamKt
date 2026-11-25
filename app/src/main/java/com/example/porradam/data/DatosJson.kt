package com.example.porradam.data

import android.content.Context
import com.example.porradam.model.Equipo
import com.example.porradam.model.Jugador
import com.example.porradam.model.Marcador
import com.example.porradam.model.Partido
import org.json.JSONObject

object DatosJson {

    private fun leer(contexto: Context): JSONObject {
        val texto = contexto.assets.open("datos.json")
            .bufferedReader()
            .use { it.readText() }
        return JSONObject(texto)
    }

    fun partidos(contexto: Context): List<Partido> {
        val array = leer(contexto).getJSONArray("partidos")
        return List(array.length()) { i ->
            val o = array.getJSONObject(i)
            Partido(
                id = o.getInt("id"),
                jornada = o.getInt("jornada"),
                local = Equipo(o.getString("local"), o.getString("escudoLocal")),
                visitante = Equipo(o.getString("visitante"), o.getString("escudoVisitante")),
                resultado = if (o.isNull("golesLocal") || o.isNull("golesVisitante")) null
                else Marcador(o.getInt("golesLocal"), o.getInt("golesVisitante"))
            )
        }
    }

    fun jugadores(contexto: Context): List<Jugador> {
        val array = leer(contexto).getJSONArray("jugadores")
        return List(array.length()) { i ->
            val o = array.getJSONObject(i)
            Jugador(
                id = o.getInt("id"),
                alias = o.getString("alias"),
                puntos = o.getInt("puntos"),
                color = o.getString("color").toLong(16)
            )
        }
    }
}