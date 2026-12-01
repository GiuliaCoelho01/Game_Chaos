package com.example.gamechaos.modelos

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.ui.graphics.vector.ImageVector

enum class ModoJogo(
    val titulo: String,
    val descricao: String,
    val icone: ImageVector
) {
    JOGO_ESPECIFICO(
        titulo = "Escolher o Jogo",
        descricao = "Selecione um jogo específico do catálogo e receba missões aleatórias sob medida.",
        icone = Icons.Rounded.SportsEsports
    ),
    SORTEIO_COMPLETO(
        titulo = "Sorteio Completo",
        descricao = "O Caos decide tudo: qual jogo jogar, qual missão cumprir e a dificuldade!",
        icone = Icons.Rounded.Casino
    ),
    MODO_COMPETICAO(
        titulo = "Modo Competição",
        descricao = "Jogue em rodadas com seus amigos, acumule pontos e veja quem é o campeão!",
        icone = Icons.Rounded.EmojiEvents
    ),
    MODO_CAOS(
        titulo = "Modo Caos",
        descricao = "Receba uma Tríade Insana: Missão principal + Restrição absurda + Objetivo Bônus!",
        icone = Icons.Rounded.Whatshot
    );

    companion object {
        fun doTexto(texto: String): ModoJogo {
            return entries.find { it.name.equals(texto, ignoreCase = true) || it.titulo.equals(texto, ignoreCase = true) }
                ?: JOGO_ESPECIFICO
        }
    }
}
