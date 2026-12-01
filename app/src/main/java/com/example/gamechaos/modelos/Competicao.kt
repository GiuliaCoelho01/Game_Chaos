package com.example.gamechaos.modelos

data class Competicao(
    val id: String,
    val codigoSala: String,
    val nomeSala: String,
    val rodadasTotais: Int = 3,
    val rodadaAtual: Int = 1,
    val jogadoresIds: List<String> = emptyList(),
    val pontosPorJogador: Map<String, Int> = emptyMap(),
    val finalizada: Boolean = false
)
