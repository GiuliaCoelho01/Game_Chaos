package com.example.gamechaos.repositorios

import android.content.Context
import com.example.gamechaos.dados.BancoDeDados
import com.example.gamechaos.modelos.Conquista
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.modelos.Resultado
import com.example.gamechaos.servicos.ServicoConquistas

class RepositorioConquistas(context: Context) {
    private val banco = BancoDeDados.obterInstancia(context)
    private val servicoConquistas = ServicoConquistas()

    fun obterConquistas(): List<Conquista> {
        return banco.obterConquistas()
    }

    fun verificarEAtualizarConquistas(jogador: Jogador, ultimoResultado: Resultado? = null): List<Conquista> {
        val atuais = banco.obterConquistas()
        val (atualizadas, recemDesbloqueadas) = servicoConquistas.avaliarConquistas(jogador, atuais, ultimoResultado)
        if (recemDesbloqueadas.isNotEmpty() || atualizadas != atuais) {
            banco.salvarConquistas(atualizadas)
        }
        return atualizadas
    }
}
