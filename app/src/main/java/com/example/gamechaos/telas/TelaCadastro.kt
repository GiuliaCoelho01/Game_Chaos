package com.example.gamechaos.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.BotaoVoltar
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.componentes.IconesUtils
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaCadastro(
    onCadastroSucesso: (nome: String, email: String, avatar: String) -> Unit,
    onVoltarLogin: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var avatarSelecionado by remember { mutableStateOf("gamepad") }
    var erro by remember { mutableStateOf<String?>(null) }

    val avataresDisponiveis = listOf("gamepad", "flash", "fire", "trophy", "crown", "rocket", "target", "star", "shield", "diamond")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoEscuro)
    ) {
        FundoGamerCanvas()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            BotaoVoltar(onVoltar = onVoltarLogin)

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "CRIAR CONTA GAME CHAOS",
                color = TextoBranco,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Escolha seu avatar e entre no jogo!",
                color = TextoSecundario,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "SELECIONE SEU AVATAR:", color = AmareloOuro, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                avataresDisponiveis.take(5).forEach { avatarId ->
                    val sel = avatarSelecionado == avatarId
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(FundoCartao)
                            .border(
                                2.dp,
                                if (sel) RoxoGame else Color.Transparent,
                                CircleShape
                            )
                            .clickable { avatarSelecionado = avatarId },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = IconesUtils.obterIconeAvatar(avatarId),
                            contentDescription = avatarId,
                            tint = if (sel) RoxoGame else TextoSecundario,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it; erro = null },
                label = { Text("Nome de Jogador") },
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

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it; erro = null },
                label = { Text("Email") },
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

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = senha,
                onValueChange = { senha = it; erro = null },
                label = { Text("Senha") },
                visualTransformation = PasswordVisualTransformation(),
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

            if (erro != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = erro!!, color = androidx.compose.ui.graphics.Color.Red, fontSize = 12.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            BotaoPersonalizado(
                texto = "FINALIZAR CADASTRO",
                gradienteCores = GradienteRosaAmarelo,
                onClick = {
                    if (nome.isNotBlank() && email.isNotBlank()) {
                        onCadastroSucesso(nome, email, avatarSelecionado)
                    } else {
                        erro = "Preencha nome e email para se cadastrar."
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Já possui uma conta? Fazer Login",
                color = TextoSecundario,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onVoltarLogin() }
            )
        }
    }
}
