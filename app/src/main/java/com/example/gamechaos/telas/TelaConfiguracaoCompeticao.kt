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
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaConfiguracaoCompeticao(
    onCriarSala: (nome: String, rodadas: Int) -> Unit,
    onEntrarSala: (codigo: String) -> Unit,
    onVoltar: (() -> Unit)? = null
) {
    var nomeSala by remember { mutableStateOf("") }
    var rodadas by remember { mutableFloatStateOf(3f) }
    var codigoEntrada by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }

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
                    imageVector = Icons.Rounded.EmojiEvents,
                    contentDescription = "Competição",
                    tint = AmareloOuro,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "MODO COMPETIÇÃO",
                    color = AmareloOuro,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Crie uma nova sala ou entre pelo código!",
                color = TextoSecundario,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(FundoCartao)
                    .padding(18.dp)
            ) {
                Column {
                    Text(
                        text = "CRIAR NOVA SALA",
                        color = TextoBranco,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = nomeSala,
                        onValueChange = { nomeSala = it },
                        label = { Text("Nome da Sala") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RoxoGame,
                            unfocusedBorderColor = FundoEscuro,
                            focusedLabelColor = RoxoGame,
                            unfocusedLabelColor = TextoSecundario,
                            focusedTextColor = TextoBranco,
                            unfocusedTextColor = TextoBranco
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Quantidade de Rodadas:", color = TextoSecundario, fontSize = 13.sp)
                        Text(
                            text = "${rodadas.toInt()} Rodadas",
                            color = AmareloOuro,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Slider(
                        value = rodadas,
                        onValueChange = { rodadas = it },
                        valueRange = 1f..10f,
                        steps = 8,
                        colors = SliderDefaults.colors(
                            thumbColor = RoxoGame,
                            activeTrackColor = AzulEletrico,
                            inactiveTrackColor = FundoEscuro
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    BotaoPersonalizado(
                        texto = "CRIAR SALA AGORA",
                        gradienteCores = GradienteRoxoAzul,
                        onClick = { onCriarSala(nomeSala, rodadas.toInt()) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(FundoCartao)
                    .padding(18.dp)
            ) {
                Column {
                    Text(
                        text = "ENTRAR EM SALA EXISTENTE",
                        color = TextoBranco,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = codigoEntrada,
                        onValueChange = { codigoEntrada = it.uppercase() },
                        label = { Text("Código da Sala (ex: CHAOS9)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RoxoGame,
                            unfocusedBorderColor = FundoEscuro,
                            focusedLabelColor = RoxoGame,
                            unfocusedLabelColor = TextoSecundario,
                            focusedTextColor = TextoBranco,
                            unfocusedTextColor = TextoBranco
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    BotaoPersonalizado(
                        texto = "ENTRAR NA SALA",
                        gradienteCores = GradienteRosaAmarelo,
                        onClick = {
                            if (codigoEntrada.isNotBlank()) {
                                onEntrarSala(codigoEntrada)
                            } else {
                                erro = "Digite um código de sala válido."
                            }
                        }
                    )
                }
            }
        }
    }
}
