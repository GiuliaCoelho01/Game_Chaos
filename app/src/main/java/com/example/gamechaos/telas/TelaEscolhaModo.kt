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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BarraNavegacao
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.ModoJogo
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.GradienteCaos
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaEscolhaModo(
    onModoSelecionado: (ModoJogo) -> Unit,
    onNavegarRota: (String) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    Box(modifier = Modifier.fillMaxSize()) {
        FundoGamerCanvas()

        Scaffold(
            bottomBar = {
                BarraNavegacao(
                    rotaAtual = "inicio",
                    onNavegar = onNavegarRota
                )
            },
            containerColor = androidx.compose.ui.graphics.Color.Transparent
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    if (onVoltar != null) {
                        BotaoVoltar(onVoltar = onVoltar)
                    }

                    Text(
                        text = "SELECIONE O MODO DE JOGO",
                        color = TextoBranco,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Como você prefere desafiar seus limites hoje?",
                        color = TextoSecundario,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                item {
                    CartaoModoItem(
                        modo = ModoJogo.JOGO_ESPECIFICO,
                        gradiente = GradienteRoxoAzul,
                        onClick = { onModoSelecionado(ModoJogo.JOGO_ESPECIFICO) }
                    )
                }

                item {
                    CartaoModoItem(
                        modo = ModoJogo.SORTEIO_COMPLETO,
                        gradiente = GradienteRosaAmarelo,
                        onClick = { onModoSelecionado(ModoJogo.SORTEIO_COMPLETO) }
                    )
                }

                item {
                    CartaoModoItem(
                        modo = ModoJogo.MODO_COMPETICAO,
                        gradiente = listOf(AzulEletrico, RoxoGame),
                        onClick = { onModoSelecionado(ModoJogo.MODO_COMPETICAO) }
                    )
                }

                item {
                    CartaoModoItem(
                        modo = ModoJogo.MODO_CAOS,
                        gradiente = GradienteCaos,
                        onClick = { onModoSelecionado(ModoJogo.MODO_CAOS) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CartaoModoItem(
    modo: ModoJogo,
    gradiente: List<androidx.compose.ui.graphics.Color>,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Brush.horizontalGradient(gradiente))
            .clickable { onClick() }
            .padding(22.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = modo.icone,
                contentDescription = modo.titulo,
                tint = TextoBranco,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.width(18.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = modo.titulo,
                    color = TextoBranco,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = modo.descricao,
                    color = TextoBranco.copy(alpha = 0.9f),
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
