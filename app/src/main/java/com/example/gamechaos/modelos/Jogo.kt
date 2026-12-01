package com.example.gamechaos.modelos

data class Jogo(
    val id: String,
    val nome: String,
    val categoria: String,
    val descricao: String,
    val iconeKey: String = "gamepad",
    val corTemaHex: String = "#7047EB",
    val permiteCoop: Boolean = true,
    val permiteCompetitivo: Boolean = true,
    val permiteSolo: Boolean = true
)
