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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.servicos.ServicoPontuacao
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.RosaCaos
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario
import com.example.gamechaos.tema.VerdeSucesso

@Composable
fun TelaResultadoPartida(
    jogoNome: String,
    missaoTitulo: String,
    dificuldade: Dificuldade,
    eModoCaos: Boolean = false,
    onSalvarResultado: (concluida: Boolean, pontosCalculados: Int) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    val servicoPontuacao = remember { ServicoPontuacao() }
    var cumpriuMissao by remember { mutableStateOf(true) }
    var cumpriuRestricao by remember { mutableStateOf(false) }
    var cumpriuBonus by remember { mutableStateOf(false) }

    val pontosCalculados = remember(cumpriuMissao, cumpriuRestricao, cumpriuBonus) {
        if (eModoCaos) {
            servicoPontuacao.calcularPontosModoCaos(
                dificuldadePrincipal = dificuldade,
                cumpriuPrincipal = cumpriuMissao,
                cumpriuRestricao = cumpriuRestricao,
                cumpriuBonus = cumpriuBonus
            )
        } else {
            if (cumpriuMissao) servicoPontuacao.calcularPontosMissao(dificuldade) else 0
        }
    }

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
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            if (onVoltar != null) {
                BotaoVoltar(onVoltar = onVoltar)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Resultado",
                    tint = AmareloOuro,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "RESULTADO DA PARTIDA",
                    color = AmareloOuro,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$jogoNome • $missaoTitulo",
                color = TextoSecundario,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(FundoCartao)
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Missão Principal Concluída?",
                            color = TextoBranco,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Checkbox(
                            checked = cumpriuMissao,
                            onCheckedChange = { cumpriuMissao = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = VerdeSucesso,
                                uncheckedColor = TextoSecundario
                            )
                        )
                    }

                    if (eModoCaos) {
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Restrição Inesperada (+15 pts)?",
                                color = RosaCaos,
                                fontSize = 14.sp
                            )
                            Checkbox(
                                checked = cumpriuRestricao,
                                onCheckedChange = { cumpriuRestricao = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = RosaCaos,
                                    uncheckedColor = TextoSecundario
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Objetivo Bônus (+20 pts)?",
                                color = AmareloOuro,
                                fontSize = 14.sp
                            )
                            Checkbox(
                                checked = cumpriuBonus,
                                onCheckedChange = { cumpriuBonus = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = AmareloOuro,
                                    uncheckedColor = TextoSecundario
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "PONTUAÇÃO OBTIDA:",
                color = TextoSecundario,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "+$pontosCalculados PTS",
                color = if (cumpriuMissao) AmareloOuro else androidx.compose.ui.graphics.Color.Red,
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(30.dp))

            BotaoPersonalizado(
                texto = "CONFIRMAR E SALVAR",
                gradienteCores = GradienteRosaAmarelo,
                onClick = { onSalvarResultado(cumpriuMissao, pontosCalculados) }
            )
        }
    }
}
