package com.example.porradam.domain

import com.example.porradam.model.Marcador
import com.example.porradam.model.Partido

/** 8 pts resultado exacto, 3 pts si aciertas el signo (1X2), 0 en otro caso. */
fun calcularPuntos(real: Marcador, pronostico: Marcador): Int {
    if (real == pronostico) return 8      // data class: == compara los datos
    return if (signo(real) == signo(pronostico)) 3 else 0
}

private fun signo(m: Marcador): Int = (m.local - m.visitante).coerceIn(-1, 1)

/** null si el partido no se ha jugado o no hay pronóstico. */
fun puntosDe(partido: Partido): Int? {
    val real = partido.resultado ?: return null
    val pron = partido.pronostico ?: return null
    return calcularPuntos(real, pron)
}