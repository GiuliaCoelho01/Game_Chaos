package com.example.gamechaos.telas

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BarraNavegacao
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.componentes.IconesUtils
import com.example.gamechaos.componentes.IndicadorPontuacao
import com.example.gamechaos.modelos.Jogador
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.RosaCaos
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario
import com.example.gamechaos.tema.VerdeSucesso

@Composable
fun TelaPerfil(
    jogador: Jogador,
    onLogout: () -> Unit,
    onNavegarHistorico: () -> Unit,
    onNavegarRota: (String) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    val taxaSucesso = remember(jogador) {
        if (jogador.partidasJogadas > 0) {
            ((jogador.missoesConcluidas.toFloat() / jogador.partidasJogadas) * 100).toInt()
        } else 0
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FundoGamerCanvas()

        Scaffold(
            bottomBar = {
                BarraNavegacao(
                    rotaAtual = "perfil",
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    if (onVoltar != null) {
                        BotaoVoltar(onVoltar = onVoltar)
                    } else {
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(90.dp)
                                .clip(CircleShape)
                                .background(Brush.radialGradient(listOf(RoxoGame, AzulEletrico))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = IconesUtils.obterIconeAvatar(jogador.avatarId),
                                contentDescription = jogador.nome,
                                tint = TextoBranco,
                                modifier = Modifier.size(48.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = jogador.nome,
                            color = TextoBranco,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (jogador.email.isNotBlank()) jogador.email else "Jogador Chaos",
                            color = TextoSecundario,
                            fontSize = 13.sp
                        )
                    }
                }

                item {
                    IndicadorPontuacao(
                        pontosTotais = jogador.pontosTotais,
                        nivel = jogador.nivel
                    )
                }

                item {
                    Text(
                        text = "ESTATÍSTICAS DO JOGADOR",
                        color = TextoBranco,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatCard("Concluídas", "${jogador.missoesConcluidas}", Icons.Rounded.CheckCircle, VerdeSucesso, Modifier.weight(1f))
                            StatCard("Fracassadas", "${jogador.missoesFracassadas}", Icons.Rounded.Cancel, RosaCaos, Modifier.weight(1f))
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatCard("Vitórias", "${jogador.vitoriasCompeticao}", Icons.Rounded.EmojiEvents, AmareloOuro, Modifier.weight(1f))
                            StatCard("Taxa Sucesso", "$taxaSucesso%", Icons.Rounded.BarChart, AzulEletrico, Modifier.weight(1f))
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))

                    BotaoPersonalizado(
                        texto = "VER HISTÓRICO DE PARTIDAS",
                        icone = Icons.Rounded.History,
                        gradienteCores = GradienteRoxoAzul,
                        onClick = onNavegarHistorico
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    BotaoPersonalizado(
                        texto = "SAIR DA CONTA",
                        icone = Icons.AutoMirrored.Rounded.ExitToApp,
                        gradienteCores = listOf(androidx.compose.ui.graphics.Color.DarkGray, androidx.compose.ui.graphics.Color.Black),
                        onClick = onLogout
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    titulo: String,
    valor: String,
    icone: ImageVector,
    corValor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(FundoCartao)
            .padding(16.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icone,
                    contentDescription = titulo,
                    tint = corValor,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = titulo, color = TextoSecundario, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = valor, color = corValor, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}
