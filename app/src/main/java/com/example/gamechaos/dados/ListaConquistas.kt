package com.example.gamechaos.dados

import com.example.gamechaos.modelos.Conquista

object ListaConquistas {
    val conquistasPadrao: List<Conquista> = listOf(
        Conquista(
            id = "c_1",
            titulo = "Primeira Vitória",
            descricao = "Concluiu sua primeira missão no Game Chaos com sucesso!",
            iconeKey = "first_win",
            progressoMaximo = 1
        ),
        Conquista(
            id = "c_2",
            titulo = "Veterano das Missões",
            descricao = "Conclua 10 missões com sucesso acumulando pontos.",
            iconeKey = "veteran",
            progressoMaximo = 10
        ),
        Conquista(
            id = "c_3",
            titulo = "Lenda Viva",
            descricao = "Cumpra com maestria uma missão de dificuldade Lendária (100 pts).",
            iconeKey = "legend",
            progressoMaximo = 1
        ),
        Conquista(
            id = "c_4",
            titulo = "Imparável",
            descricao = "Alcance uma sequência de 5 missões concluídas sem nenhuma falha.",
            iconeKey = "unstoppable",
            progressoMaximo = 5
        ),
        Conquista(
            id = "c_5",
            titulo = "Mestre do Caos",
            descricao = "Complete com sucesso todas as etapas do Modo Caos numa rodada.",
            iconeKey = "chaos_master",
            progressoMaximo = 1
        ),
        Conquista(
            id = "c_6",
            titulo = "Competidor Nato",
            descricao = "Participe de 10 rodadas em salas competitivas com seus amigos.",
            iconeKey = "competitor",
            progressoMaximo = 10
        ),
        Conquista(
            id = "c_7",
            titulo = "Rei da Galera",
            descricao = "Consiga o 1º lugar no ranking final de uma sala com amigos.",
            iconeKey = "king",
            progressoMaximo = 1
        ),
        Conquista(
            id = "c_8",
            titulo = "Explorador de Games",
            descricao = "Execute missões em pelo menos 5 jogos diferentes do catálogo.",
            iconeKey = "explorer",
            progressoMaximo = 5
        )
    )
}
