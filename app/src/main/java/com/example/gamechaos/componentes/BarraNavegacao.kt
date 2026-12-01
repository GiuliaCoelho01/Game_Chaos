package com.example.gamechaos.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoCartao
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.TextoBranco
import com.example.gamechaos.tema.TextoSecundario

enum class ItemNavegacao(
    val rota: String,
    val titulo: String,
    val icone: ImageVector
) {
    INICIO("inicio", "Início", Icons.Default.Home),
    CATALOGO("catalogo", "Catálogo", Icons.Default.SportsEsports),
    RANKING("ranking", "Ranking", Icons.Default.Leaderboard),
    CONQUISTAS("conquistas", "Conquistas", Icons.Default.EmojiEvents),
    PERFIL("perfil", "Perfil", Icons.Default.Person)
}

@Composable
fun BarraNavegacao(
    rotaAtual: String,
    onNavegar: (String) -> Unit
) {
    NavigationBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = FundoCartao,
        contentColor = TextoBranco
    ) {
        ItemNavegacao.entries.forEach { item ->
            val selecionado = rotaAtual == item.rota
            NavigationBarItem(
                selected = selecionado,
                onClick = { onNavegar(item.rota) },
                icon = {
                    Icon(
                        imageVector = item.icone,
                        contentDescription = item.titulo
                    )
                },
                label = {
                    Text(
                        text = item.titulo,
                        color = if (selecionado) RoxoGame else TextoSecundario
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RoxoGame,
                    unselectedIconColor = TextoSecundario,
                    indicatorColor = RoxoGame.copy(alpha = 0.2f)
                )
            )
        }
    }
}
