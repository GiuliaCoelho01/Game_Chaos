package com.example.gamechaos.componentes

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoElevado
import com.example.gamechaos.tema.GradienteCaos
import com.example.gamechaos.tema.TextoBranco

@Composable
fun AnimacaoSorteio(
    sorteando: Boolean,
    textoAtual: String,
    iconeVector: ImageVector? = null,
    onFinalizado: () -> Unit,
    modifier: Modifier = Modifier
) {
    val escada = remember { Animatable(1.0f) }

    LaunchedEffect(sorteando) {
        if (sorteando) {
            escada.animateTo(
                targetValue = 1.15f,
                animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
            )
            escada.animateTo(
                targetValue = 1.0f,
                animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
            )
            onFinalizado()
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(260.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.radialGradient(GradienteCaos))
            .border(3.dp, AmareloOuro.copy(alpha = 0.8f), RoundedCornerShape(24.dp))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .scale(escada.value)
                    .clip(CircleShape)
                    .background(FundoElevado),
                contentAlignment = Alignment.Center
            ) {
                if (sorteando || iconeVector == null) {
                    IlustracaoDadoIsometrico(tamanho = 56.dp)
                } else {
                    Icon(
                        imageVector = iconeVector,
                        contentDescription = "Sorteio",
                        tint = AmareloOuro,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = if (sorteando) "ROLETANDO O CAOS..." else "SORTEIO CONCLUÍDO!",
                color = AmareloOuro,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = textoAtual,
                color = TextoBranco,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}
