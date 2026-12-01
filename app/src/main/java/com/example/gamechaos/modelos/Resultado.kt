package com.example.gamechaos.modelos

data class Resultado(
    val id: String,
    val dataHora: Long = System.currentTimeMillis(),
    val jogoNome: String,
    val missaoTitulo: String,
    val jogadorId: String,
    val jogadorNome: String,
    val dificuldade: Dificuldade,
    val pontosGanhos: Int,
    val concluida: Boolean,
    val modoJogo: ModoJogo
)
