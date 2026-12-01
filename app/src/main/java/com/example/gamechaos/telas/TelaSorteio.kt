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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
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
import com.example.gamechaos.componentes.AnimacaoSorteio
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.FundoCartaoJogoArtistico
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.componentes.IconesUtils
import com.example.gamechaos.componentes.LogoJogoVector
import com.example.gamechaos.modelos.Jogo
import com.example.gamechaos.modelos.Missao
import com.example.gamechaos.servicos.ServicoSorteio
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.FundoElevado
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario
import com.example.gamechaos.tema.VerdeSucesso

@Composable
fun TelaSorteio(
    jogoPreSelecionado: Jogo? = null,
    onAvancarMissao: (Jogo, Missao) -> Unit,
    onConcluirMissao: (Jogo, Missao) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    val servicoSorteio = remember { ServicoSorteio() }
    var sorteando by remember { mutableStateOf(false) }
    var jogoSorteado by remember { mutableStateOf<Jogo?>(jogoPreSelecionado) }
    var missaoSorteada by remember { mutableStateOf<Missao?>(null) }
    var textoSorteio by remember { mutableStateOf(jogoPreSelecionado?.nome ?: "Pronto para sortear!") }
    var iconeVector by remember { mutableStateOf(jogoPreSelecionado?.let { IconesUtils.obterIconeJogo(it.iconeKey) }) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoEscuro),
        contentAlignment = Alignment.Center
    ) {
        FundoGamerCanvas()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            if (onVoltar != null) {
                BotaoVoltar(onVoltar = onVoltar)
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Casino,
                    contentDescription = "Sorteio",
                    tint = AmareloOuro,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "SORTEIO DO CAOS",
                    color = AmareloOuro,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Deixe o destino decidir seu próximo desafio!",
                color = TextoSecundario,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            AnimacaoSorteio(
                sorteando = sorteando,
                textoAtual = textoSorteio,
                iconeVector = iconeVector,
                onFinalizado = {
                    sorteando = false
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (jogoSorteado != null && missaoSorteada != null) {
                val j = jogoSorteado!!
                val m = missaoSorteada!!

                // Cartão Explicativo da Missão com Instruções, Pontos e Dificuldade
                CartaoExplicativoMissao(jogo = j, missao = m)

                Spacer(modifier = Modifier.height(20.dp))

                // Dois botões lado a lado: "Gerar Nova Missão" e "Missão Finalizada"
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BotaoPersonalizado(
                        texto = "Gerar Nova Missão",
                        icone = Icons.Rounded.Refresh,
                        gradienteCores = GradienteRoxoAzul,
                        enabled = !sorteando,
                        onClick = {
                            sorteando = true
                            val novaM = servicoSorteio.sortearMissao(j.id)
                            missaoSorteada = novaM
                            textoSorteio = "${j.nome}\n${novaM.titulo}"
                            iconeVector = IconesUtils.obterIconeJogo(j.iconeKey)
                        },
                        modifier = Modifier.weight(1f)
                    )

                    BotaoPersonalizado(
                        texto = "Missão Finalizada",
                        icone = Icons.Rounded.CheckCircle,
                        gradienteCores = GradienteRosaAmarelo,
                        onClick = { onConcluirMissao(j, m) },
                        modifier = Modifier.weight(1.1f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                BotaoPersonalizado(
                    texto = "IR PARA A MISSÃO SECRETA",
                    gradienteCores = listOf(FundoElevado, FundoElevado),
                    onClick = { onAvancarMissao(j, m) }
                )

                Spacer(modifier = Modifier.height(16.dp))
            } else {
                BotaoPersonalizado(
                    texto = if (jogoPreSelecionado != null) "SORTEAR MISSÃO AGORA" else "SORTEAR JOGO E MISSÃO",
                    icone = Icons.Rounded.AutoAwesome,
                    gradienteCores = GradienteRoxoAzul,
                    enabled = !sorteando,
                    onClick = {
                        sorteando = true
                        val j = jogoPreSelecionado ?: servicoSorteio.sortearJogo()
                        val m = servicoSorteio.sortearMissao(j.id)
                        jogoSorteado = j
                        missaoSorteada = m
                        textoSorteio = "${j.nome}\n${m.titulo}"
                        iconeVector = IconesUtils.obterIconeJogo(j.iconeKey)
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun CartaoExplicativoMissao(
    jogo: Jogo,
    missao: Missao,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(FundoCartao)
            .border(2.dp, missao.dificuldade.cor.copy(alpha = 0.8f), RoundedCornerShape(20.dp))
    ) {
        FundoCartaoJogoArtistico(jogoId = jogo.id)

        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Cabeçalho do Jogo
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                LogoJogoVector(
                    jogoId = jogo.id,
                    corTemaHex = jogo.corTemaHex,
                    tamanho = 48.dp
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = jogo.nome,
                        color = TextoBranco,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Jogo Selecionado • ${jogo.categoria}",
                        color = AzulEletrico,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Seção de Instruções da Missão
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(FundoElevado)
                    .padding(14.dp)
            ) {
                Column {
                    Text(
                        text = "INSTRUÇÕES E OBJETIVO DA MISSÃO",
                        color = AmareloOuro,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = missao.titulo,
                        color = TextoBranco,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = missao.descricao,
                        color = TextoSecundario,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Badges de Dificuldade e Pontuação a Acumular
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Badge Dificuldade
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(missao.dificuldade.cor.copy(alpha = 0.2f))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(missao.dificuldade.cor)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Dificuldade: ${missao.dificuldade.nomeExibicao}",
                        color = missao.dificuldade.cor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Badge Pontos A Acumular
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(AmareloOuro.copy(alpha = 0.2f))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = "XP",
                        tint = AmareloOuro,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "+${missao.dificuldade.pontos} PTS",
                        color = AmareloOuro,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
