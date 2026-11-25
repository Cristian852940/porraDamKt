package com.example.porradam.model

/** Marcador() es un 0 - 0 gracias a los valores por defecto. */
data class Marcador(val local: Int = 0, val visitante: Int = 0)

/** escudo = nombre del drawable (texto), no un Int de R. */
data class Equipo(val nombre: String, val escudo: String)

data class Partido(
    val id: Int,
    val jornada: Int,
    val local: Equipo,
    val visitante: Equipo,
    val resultado: Marcador? = null,   // null = aún no se ha jugado
    val pronostico: Marcador? = null   // null = sin pronóstico
)

/** El color es un número: solo la interfaz lo convierte en Color. */
data class Jugador(
    val id: Int,
    val alias: String,
    val puntos: Int,
    val color: Long
)

/** Lista cerrada de opciones del filtro, con su texto y su límite. */
enum class FiltroRanking(val etiqueta: String, val limite: Int?) {
    GENERAL("General", null),
    TOP3("Top 3", 3),
    TOP5("Top 5", 5)
}