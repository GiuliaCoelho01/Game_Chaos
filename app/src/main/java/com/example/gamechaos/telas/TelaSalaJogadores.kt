package com.example.gamechaos.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.CartaoJogador
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.Competicao
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaSalaJogadores(
    competicao: Competicao,
    jogadores: List<Jogador>,
    onAdicionarAmigoLocal: () -> Unit,
    onIniciarPartida: () -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoEscuro)
    ) {
        FundoGamerCanvas()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            if (onVoltar != null) {
                BotaoVoltar(onVoltar = onVoltar)
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }

            Text(
                text = competicao.nomeSala,
                color = TextoBranco,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Rodada ${competicao.rodadaAtual} de ${competicao.rodadasTotais}",
                color = TextoSecundario,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(FundoCartao)
                    .border(2.dp, AmareloOuro, RoundedCornerShape(18.dp))
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "CÓDIGO EXCLUSIVO DA SALA",
                        color = TextoSecundario,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = competicao.codigoSala,
                        color = AmareloOuro,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 4.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Compartilhe com seus amigos para jogarem juntos!",
                        color = TextoSecundario,
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "JOGADORES NA SALA (${jogadores.size})",
                    color = TextoBranco,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                BotaoPersonalizado(
                    texto = "+ Adicionar Amigo",
                    gradienteCores = listOf(RoxoGame, RoxoGame),
                    onClick = onAdicionarAmigoLocal,
                    altura = 38.dp,
                    modifier = Modifier.fillMaxWidth(0.48f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(jogadores) { jog ->
                    val pontosNaSala = competicao.pontosPorJogador[jog.id] ?: 0
                    CartaoJogador(
                        jogador = jog,
                        pontosExibicao = pontosNaSala
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            BotaoPersonalizado(
                texto = "INICIAR PARTIDA DO CAOS",
                gradienteCores = GradienteRosaAmarelo,
                onClick = onIniciarPartida
            )
        }
    }
}
