package com.example.gamechaos.servicos

import com.example.gamechaos.modelos.Competicao
import com.example.gamechaos.modelos.Jogador
import java.util.UUID

class ServicoCompeticao {

    fun gerarCodigoSala(): String {
        val caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
        return (1..6)
            .map { caracteres.random() }
            .joinToString("")
    }

    fun criarCompeticao(nomeSala: String, rodadasTotais: Int, criador: Jogador): Competicao {
        val codigo = gerarCodigoSala()
        return Competicao(
            id = UUID.randomUUID().toString(),
            codigoSala = codigo,
            nomeSala = if (nomeSala.isBlank()) "Sala do Caos #$codigo" else nomeSala,
            rodadasTotais = rodadasTotais,
            rodadaAtual = 1,
            jogadoresIds = listOf(criador.id),
            pontosPorJogador = mapOf(criador.id to 0),
            finalizada = false
        )
    }

    fun adicionarJogador(competicao: Competicao, jogador: Jogador): Competicao {
        if (competicao.jogadoresIds.contains(jogador.id)) return competicao
        val novaListaIds = competicao.jogadoresIds + jogador.id
        val novosPontos = competicao.pontosPorJogador + (jogador.id to 0)
        return competicao.copy(
            jogadoresIds = novaListaIds,
            pontosPorJogador = novosPontos
        )
    }

    fun registrarPontosRodada(
        competicao: Competicao,
        pontosPorJogadorRodada: Map<String, Int>
    ): Competicao {
        val pontosAtualizados = competicao.pontosPorJogador.toMutableMap()
        pontosPorJogadorRodada.forEach { (jogadorId, pontos) ->
            val atual = pontosAtualizados[jogadorId] ?: 0
            pontosAtualizados[jogadorId] = atual + pontos
        }

        val proximaRodada = competicao.rodadaAtual + 1
        val estaFinalizada = proximaRodada > competicao.rodadasTotais

        return competicao.copy(
            rodadaAtual = if (estaFinalizada) competicao.rodadasTotais else proximaRodada,
            pontosPorJogador = pontosAtualizados,
            finalizada = estaFinalizada
        )
    }

    fun obterVencedor(competicao: Competicao, todosJogadores: List<Jogador>): Jogador? {
        val melhorJogadorId = competicao.pontosPorJogador.maxByOrNull { it.value }?.key ?: return null
        return todosJogadores.find { it.id == melhorJogadorId }
    }
}
