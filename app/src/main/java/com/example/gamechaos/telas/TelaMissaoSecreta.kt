package com.example.gamechaos.telas

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.CartaoMissao
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.Jogo
import com.example.gamechaos.modelos.Missao
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaMissaoSecreta(
    jogo: Jogo,
    missao: Missao,
    nomeJogador: String = "Player",
    onConcluirPartida: (Boolean) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    var revelada by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoEscuro),
        contentAlignment = Alignment.Center
    ) {
        FundoGamerCanvas()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            if (onVoltar != null) {
                BotaoVoltar(onVoltar = onVoltar)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.VisibilityOff,
                    contentDescription = "Secreta",
                    tint = AmareloOuro,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "DESAFIO DA PARTIDA",
                    color = AmareloOuro,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Jogador: $nomeJogador • Jogo: ${jogo.nome}",
                color = TextoSecundario,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            CartaoMissao(
                missao = missao,
                escondida = !revelada
            )

            Spacer(modifier = Modifier.height(24.dp))

            BotaoPersonalizado(
                texto = if (revelada) "ESCONDER MISSÃO" else "TOQUE PARA REVELAR",
                gradienteCores = if (revelada) listOf(androidx.compose.ui.graphics.Color.DarkGray, androidx.compose.ui.graphics.Color.Gray) else GradienteRoxoAzul,
                onClick = { revelada = !revelada }
            )

            Spacer(modifier = Modifier.height(16.dp))

            AnimatedVisibility(visible = revelada) {
                BotaoPersonalizado(
                    texto = "REGISTRAR RESULTADO DA PARTIDA",
                    gradienteCores = GradienteRosaAmarelo,
                    onClick = { onConcluirPartida(true) }
                )
            }
        }
    }
}
