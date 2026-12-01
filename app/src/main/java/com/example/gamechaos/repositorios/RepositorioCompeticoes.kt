package com.example.gamechaos.repositorios

import android.content.Context
import com.example.gamechaos.dados.BancoDeDados
import com.example.gamechaos.modelos.Competicao
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.servicos.ServicoCompeticao

class RepositorioCompeticoes(context: Context) {
    private val banco = BancoDeDados.obterInstancia(context)
    private val servicoCompeticao = ServicoCompeticao()

    fun criarSala(nomeSala: String, rodadas: Int, criador: Jogador): Competicao {
        val competicao = servicoCompeticao.criarCompeticao(nomeSala, rodadas, criador)
        banco.salvarCompeticao(competicao)
        return competicao
    }

    fun obterCompeticaoAtiva(): Competicao? {
        return banco.obterCompeticaoAtiva()
    }

    fun entrarNaSala(codigoSala: String, jogador: Jogador): Competicao? {
        val atual = banco.obterCompeticaoAtiva()
        if (atual != null && atual.codigoSala.equals(codigoSala, ignoreCase = true)) {
            val atualizada = servicoCompeticao.adicionarJogador(atual, jogador)
            banco.salvarCompeticao(atualizada)
            return atualizada
        }
        // Se não houver competicao salva, cria uma sala rápida para o código
        val nova = servicoCompeticao.criarCompeticao("Sala #$codigoSala", 3, jogador)
        val salaComCodigo = nova.copy(codigoSala = codigoSala.uppercase())
        banco.salvarCompeticao(salaComCodigo)
        return salaComCodigo
    }

    fun registrarPontosRodada(pontosPorJogador: Map<String, Int>): Competicao? {
        val atual = banco.obterCompeticaoAtiva() ?: return null
        val atualizada = servicoCompeticao.registrarPontosRodada(atual, pontosPorJogador)
        banco.salvarCompeticao(atualizada)
        return atualizada
    }

    fun finalizarCompeticao() {
        banco.limparCompeticaoAtiva()
    }
}
