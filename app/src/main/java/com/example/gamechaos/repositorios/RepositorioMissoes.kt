package com.example.gamechaos.repositorios

import com.example.gamechaos.dados.ListaMissoes
import com.example.gamechaos.modelos.CategoriaMissao
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.modelos.Missao

class RepositorioMissoes {

    fun obterTodasMissoes(): List<Missao> {
        return ListaMissoes.missoes
    }

    fun obterMissoesPorJogo(jogoId: String): List<Missao> {
        return ListaMissoes.obterPorJogo(jogoId)
    }

    fun sortearMissaoParaJogo(jogoId: String, categoria: CategoriaMissao? = null, dificuldade: Dificuldade? = null): Missao {
        var lista = ListaMissoes.obterPorJogo(jogoId)
        if (categoria != null) {
            lista = lista.filter { it.categoria == categoria }
        }
        if (dificuldade != null) {
            lista = lista.filter { it.dificuldade == dificuldade }
        }
        return (lista.ifEmpty { ListaMissoes.missoes }).random()
    }
}
