package com.example.gamechaos.repositorios

import com.example.gamechaos.dados.ListaJogos
import com.example.gamechaos.modelos.Jogo

class RepositorioJogos {

    fun obterTodosJogos(): List<Jogo> {
        return ListaJogos.jogos
    }

    fun obterJogoPorId(id: String): Jogo? {
        return ListaJogos.obterPorId(id)
    }

    fun buscarJogos(termo: String, categoria: String = "Todos"): List<Jogo> {
        var lista = ListaJogos.jogos

        if (categoria != "Todos") {
            lista = lista.filter { it.categoria.contains(categoria, ignoreCase = true) }
        }

        if (termo.isNotBlank()) {
            lista = lista.filter {
                it.nome.contains(termo, ignoreCase = true) ||
                        it.categoria.contains(termo, ignoreCase = true)
            }
        }

        return lista
    }

    fun obterCategoriasDisponiveis(): List<String> {
        val categorias = ListaJogos.jogos.map { it.categoria.split(" / ").first() }.distinct()
        return listOf("Todos") + categorias
    }
}
