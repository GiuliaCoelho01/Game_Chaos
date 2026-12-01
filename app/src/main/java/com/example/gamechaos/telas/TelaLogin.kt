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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.componentes.IlustracaoControleGamer
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.GradienteRoxoAzul
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaLogin(
    onLoginSucesso: (String) -> Unit,
    onNavegarCadastro: () -> Unit,
    onLoginConvidado: () -> Unit
) {
    var emailOuNome by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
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
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            IlustracaoControleGamer(tamanho = 64.dp)

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "GAME CHAOS",
                color = TextoBranco,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Entre e domine os sorteios!",
                color = TextoSecundario,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = emailOuNome,
                onValueChange = { emailOuNome = it; erro = null },
                label = { Text("Email ou Nome de Usuário") },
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
                texto = "ENTRAR NA CONTA",
                gradienteCores = GradienteRoxoAzul,
                onClick = {
                    if (emailOuNome.isNotBlank()) {
                        onLoginSucesso(emailOuNome)
                    } else {
                        erro = "Por favor, digite seu nome ou email."
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            BotaoPersonalizado(
                texto = "ENTRAR COMO CONVIDADO",
                gradienteCores = GradienteRosaAmarelo,
                onClick = onLoginConvidado
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Não tem uma conta? Cadastre-se aqui",
                color = AmareloOuro,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavegarCadastro() }
            )
        }
    }
}
