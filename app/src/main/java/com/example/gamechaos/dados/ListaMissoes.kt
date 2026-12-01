package com.example.gamechaos.dados

import com.example.gamechaos.modelos.CategoriaMissao
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.modelos.Missao

object ListaMissoes {
    val missoes: List<Missao> = listOf(
        // MINECRAFT
        Missao(
            id = "mc_1",
            jogoId = "minecraft",
            titulo = "Torre dos Césares",
            descricao = "Construa uma torre de pelo menos 20 blocos de altura em até 3 minutos.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "mc_2",
            jogoId = "minecraft",
            titulo = "Diamante Secreto",
            descricao = "Encontre pelo menos 1 Diamante sem contar aos seus amigos onde encontrou.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "mc_3",
            jogoId = "minecraft",
            titulo = "Noite dos Corajosos",
            descricao = "Sobreviva a uma noite inteira a céu aberto sem usar armadura.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.DIFICIL
        ),
        Missao(
            id = "mc_4",
            jogoId = "minecraft",
            titulo = "Botânico Express",
            descricao = "Colete 5 tipos diferentes de flores e crie um vaso decorado.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "mc_5",
            jogoId = "minecraft",
            titulo = "Mestre do Nether",
            descricao = "Construa um pórtico do Nether e traga um bloco de Netherrack.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.LENDARIA
        ),

        // EA SPORTS FC / FIFA
        Missao(
            id = "fc_1",
            jogoId = "easportsfc",
            titulo = "Rei do Cabeceio",
            descricao = "Marque um gol de cabeça durante a partida.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "fc_2",
            jogoId = "easportsfc",
            titulo = "Herói do Banco",
            descricao = "Faça um gol utilizando um jogador vindo da reserva.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "fc_3",
            jogoId = "easportsfc",
            titulo = "Titan de Aço",
            descricao = "Vença a partida sem realizar nenhuma substituição.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "fc_4",
            jogoId = "easportsfc",
            titulo = "Goleada Lendária",
            descricao = "Vença por pelo menos 3 gols de diferença sem levar nenhum gol.",
            categoria = CategoriaMissao.COMPETICAO,
            dificuldade = Dificuldade.LENDARIA
        ),

        // AMONG US
        Missao(
            id = "au_1",
            jogoId = "amongus",
            titulo = "Sabotagem Silenciosa",
            descricao = "Como Impostor, vença a partida sem desativar a luz nenhuma vez.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.DIFICIL
        ),
        Missao(
            id = "au_2",
            jogoId = "amongus",
            titulo = "Detetive Implacável",
            descricao = "Como Tripulante, descubra o Impostor e convença a sala a votar nele na 1ª reunião.",
            categoria = CategoriaMissao.COMPETICAO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "au_3",
            jogoId = "amongus",
            titulo = "Velocista Espacial",
            descricao = "Complete todas as suas tarefas de Tripulante no menor tempo do grupo.",
            categoria = CategoriaMissao.TEMPO,
            dificuldade = Dificuldade.FACIL
        ),

        // THE SIMS 4
        Missao(
            id = "ts_1",
            jogoId = "thesims4",
            titulo = "Promoção Relâmpago",
            descricao = "Consiga uma promoção no trabalho do seu Sim no mesmo dia sim.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "ts_2",
            jogoId = "thesims4",
            titulo = "Amigo de Todos",
            descricao = "Torne-se amigo íntimo de 3 Sims vizinhos diferentes.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "ts_3",
            jogoId = "thesims4",
            titulo = "Genio Desconhecido",
            descricao = "Alcance o nível 10 em qualquer habilidade sem usar códigos de trapaça.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.LENDARIA
        ),

        // ROBLOX
        Missao(
            id = "rb_1",
            jogoId = "roblox",
            titulo = "Campeão do Obby",
            descricao = "Complete uma fase de Obby sem cair nenhuma vez.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "rb_2",
            jogoId = "roblox",
            titulo = "Caçador de Tesouros",
            descricao = "Encontre 3 itens raros escondidos no mapa do minigame.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),

        // FORTNITE
        Missao(
            id = "fn_1",
            jogoId = "fortnite",
            titulo = "Sobrevivente de Elite",
            descricao = "Chegue ao Top 20 da partida sem usar veículos.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "fn_2",
            jogoId = "fortnite",
            titulo = "Coleção Lendária",
            descricao = "Encontre e equipar pelo menos uma arma Lendária ou Mítica.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "fn_3",
            jogoId = "fortnite",
            titulo = "Mestre da Construção",
            descricao = "Vença um confronto eliminando o oponente estando numa posição mais alta.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.DIFICIL
        ),

        // VALORANT
        Missao(
            id = "val_1",
            jogoId = "valorant",
            titulo = "Especialista em Habilidades",
            descricao = "Conconsiga pelo menos 2 eliminações diretas usando habilidades do agente.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "val_2",
            jogoId = "valorant",
            titulo = "Mestre da Spike",
            descricao = "Plante ou desarme a Spike com sucesso em 2 rodadas da partida.",
            categoria = CategoriaMissao.TEMPO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "val_3",
            jogoId = "valorant",
            titulo = "Ninja Desarmador",
            descricao = "Realize um desamparo ninja ou elimine 3 inimigos na mesma rodada.",
            categoria = CategoriaMissao.COMPETICAO,
            dificuldade = Dificuldade.LENDARIA
        ),

        // FREE FIRE
        Missao(
            id = "ff_1",
            jogoId = "freefire",
            titulo = "Capa Perfeito",
            descricao = "Consiga uma eliminação com tiro na cabeça (Capa) a mais de 30m.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.MEDIA
        ),
        Missao(
            id = "ff_2",
            jogoId = "freefire",
            titulo = "Pacifista de Ouro",
            descricao = "Chegue ao Top 5 com no máximo 1 eliminação.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.DIFICIL
        ),

        // GTA V
        Missao(
            id = "gta_1",
            jogoId = "gtav",
            titulo = "Fuga dos 5 Estrelas",
            descricao = "Alcance 4 estrelas de procurado e consiga despistar a polícia com sucesso.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.DIFICIL
        ),
        Missao(
            id = "gta_2",
            jogoId = "gtav",
            titulo = "Piloto do Caos",
            descricao = "Dirija em alta velocidade no sentido contrário por 2 minutos sem bater.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.FACIL
        ),

        // STARDEW VALLEY
        Missao(
            id = "sv_1",
            jogoId = "stardewvalley",
            titulo = "Rei da Pesca",
            descricao = "Pesque um peixe de qualidade Ouro ou Iridium num único dia.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),
        Missao(
            id = "sv_2",
            jogoId = "stardewvalley",
            titulo = "Mina Profunda",
            descricao = "Desça 10 níveis nas Minas no mesmo dia de jogo.",
            categoria = CategoriaMissao.TEMPO,
            dificuldade = Dificuldade.MEDIA
        ),

        // TERRARIA
        Missao(
            id = "ter_1",
            jogoId = "terraria",
            titulo = "Derrotador de Chefes",
            descricao = "Invoque e derrote qualquer chefe do jogo sozinho.",
            categoria = CategoriaMissao.COMPETICAO,
            dificuldade = Dificuldade.DIFICIL
        ),

        // BRAWL STARS
        Missao(
            id = "bs_1",
            jogoId = "brawlstars",
            titulo = "Craque do Fute-Brawl",
            descricao = "Marque 2 gols na mesma partida de Fute-Brawl.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.FACIL
        ),

        // ROCKET LEAGUE
        Missao(
            id = "rl_1",
            jogoId = "rocketleague",
            titulo = "Gol Aéreo",
            descricao = "Faça um gol voando acima da altura da trave.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.LENDARIA
        ),

        // FALL GUYS
        Missao(
            id = "fg_1",
            jogoId = "fallguys",
            titulo = "Coroa Brilhante",
            descricao = "Garanta a qualificação na 1ª colocação numa corrida de obstáculos.",
            categoria = CategoriaMissao.COMPETICAO,
            dificuldade = Dificuldade.MEDIA
        ),

        // OVERCOOKED
        Missao(
            id = "oc_1",
            jogoId = "overcooked",
            titulo = "Cozinha sem Incêndio",
            descricao = "Conclua uma fase de 3 estrelas sem deixar NENHUM prato queimar.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.DIFICIL
        ),

        // MARIO KART
        Missao(
            id = "mk_1",
            jogoId = "mariokart",
            titulo = "Casco Certeiro",
            descricao = "Acerte um casco vermelho no 1º colocado nos últimos 500m.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.FACIL
        ),

        // COUNTER-STRIKE 2
        Missao(
            id = "cs_1",
            jogoId = "cs2",
            titulo = "Clutch de Respeito",
            descricao = "Ganhe uma rodada como o último sobrevivente da sua equipe (1v2+).",
            categoria = CategoriaMissao.COMPETICAO,
            dificuldade = Dificuldade.LENDARIA
        ),

        // LEAGUE OF LEGENDS
        Missao(
            id = "lol_1",
            jogoId = "lol",
            titulo = "Ladrão de Barão",
            descricao = "Roube um objetivo neutro (Dragão ou Barão) ou consiga um First Blood.",
            categoria = CategoriaMissao.OBJETIVO,
            dificuldade = Dificuldade.DIFICIL
        ),

        // PUMMEL PARTY
        Missao(
            id = "pp_1",
            jogoId = "pummelparty",
            titulo = "Traidor de Amigos",
            descricao = "Elimine o jogador lider no tabuleiro usando um item direto.",
            categoria = CategoriaMissao.SECRETA,
            dificuldade = Dificuldade.FACIL
        ),

        // HUMAN: FALL FLAT
        Missao(
            id = "hff_1",
            jogoId = "humanfallflat",
            titulo = "Escalada Maluca",
            descricao = "Chegue ao final da fase sem usar elevadores ou atalhos normais.",
            categoria = CategoriaMissao.RESTRICAO,
            dificuldade = Dificuldade.MEDIA
        )
    )

    fun obterPorJogo(jogoId: String): List<Missao> {
        return missoes.filter { it.jogoId.equals(jogoId, ignoreCase = true) }
            .ifEmpty { missoes }
    }
}
