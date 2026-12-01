package com.example.gamechaos.servicos

import com.example.gamechaos.modelos.Conquista
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.modelos.Resultado

class ServicoConquistas {

    fun avaliarConquistas(
        jogador: Jogador,
        conquistasAtuais: List<Conquista>,
        ultimoResultado: Resultado? = null
    ): Pair<List<Conquista>, List<Conquista>> {
        val recemDesbloqueadas = mutableListOf<Conquista>()

        val listaAtualizada = conquistasAtuais.map { conquista ->
            if (conquista.desbloqueada) return@map conquista

            var progresso = conquista.progressoAtual
            var desbloquear = false

            when (conquista.id) {
                "c_1" -> { // Primeira Vitória
                    if (jogador.missoesConcluidas >= 1) {
                        progresso = 1
                        desbloquear = true
                    }
                }
                "c_2" -> { // Veterano das Missões
                    progresso = jogador.missoesConcluidas.coerceAtMost(10)
                    if (progresso >= 10) desbloquear = true
                }
                "c_3" -> { // Lenda Viva
                    if (ultimoResultado != null && ultimoResultado.concluida && ultimoResultado.dificuldade == Dificuldade.LENDARIA) {
                        progresso = 1
                        desbloquear = true
                    }
                }
                "c_4" -> { // Imparável (5 seguidas)
                    progresso = jogador.missoesConcluidas.coerceAtMost(5)
                    if (progresso >= 5) desbloquear = true
                }
                "c_5" -> { // Mestre do Caos
                    if (ultimoResultado != null && ultimoResultado.concluida && ultimoResultado.modoJogo == com.example.gamechaos.modelos.ModoJogo.MODO_CAOS) {
                        progresso = 1
                        desbloquear = true
                    }
                }
                "c_6" -> { // Competidor Nato
                    progresso = jogador.partidasJogadas.coerceAtMost(10)
                    if (progresso >= 10) desbloquear = true
                }
                "c_7" -> { // Rei da Galera
                    if (jogador.vitoriasCompeticao >= 1) {
                        progresso = 1
                        desbloquear = true
                    }
                }
                "c_8" -> { // Explorador de Games
                    progresso = jogador.partidasJogadas.coerceAtMost(5)
                    if (progresso >= 5) desbloquear = true
                }
            }

            if (desbloquear && !conquista.desbloqueada) {
                val conquistaAtualizada = conquista.copy(
                    desbloqueada = true,
                    progressoAtual = conquista.progressoMaximo,
                    dataDesbloqueio = "Hoje"
                )
                recemDesbloqueadas.add(conquistaAtualizada)
                conquistaAtualizada
            } else {
                conquista.copy(progressoAtual = progresso)
            }
        }

        return Pair(listaAtualizada, recemDesbloqueadas)
    }
}
