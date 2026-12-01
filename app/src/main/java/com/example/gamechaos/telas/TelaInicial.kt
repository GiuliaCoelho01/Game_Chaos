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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Whatshot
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
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.componentes.IconesUtils
import com.example.gamechaos.componentes.IndicadorPontuacao
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.modelos.ModoJogo
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteCaos
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaInicial(
    jogadorAtual: Jogador,
    onNavegarModo: (ModoJogo) -> Unit,
    onNavegarRota: (String) -> Unit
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
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "BEM-VINDO AO CAOS,",
                                color = TextoSecundario,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = jogadorAtual.nome,
                                color = TextoBranco,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(RoxoGame.copy(alpha = 0.3f))
                                .clickable { onNavegarRota("perfil") },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = IconesUtils.obterIconeAvatar(jogadorAtual.avatarId),
                                contentDescription = "Perfil",
                                tint = RoxoGame,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }

                item {
                    IndicadorPontuacao(
                        pontosTotais = jogadorAtual.pontosTotais,
                        nivel = jogadorAtual.nivel
                    )
                }

                item {
                    Text(
                        text = "MODOS DE JOGO",
                        color = TextoBranco,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        ModoJogoCardItem(
                            modo = ModoJogo.JOGO_ESPECIFICO,
                            gradiente = GradienteRoxoAzul,
                            onClick = { onNavegarModo(ModoJogo.JOGO_ESPECIFICO) }
                        )
                        ModoJogoCardItem(
                            modo = ModoJogo.SORTEIO_COMPLETO,
                            gradiente = GradienteRosaAmarelo,
                            onClick = { onNavegarModo(ModoJogo.SORTEIO_COMPLETO) }
                        )
                        ModoJogoCardItem(
                            modo = ModoJogo.MODO_COMPETICAO,
                            gradiente = listOf(AzulEletrico, RoxoGame),
                            onClick = { onNavegarModo(ModoJogo.MODO_COMPETICAO) }
                        )
                        ModoJogoCardItem(
                            modo = ModoJogo.MODO_CAOS,
                            gradiente = GradienteCaos,
                            onClick = { onNavegarModo(ModoJogo.MODO_CAOS) }
                        )
                    }
                }

                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(FundoCartao)
                            .padding(18.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Whatshot,
                                contentDescription = "Desafio",
                                tint = AmareloOuro,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = "DESAFIO DIÁRIO DO CAOS",
                                    color = AmareloOuro,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Complete 3 missões hoje e ganhe +50 XP bônus!",
                                    color = TextoSecundario,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun ModoJogoCardItem(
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
            .padding(20.dp)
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
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = modo.titulo,
                    color = TextoBranco,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = modo.descricao,
                    color = TextoBranco.copy(alpha = 0.85f),
                    fontSize = 12.sp
                )
            }
        }
    }
}
