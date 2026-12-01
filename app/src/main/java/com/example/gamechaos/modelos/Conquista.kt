package com.example.gamechaos.modelos

data class Conquista(
    val id: String,
    val titulo: String,
    val descricao: String,
    val iconeKey: String = "trophy",
    val desbloqueada: Boolean = false,
    val dataDesbloqueio: String? = null,
    val progressoAtual: Int = 0,
    val progressoMaximo: Int = 1
)
