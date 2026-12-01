package com.example.gamechaos.dados

import com.example.gamechaos.modelos.Jogo

object ListaJogos {
    val jogos: List<Jogo> = listOf(
        Jogo(
            id = "minecraft",
            nome = "Minecraft",
            categoria = "Sandbox / Aventura",
            descricao = "Construa, explore e sobreviva num mundo infinito de blocos.",
            iconeKey = "minecraft",
            corTemaHex = "#45D483"
        ),
        Jogo(
            id = "easportsfc",
            nome = "EA Sports FC / FIFA",
            categoria = "Esportes / Futebol",
            descricao = "Mostre suas habilidades nos gramados virtuais com os melhores times.",
            iconeKey = "easportsfc",
            corTemaHex = "#397BFF"
        ),
        Jogo(
            id = "amongus",
            nome = "Among Us",
            categoria = "Party / Mistério",
            descricao = "Descubra quem é o Impostor antes que a nave seja sabotada!",
            iconeKey = "amongus",
            corTemaHex = "#FF4FA3"
        ),
        Jogo(
            id = "thesims4",
            nome = "The Sims 4",
            categoria = "Simulação de Vida",
            descricao = "Crie Sims, viva vidas hilárias e construa a casa dos sonhos.",
            iconeKey = "thesims4",
            corTemaHex = "#45D483"
        ),
        Jogo(
            id = "roblox",
            nome = "Roblox",
            categoria = "Plataforma / Sandbox",
            descricao = "Jogue milhões de experiências criadas pela comunidade global.",
            iconeKey = "roblox",
            corTemaHex = "#FF5252"
        ),
        Jogo(
            id = "fortnite",
            nome = "Fortnite",
            categoria = "Battle Royale",
            descricao = "Construa, atire e seja o último sobrevivente na ilha do Caos.",
            iconeKey = "fortnite",
            corTemaHex = "#7047EB"
        ),
        Jogo(
            id = "valorant",
            nome = "Valorant",
            categoria = "FPS Tático",
            descricao = "Combine mira afiada e habilidades de agentes num combate 5v5.",
            iconeKey = "valorant",
            corTemaHex = "#FF4FA3"
        ),
        Jogo(
            id = "freefire",
            nome = "Free Fire",
            categoria = "Battle Royale Mobile",
            descricao = "Partidas rápidas e intensas para ser o último sobrevivente em pé.",
            iconeKey = "freefire",
            corTemaHex = "#FFD166"
        ),
        Jogo(
            id = "gtav",
            nome = "GTA V / GTA Online",
            categoria = "Ação / Mundo Aberto",
            descricao = "Domine Los Santos com assaltos, corridas e muita confusão.",
            iconeKey = "gtav",
            corTemaHex = "#45D483"
        ),
        Jogo(
            id = "stardewvalley",
            nome = "Stardew Valley",
            categoria = "Simulação / RPG",
            descricao = "Herde a fazenda do seu avô, plante, pesque e faça amigos.",
            iconeKey = "stardewvalley",
            corTemaHex = "#FFD166"
        ),
        Jogo(
            id = "terraria",
            nome = "Terraria",
            categoria = "Aventura 2D / Sandbox",
            descricao = "Escave, lute, explore e construa num vasto mundo 2D.",
            iconeKey = "terraria",
            corTemaHex = "#7047EB"
        ),
        Jogo(
            id = "brawlstars",
            nome = "Brawl Stars",
            categoria = "Action / Arena",
            descricao = "Combates acelerados multiplayer 3v3 e Battle Royale vibrante.",
            iconeKey = "brawlstars",
            corTemaHex = "#397BFF"
        ),
        Jogo(
            id = "rocketleague",
            nome = "Rocket League",
            categoria = "Esportes / Ação",
            descricao = "Futebol de carros turbinados com acrobacias aéreas incríveis.",
            iconeKey = "rocketleague",
            corTemaHex = "#397BFF"
        ),
        Jogo(
            id = "fallguys",
            nome = "Fall Guys",
            categoria = "Party / Obstáculos",
            descricao = "Corra contra dezenas de jujubas numa maratona de desastres divertidos.",
            iconeKey = "fallguys",
            corTemaHex = "#FF4FA3"
        ),
        Jogo(
            id = "overcooked",
            nome = "Overcooked",
            categoria = "Cooperativo / Cozinha",
            descricao = "Cozinhe sob pressão num trabalho em equipe caótico e viciante.",
            iconeKey = "overcooked",
            corTemaHex = "#FFD166"
        ),
        Jogo(
            id = "mariokart",
            nome = "Mario Kart",
            categoria = "Corrida / Party",
            descricao = "Corra em pistas malucas e jogue cascos em seus melhores amigos.",
            iconeKey = "mariokart",
            corTemaHex = "#FF5252"
        ),
        Jogo(
            id = "cs2",
            nome = "Counter-Strike 2",
            categoria = "FPS Competitivo",
            descricao = "O clássico jogo de tiro tático com Spike/C4 e estratégia de equipe.",
            iconeKey = "cs2",
            corTemaHex = "#FFD166"
        ),
        Jogo(
            id = "lol",
            nome = "League of Legends",
            categoria = "MOBA",
            descricao = "Destrua o Nexus inimigo numa batalha épica em Summoner's Rift.",
            iconeKey = "lol",
            corTemaHex = "#397BFF"
        ),
        Jogo(
            id = "pummelparty",
            nome = "Pummel Party",
            categoria = "Party Game",
            descricao = "Jogo de tabuleiro e minigames absurdos para destruir amizades.",
            iconeKey = "pummelparty",
            corTemaHex = "#7047EB"
        ),
        Jogo(
            id = "humanfallflat",
            nome = "Human: Fall Flat",
            categoria = "Puzzle / Física",
            descricao = "Resolva quebra-cabeças com humanos desengonçados numa física maluca.",
            iconeKey = "humanfallflat",
            corTemaHex = "#45D483"
        )
    )

    fun obterPorId(id: String): Jogo? {
        return jogos.find { it.id.equals(id, ignoreCase = true) }
    }
}
