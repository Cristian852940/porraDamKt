package com.example.porradam.domain

import com.example.porradam.model.Marcador
import com.example.porradam.model.Partido

fun calcularPuntos(real: Marcador, pronostico: Marcador): Int {
    if (real == pronostico) return 8      // data class: == compara los datos
    return if (signo(real) == signo(pronostico)) 3 else 0
}

private fun signo(m: Marcador): Int = (m.local - m.visitante).coerceIn(-1, 1)

fun puntosDe(partido: Partido): Int? {
    val real = partido.resultado ?: return null
    val pron = partido.pronostico ?: return null
    return calcularPuntos(real, pron)
}