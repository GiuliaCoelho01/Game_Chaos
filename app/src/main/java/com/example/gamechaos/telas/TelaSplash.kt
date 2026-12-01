package com.example.gamechaos.telas

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.componentes.BotaoPersonalizado
import com.example.gamechaos.componentes.FundoGamerCanvas
import com.example.gamechaos.componentes.IlustracaoControleGamer
import com.example.gamechaos.componentes.IlustracaoDadoIsometrico
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.GradienteCaos
import com.example.gamechaos.tema.GradienteRosaAmarelo
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun TelaSplash(
    onNavegarInicio: () -> Unit
) {
    val escalaAnimada = remember { Animatable(0.5f) }

    LaunchedEffect(Unit) {
        escalaAnimada.animateTo(
            targetValue = 1.0f,
            animationSpec = tween(durationMillis = 800)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoEscuro),
        contentAlignment = Alignment.Center
    ) {
        // Arte de fundo com grade e luzes neon
        FundoGamerCanvas()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .scale(escalaAnimada.value)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(GradienteCaos)),
                contentAlignment = Alignment.Center
            ) {
                IlustracaoDadoIsometrico(tamanho = 72.dp)
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "GAME CHAOS",
                color = TextoBranco,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Transforme suas partidas em desafios imprevisíveis!",
                color = TextoSecundario,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(24.dp))

            IlustracaoControleGamer(tamanho = 54.dp)

            Spacer(modifier = Modifier.height(40.dp))

            BotaoPersonalizado(
                texto = "COMEÇAR O CAOS",
                gradienteCores = GradienteRosaAmarelo,
                onClick = onNavegarInicio
            )
        }
    }
}
