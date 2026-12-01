package com.example.gamechaos.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamechaos.modelos.Jogo
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.FundoElevado
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

@Composable
fun CartaoJogo(
    jogo: Jogo,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selecionado: Boolean = false
) {
    val bordaCor = if (selecionado) RoxoGame else Color.Transparent

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(if (selecionado) FundoElevado else FundoCartao)
            .border(2.dp, bordaCor, RoundedCornerShape(18.dp))
            .clickable { onClick() }
    ) {
        FundoCartaoJogoArtistico(jogoId = jogo.id)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            // Emblema / Logo Vetorial Dedicado do Jogo
            LogoJogoVector(
                jogoId = jogo.id,
                corTemaHex = jogo.corTemaHex,
                tamanho = 58.dp
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = jogo.nome,
                    color = TextoBranco,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = jogo.categoria,
                    color = AzulEletrico,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = jogo.descricao,
                    color = TextoSecundario,
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
