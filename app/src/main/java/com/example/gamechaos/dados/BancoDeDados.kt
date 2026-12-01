package com.example.gamechaos.dados

import android.content.Context
import android.content.SharedPreferences
import com.example.gamechaos.modelos.Competicao
import com.example.gamechaos.modelos.Conquista
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.modelos.ModoJogo
import com.example.gamechaos.modelos.Resultado
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class BancoDeDados(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("game_chaos_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        @Volatile
        private var INSTANCE: BancoDeDados? = null

        fun obterInstancia(context: Context): BancoDeDados {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: BancoDeDados(context.applicationContext).also { INSTANCE = it }
            }
        }
    }

    init {
        try {
            var jogador = obterJogadorAtual()
            if (jogador == null || jogador.avatarId.isNullOrBlank()) {
                val jogadorPadrao = Jogador(
                    id = "p_1",
                    nome = "Player Chaos",
                    email = "player@gamechaos.com",
                    pontosTotais = 120,
                    nivel = 2,
                    avatarId = "gamepad",
                    missoesConcluidas = 3,
                    missoesFracassadas = 1,
                    vitoriasCompeticao = 1,
                    partidasJogadas = 4,
                    maiorPontuacaoRodada = 50
                )
                salvarJogadorAtual(jogadorPadrao)
                val lista = mutableListOf(
                    jogadorPadrao,
                    Jogador(id = "p_2", nome = "ProGamer", pontosTotais = 250, nivel = 3, avatarId = "flash"),
                    Jogador(id = "p_3", nome = "MestreChaos", pontosTotais = 180, nivel = 2, avatarId = "fire"),
                    Jogador(id = "p_4", nome = "NoobFriendly", pontosTotais = 60, nivel = 1, avatarId = "target")
                )
                salvarListaJogadores(lista)
            }
            if (obterConquistas().isEmpty()) {
                salvarConquistas(ListaConquistas.conquistasPadrao)
            }
        } catch (e: Exception) {
            prefs.edit().clear().apply()
        }
    }

    // JOGADOR ATUAL
    fun salvarJogadorAtual(jogador: Jogador) {
        val avatarLimpo = if (jogador.avatarId.isNullOrBlank()) "gamepad" else jogador.avatarId
        val jogadorSeguro = jogador.copy(avatarId = avatarLimpo)
        prefs.edit().putString("jogador_atual", gson.toJson(jogadorSeguro)).apply()
        atualizarJogadorNaLista(jogadorSeguro)
    }

    fun obterJogadorAtual(): Jogador? {
        val json = prefs.getString("jogador_atual", null) ?: return null
        return try {
            val j = gson.fromJson(json, Jogador::class.java) ?: return null
            val avatarLimpo = if (j.avatarId.isNullOrBlank()) "gamepad" else j.avatarId
            val nomeLimpo = if (j.nome.isNullOrBlank()) "Player" else j.nome
            j.copy(nome = nomeLimpo, avatarId = avatarLimpo)
        } catch (e: Exception) {
            null
        }
    }

    // LISTA DE JOGADORES
    fun salvarListaJogadores(lista: List<Jogador>) {
        val listaSegura = lista.map { j ->
            val avatarLimpo = if (j.avatarId.isNullOrBlank()) "gamepad" else j.avatarId
            val nomeLimpo = if (j.nome.isNullOrBlank()) "Player" else j.nome
            j.copy(nome = nomeLimpo, avatarId = avatarLimpo)
        }
        prefs.edit().putString("lista_jogadores", gson.toJson(listaSegura)).apply()
    }

    fun obterListaJogadores(): List<Jogador> {
        val json = prefs.getString("lista_jogadores", null) ?: return emptyList()
        val type = object : TypeToken<List<Jogador>>() {}.type
        return try {
            val list = gson.fromJson<List<Jogador>>(json, type) ?: return emptyList()
            list.filterNotNull().map { j ->
                val avatar = if (j.avatarId.isNullOrBlank()) "gamepad" else j.avatarId
                val nome = if (j.nome.isNullOrBlank()) "Jogador" else j.nome
                val id = if (j.id.isNullOrBlank()) "p_${System.currentTimeMillis()}" else j.id
                j.copy(id = id, nome = nome, avatarId = avatar)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun atualizarJogadorNaLista(jogador: Jogador) {
        val lista = obterListaJogadores().toMutableList()
        val index = lista.indexOfFirst { it.id == jogador.id }
        if (index != -1) {
            lista[index] = jogador
        } else {
            lista.add(jogador)
        }
        salvarListaJogadores(lista)
    }

    // HISTORICO / RESULTADOS
    fun salvarResultado(resultado: Resultado) {
        val lista = obterResultados().toMutableList()
        lista.add(0, resultado)
        prefs.edit().putString("historico_resultados", gson.toJson(lista)).apply()
    }

    fun obterResultados(): List<Resultado> {
        val json = prefs.getString("historico_resultados", null) ?: return emptyList()
        val type = object : TypeToken<List<Resultado>>() {}.type
        return try {
            val list = gson.fromJson<List<Resultado>>(json, type) ?: return emptyList()
            list.filterNotNull().map { r ->
                val id = if (r.id.isNullOrBlank()) "r_0" else r.id
                val jNome = if (r.jogoNome.isNullOrBlank()) "Game" else r.jogoNome
                val mTitulo = if (r.missaoTitulo.isNullOrBlank()) "Missão" else r.missaoTitulo
                val jogId = if (r.jogadorId.isNullOrBlank()) "p_1" else r.jogadorId
                val jogNome = if (r.jogadorNome.isNullOrBlank()) "Player" else r.jogadorNome
                val dif = r.dificuldade ?: Dificuldade.FACIL
                val modo = r.modoJogo ?: ModoJogo.JOGO_ESPECIFICO
                r.copy(
                    id = id,
                    jogoNome = jNome,
                    missaoTitulo = mTitulo,
                    jogadorId = jogId,
                    jogadorNome = jogNome,
                    dificuldade = dif,
                    modoJogo = modo
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    // CONQUISTAS
    fun salvarConquistas(conquistas: List<Conquista>) {
        prefs.edit().putString("conquistas", gson.toJson(conquistas)).apply()
    }

    fun obterConquistas(): List<Conquista> {
        val json = prefs.getString("conquistas", null) ?: return emptyList()
        val type = object : TypeToken<List<Conquista>>() {}.type
        return try {
            val list = gson.fromJson<List<Conquista>>(json, type) ?: return emptyList()
            list.filterNotNull().map { c ->
                val key = if (c.iconeKey.isNullOrBlank()) "trophy" else c.iconeKey
                val titulo = if (c.titulo.isNullOrBlank()) "Conquista" else c.titulo
                val desc = if (c.descricao.isNullOrBlank()) "" else c.descricao
                val id = if (c.id.isNullOrBlank()) "c_0" else c.id
                c.copy(id = id, titulo = titulo, descricao = desc, iconeKey = key)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    // SALA COMPETICAO ATIVA
    fun salvarCompeticao(competicao: Competicao) {
        prefs.edit().putString("competicao_ativa", gson.toJson(competicao)).apply()
    }

    fun obterCompeticaoAtiva(): Competicao? {
        val json = prefs.getString("competicao_ativa", null) ?: return null
        return try {
            val c = gson.fromJson(json, Competicao::class.java) ?: return null
            if (c.id == null || c.codigoSala == null) return null
            c
        } catch (e: Exception) {
            null
        }
    }

    fun limparCompeticaoAtiva() {
        prefs.edit().remove("competicao_ativa").apply()
    }
}
