package com.example.gamechaos.servicos

import com.example.gamechaos.modelos.Dificuldade

class ServicoPontuacao {

    fun calcularPontosMissao(dificuldade: Dificuldade): Int {
        return dificuldade.pontos
    }

    fun calcularPontosModoCaos(
        dificuldadePrincipal: Dificuldade,
        cumpriuPrincipal: Boolean,
        cumpriuRestricao: Boolean,
        cumpriuBonus: Boolean
    ): Int {
        if (!cumpriuPrincipal) return 0 // Fracasso na missão principal resulta em 0 pontos totais

        var pontosTotais = dificuldadePrincipal.pontos

        if (cumpriuRestricao) {
            pontosTotais += 15 // Bônus fixo de restrição
        }
        if (cumpriuBonus) {
            pontosTotais += 20 // Bônus fixo de objetivo bônus
        }

        return pontosTotais
    }

    fun calcularNivel(pontosTotais: Int): Int {
        return (pontosTotais / 100) + 1
    }

    fun calcularProgressoProximoNivel(pontosTotais: Int): Float {
        val pontosNoNivelAtual = pontosTotais % 100
        return pontosNoNivelAtual / 100f
    }
}
