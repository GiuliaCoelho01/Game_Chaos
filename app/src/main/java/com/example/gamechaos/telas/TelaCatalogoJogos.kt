package com.example.gamechaos.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BarraNavegacao
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.CartaoJogo
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.Jogo
import com.example.gamechaos.repositorios.RepositorioJogos
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaCatalogoJogos(
    onJogoSelecionado: (Jogo) -> Unit,
    onNavegarRota: (String) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    val repositorio = remember { RepositorioJogos() }
    var busca by remember { mutableStateOf("") }
    var categoriaSelecionada by remember { mutableStateOf("Todos") }

    val categorias = remember { repositorio.obterCategoriasDisponiveis() }
    val jogosFiltrados = remember(busca, categoriaSelecionada) {
        repositorio.buscarJogos(busca, categoriaSelecionada)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FundoGamerCanvas()

        Scaffold(
            bottomBar = {
                BarraNavegacao(
                    rotaAtual = "catalogo",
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

                Text(
                    text = "CATÁLOGO DE JOGOS",
                    color = TextoBranco,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Escolha um jogo ou deixe o Caos sortear!",
                    color = TextoSecundario,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = busca,
                    onValueChange = { busca = it },
                    label = { Text("Pesquisar jogo...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RoxoGame,
                        unfocusedBorderColor = FundoCartao,
                        focusedLabelColor = RoxoGame,
                        unfocusedLabelColor = TextoSecundario,
                        focusedTextColor = TextoBranco,
                        unfocusedTextColor = TextoBranco
                    ),
                    shape = RoundedCornerShape(14.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(categorias) { cat ->
                        val selecionada = categoriaSelecionada == cat
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (selecionada) RoxoGame else FundoCartao)
                                .clickable { categoriaSelecionada = cat }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = cat,
                                color = if (selecionada) TextoBranco else TextoSecundario,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(jogosFiltrados) { jogo ->
                        CartaoJogo(
                            jogo = jogo,
                            onClick = { onJogoSelecionado(jogo) }
                        )
                    }
                }
            }
        }
    }
}
