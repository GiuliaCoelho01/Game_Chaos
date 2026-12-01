package com.example.gamechaos.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BarraNavegacao
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.CartaoJogador
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaRanking(
    jogadores: List<Jogador>,
    jogadoresSala: List<Jogador> = emptyList(),
    onNavegarRota: (String) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    var abaSelecionada by remember { mutableIntStateOf(0) }

    val listaExibida = remember(abaSelecionada, jogadores, jogadoresSala) {
        val base = if (abaSelecionada == 0 || jogadoresSala.isEmpty()) jogadores else jogadoresSala
        base.sortedByDescending { it.pontosTotais }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FundoGamerCanvas()

        Scaffold(
            bottomBar = {
                BarraNavegacao(
                    rotaAtual = "ranking",
                    onNavegar = onNavegarRota
                )
            },
            containerColor = androidx.compose.ui.graphics.Color.Transparent
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 20.dp)
            ) {
                if (onVoltar != null) {
                    BotaoVoltar(onVoltar = onVoltar)
                } else {
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = "Ranking",
                        tint = AmareloOuro,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "RANKING DOS JOGADORES",
                        color = TextoBranco,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Veja quem são as lendas do Game Chaos!",
                    color = TextoSecundario,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(FundoCartao)
                        .padding(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (abaSelecionada == 0) RoxoGame else FundoCartao)
                            .clickable { abaSelecionada = 0 }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "GLOBAL",
                            color = if (abaSelecionada == 0) TextoBranco else TextoSecundario,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (abaSelecionada == 1) RoxoGame else FundoCartao)
                            .clickable { abaSelecionada = 1 }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "SALA ATIVA",
                            color = if (abaSelecionada == 1) TextoBranco else TextoSecundario,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    itemsIndexed(listaExibida) { index, jog ->
                        CartaoJogador(
                            jogador = jog,
                            posicao = index + 1
                        )
                    }
                }
            }
        }
    }
}
