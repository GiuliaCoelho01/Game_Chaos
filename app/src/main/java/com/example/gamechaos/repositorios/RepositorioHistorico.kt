package com.example.gamechaos.repositorios

import android.content.Context
import com.example.gamechaos.dados.BancoDeDados
import com.example.gamechaos.modelos.Resultado

class RepositorioHistorico(context: Context) {
    private val banco = BancoDeDados.obterInstancia(context)

    fun salvarResultado(resultado: Resultado) {
        banco.salvarResultado(resultado)
    }

    fun obterHistorico(): List<Resultado> {
        return banco.obterResultados()
    }

    fun obterHistoricoPorJogador(jogadorId: String): List<Resultado> {
        return banco.obterResultados().filter { it.jogadorId == jogadorId }
    }
}
