package com.example.gamechaos.tema

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EsquemaCoresEscuro = darkColorScheme(
    primary = RoxoGame,
    onPrimary = TextoBranco,
    secondary = AzulEletrico,
    onSecondary = TextoBranco,
    tertiary = RosaCaos,
    onTertiary = TextoBranco,
    background = FundoEscuro,
    onBackground = TextoBranco,
    surface = FundoCartao,
    onSurface = TextoBranco,
    surfaceVariant = FundoElevado,
    onSurfaceVariant = TextoSecundario,
    error = VermelhoErro,
    onError = TextoBranco
)

@Composable
fun TemaAplicativo(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EsquemaCoresEscuro,
        typography = TipografiaGameChaos,
        content = content
    )
}
