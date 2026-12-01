package com.example.gamechaos.repositorios

import android.content.Context
import com.example.gamechaos.dados.BancoDeDados
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.servicos.ServicoPontuacao
import java.util.UUID

class RepositorioJogadores(context: Context) {
    private val banco = BancoDeDados.obterInstancia(context)
    private val servicoPontuacao = ServicoPontuacao()

    fun obterJogadorAtual(): Jogador {
        return banco.obterJogadorAtual() ?: Jogador(id = "guest", nome = "Convidado")
    }

    fun realizarLogin(emailOuNome: String): Jogador? {
        val lista = banco.obterListaJogadores()
        val jogador = lista.find {
            it.email.equals(emailOuNome, ignoreCase = true) || it.nome.equals(emailOuNome, ignoreCase = true)
        }
        if (jogador != null) {
            banco.salvarJogadorAtual(jogador)
        }
        return jogador
    }

    fun cadastrarJogador(nome: String, email: String, avatarId: String): Jogador {
        val novoJogador = Jogador(
            id = UUID.randomUUID().toString(),
            nome = nome,
            email = email,
            avatarId = avatarId,
            pontosTotais = 0,
            nivel = 1
        )
        banco.salvarJogadorAtual(novoJogador)
        return novoJogador
    }

    fun obterTodosJogadores(): List<Jogador> {
        return banco.obterListaJogadores()
    }

    fun registrarResultadoPartida(jogadorId: String, pontosGanhos: Int, concluida: Boolean, vitoriaCompeticao: Boolean = false): Jogador {
        val lista = banco.obterListaJogadores().toMutableList()
        val index = lista.indexOfFirst { it.id == jogadorId }
        val jogadorBase = if (index != -1) lista[index] else obterJogadorAtual()

        val novosPontos = (jogadorBase.pontosTotais + pontosGanhos).coerceAtLeast(0)
        val novoNivel = servicoPontuacao.calcularNivel(novosPontos)

        val jogadorAtualizado = jogadorBase.copy(
            pontosTotais = novosPontos,
            nivel = novoNivel,
            missoesConcluidas = if (concluida) jogadorBase.missoesConcluidas + 1 else jogadorBase.missoesConcluidas,
            missoesFracassadas = if (!concluida) jogadorBase.missoesFracassadas + 1 else jogadorBase.missoesFracassadas,
            partidasJogadas = jogadorBase.partidasJogadas + 1,
            vitoriasCompeticao = if (vitoriaCompeticao) jogadorBase.vitoriasCompeticao + 1 else jogadorBase.vitoriasCompeticao,
            maiorPontuacaoRodada = maxOf(jogadorBase.maiorPontuacaoRodada, pontosGanhos)
        )

        banco.atualizarJogadorNaLista(jogadorAtualizado)
        if (obterJogadorAtual().id == jogadorId) {
            banco.salvarJogadorAtual(jogadorAtualizado)
        }

        return jogadorAtualizado
    }
}
