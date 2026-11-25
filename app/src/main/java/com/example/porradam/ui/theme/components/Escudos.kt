package com.example.porradam.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/** Convierte "atletico" en R.drawable.atletico */
@Composable
fun escudoRes(nombre: String): Int {
    val ctx = LocalContext.current
    return remember(nombre) {
        ctx.resources.getIdentifier(nombre, "drawable", ctx.packageName)
    }
}
