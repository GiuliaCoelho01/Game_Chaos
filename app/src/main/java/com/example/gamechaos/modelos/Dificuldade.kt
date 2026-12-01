package com.example.gamechaos.modelos

import androidx.compose.ui.graphics.Color
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.RosaCaos
import com.example.gamechaos.tema.VerdeSucesso

enum class Dificuldade(
    val nomeExibicao: String,
    val pontos: Int,
    val cor: Color
) {
    FACIL("Fácil", 10, VerdeSucesso),
    MEDIA("Média", 25, AzulEletrico),
    DIFICIL("Difícil", 50, RosaCaos),
    LENDARIA("Lendária", 100, AmareloOuro);

    companion object {
        fun doTexto(texto: String): Dificuldade {
            return entries.find { it.name.equals(texto, ignoreCase = true) || it.nomeExibicao.equals(texto, ignoreCase = true) }
                ?: FACIL
        }
    }
}
