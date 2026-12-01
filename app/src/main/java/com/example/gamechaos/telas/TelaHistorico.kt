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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.History
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.Resultado
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario
import com.example.gamechaos.tema.VerdeSucesso
import com.example.gamechaos.tema.VermelhoErro

@Composable
fun TelaHistorico(
    resultados: List<Resultado>,
    onNavegarRota: (String) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    var filtro by remember { mutableStateOf("Todas") }

    val listaFiltrada = remember(filtro, resultados) {
        when (filtro) {
            "Concluídas" -> resultados.filter { it.concluida }
            "Fracassadas" -> resultados.filter { !it.concluida }
            else -> resultados
        }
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
                        imageVector = Icons.Rounded.History,
                        contentDescription = "Histórico",
                        tint = AmareloOuro,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "HISTÓRICO DE PARTIDAS",
                        color = TextoBranco,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Acompanhe todas as suas missões passadas!",
                    color = TextoSecundario,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Todas", "Concluídas", "Fracassadas").forEach { opcao ->
                        val sel = filtro == opcao
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (sel) RoxoGame else FundoCartao)
                                .clickable { filtro = opcao }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = opcao,
                                color = if (sel) TextoBranco else TextoSecundario,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (listaFiltrada.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Nenhuma partida encontrada.",
                            color = TextoSecundario,
                            fontSize = 14.sp
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(listaFiltrada) { res ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(FundoCartao)
                                    .padding(16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (res.concluida) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                        contentDescription = if (res.concluida) "Concluída" else "Fracassada",
                                        tint = if (res.concluida) VerdeSucesso else VermelhoErro,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${res.jogoNome} • ${res.missaoTitulo}",
                                            color = TextoBranco,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "Modo: ${res.modoJogo.titulo} • Dificuldade: ${res.dificuldade.nomeExibicao}",
                                            color = TextoSecundario,
                                            fontSize = 12.sp
                                        )
                                    }
                                    Text(
                                        text = if (res.concluida) "+${res.pontosGanhos} PTS" else "0 PTS",
                                        color = if (res.concluida) AmareloOuro else VermelhoErro,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
