package com.example.gamechaos.modelos

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.ui.graphics.vector.ImageVector

enum class CategoriaMissao(
    val nomeExibicao: String,
    val icone: ImageVector
) {
    OBJETIVO("Objetivo", Icons.Rounded.TrackChanges),
    SECRETA("Secreta", Icons.Rounded.VisibilityOff),
    RESTRICAO("Restrição", Icons.Rounded.Block),
    TEMPO("Tempo", Icons.Rounded.Timer),
    COMPETICAO("Competição", Icons.Rounded.MilitaryTech);

    companion object {
        fun doTexto(texto: String): CategoriaMissao {
            return entries.find { it.name.equals(texto, ignoreCase = true) || it.nomeExibicao.equals(texto, ignoreCase = true) }
                ?: OBJETIVO
        }
    }
}
