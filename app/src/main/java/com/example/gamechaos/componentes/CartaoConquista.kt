package com.example.gamechaos.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.modelos.Conquista
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoElevado
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario
import com.example.gamechaos.tema.VerdeSucesso

@Composable
fun CartaoConquista(
    conquista: Conquista,
    modifier: Modifier = Modifier
) {
    val estaDesbloqueada = conquista.desbloqueada

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (estaDesbloqueada) FundoElevado else FundoCartao)
            .border(
                width = 1.dp,
                color = if (estaDesbloqueada) AmareloOuro else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (estaDesbloqueada) AmareloOuro.copy(alpha = 0.2f) else Color.DarkGray.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (estaDesbloqueada) IconesUtils.obterIconeConquista(conquista.iconeKey) else Icons.Rounded.Lock,
                    contentDescription = conquista.titulo,
                    tint = if (estaDesbloqueada) AmareloOuro else TextoSecundario,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = conquista.titulo,
                        color = if (estaDesbloqueada) TextoBranco else TextoSecundario,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    if (estaDesbloqueada) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Concluída",
                            tint = VerdeSucesso,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = conquista.descricao,
                    color = TextoSecundario,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Progresso: ${conquista.progressoAtual} / ${conquista.progressoMaximo}",
                    color = if (estaDesbloqueada) AmareloOuro else TextoSecundario,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
