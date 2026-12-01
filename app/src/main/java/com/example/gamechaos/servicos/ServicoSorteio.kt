package com.example.gamechaos.servicos

import com.example.gamechaos.dados.ListaJogos
import com.example.gamechaos.dados.ListaMissoes
import com.example.gamechaos.modelos.CategoriaMissao
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.modelos.Jogo
import com.example.gamechaos.modelos.Missao

data class TriadeCaos(
    val jogo: Jogo,
    val missaoPrincipal: Missao,
    val restricaoInesperada: String,
    val objetivoBonus: String,
    val pontosBonusPotenciais: Int = 20
)

class ServicoSorteio {

    fun sortearJogo(categoriaFiltro: String? = null): Jogo {
        val jogosDisponiveis = if (!categoriaFiltro.isNullOrEmpty() && categoriaFiltro != "Todos") {
            ListaJogos.jogos.filter { it.categoria.contains(categoriaFiltro, ignoreCase = true) }
                .ifEmpty { ListaJogos.jogos }
        } else {
            ListaJogos.jogos
        }
        return jogosDisponiveis.random()
    }

    fun sortearMissao(jogoId: String, categoriaFiltro: CategoriaMissao? = null): Missao {
        val missoesDoJogo = ListaMissoes.obterPorJogo(jogoId)
        val missoesFiltradas = if (categoriaFiltro != null) {
            missoesDoJogo.filter { it.categoria == categoriaFiltro }.ifEmpty { missoesDoJogo }
        } else {
            missoesDoJogo
        }
        return missoesFiltradas.random()
    }

    fun sortearCompleto(): Triple<Jogo, Missao, String> {
        val jogo = sortearJogo()
        val missao = sortearMissao(jogo.id)
        val desafiosExtras = listOf(
            "Jogar sem usar fones de ouvido.",
            "Completar a missão em silêncio absoluto.",
            "Alternar o controle/teclado com a mão não dominante.",
            "Concluir sem tomar nenhum dano desnecessário.",
            "Sem utilizar itens de cura durante o desafio."
        )
        val desafioExtra = desafiosExtras.random()
        return Triple(jogo, missao, desafioExtra)
    }

    fun sortearModoCaos(jogoParam: Jogo? = null): TriadeCaos {
        val jogo = jogoParam ?: sortearJogo()
        val missao = sortearMissao(jogo.id)

        val restricoesInesperadas = listOf(
            "Não utilize a habilidade secundária do seu personagem.",
            "Jogue sem olhar para o minimapa/radar.",
            "Não utilize itens de cura durante toda a rodada.",
            "Não fale nada enquanto estiver executando a missão.",
            "Realize o objetivo apenas andando de costas ou agachado.",
            "Proibido usar armas ou ferramentas da cor azul."
        )

        val objetivosBonus = listOf(
            "Completar a missão principal sem morrer nenhuma vez.",
            "Finalizar o objetivo em menos da metade do tempo estimado.",
            "Conseguir um elemento bônus antes de entregar a missão.",
            "Fazer um gesto/emote após cumprir cada etapa.",
            "Ajudar um parceiro de equipe a sobreviver ao mesmo tempo."
        )

        return TriadeCaos(
            jogo = jogo,
            missaoPrincipal = missao,
            restricaoInesperada = restricoesInesperadas.random(),
            objetivoBonus = objetivosBonus.random(),
            pontosBonusPotenciais = 20
        )
    }
}
