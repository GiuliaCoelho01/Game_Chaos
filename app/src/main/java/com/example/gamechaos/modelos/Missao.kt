package com.example.gamechaos.modelos

data class Missao(
    val id: String,
    val jogoId: String,
    val titulo: String,
    val descricao: String,
    val categoria: CategoriaMissao,
    val dificuldade: Dificuldade,
    val tempoLimiteSegundos: Int? = null
)
