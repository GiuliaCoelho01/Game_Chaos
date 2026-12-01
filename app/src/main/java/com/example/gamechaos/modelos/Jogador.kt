package com.example.gamechaos.modelos

data class Jogador(
    val id: String,
    val nome: String,
    val email: String = "",
    val pontosTotais: Int = 0,
    val nivel: Int = 1,
    val avatarId: String = "gamepad",
    val missoesConcluidas: Int = 0,
    val missoesFracassadas: Int = 0,
    val vitoriasCompeticao: Int = 0,
    val partidasJogadas: Int = 0,
    val maiorPontuacaoRodada: Int = 0
)
