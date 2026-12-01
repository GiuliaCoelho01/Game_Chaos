package com.example.gamechaos.componentes

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.gamechaos.tema.AmareloOuro
import com.example.gamechaos.tema.AzulEletrico
import com.example.gamechaos.tema.FundoEscuro
import com.example.gamechaos.tema.RosaCaos
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.VerdeSucesso

data class EstrelaPixel(val xRatio: Float, val yRatio: Float, val tamanhoPixels: Float, val cor: Color)
data class BlocoPixel(val xRatio: Float, val ySpeed: Float, val tamanho: Float, val cor: Color)

@Composable
fun FundoPixelArtAnimado(
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "pixel_art_loop")

    // 1. Deslocamento contínuo da esteira de pixels
    val offsetGrade by transition.animateFloat(
        initialValue = 0f,
        targetValue = 40f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "offset_grade"
    )

    // 2. Deslocamento vertical dos blocos flutuantes estilo sandbox
    val offsetBlocos by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "offset_blocos"
    )

    // 3. Pulso/cintilação suave das estrelas pixeladas
    val opacidadeCintilante by transition.animateFloat(
        initialValue = 0.2f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cintilacao"
    )

    val estrelas = remember {
        listOf(
            EstrelaPixel(0.1f, 0.12f, 6f, AzulEletrico),
            EstrelaPixel(0.25f, 0.35f, 8f, AmareloOuro),
            EstrelaPixel(0.42f, 0.08f, 5f, RosaCaos),
            EstrelaPixel(0.65f, 0.22f, 7f, RoxoGame),
            EstrelaPixel(0.85f, 0.15f, 6f, VerdeSucesso),
            EstrelaPixel(0.15f, 0.65f, 8f, RosaCaos),
            EstrelaPixel(0.38f, 0.82f, 6f, AzulEletrico),
            EstrelaPixel(0.72f, 0.7f, 7f, AmareloOuro),
            EstrelaPixel(0.88f, 0.88f, 5f, VerdeSucesso)
        )
    }

    val blocosSandbox = remember {
        listOf(
            BlocoPixel(0.18f, 1.0f, 16f, VerdeSucesso),
            BlocoPixel(0.35f, 1.2f, 20f, RoxoGame),
            BlocoPixel(0.58f, 0.9f, 14f, AzulEletrico),
            BlocoPixel(0.78f, 1.1f, 18f, RosaCaos),
            BlocoPixel(0.92f, 0.8f, 12f, AmareloOuro)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Preenchimento de Fundo Escuro Oficial
        drawRect(color = FundoEscuro)

        // Luzes radiais de fundo em opacidade suave
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(RoxoGame.copy(alpha = 0.18f), Color.Transparent),
                center = Offset(w * 0.2f, h * 0.2f),
                radius = w * 0.6f
            )
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(RosaCaos.copy(alpha = 0.14f), Color.Transparent),
                center = Offset(w * 0.8f, h * 0.7f),
                radius = w * 0.6f
            )
        )

        // 1. Grade Retrô de Pixels em Movimento
        val pixelSize = 40f
        var x = 0f
        while (x < w) {
            drawLine(
                color = RoxoGame.copy(alpha = 0.035f),
                start = Offset(x, 0f),
                end = Offset(x, h),
                strokeWidth = 1.5f
            )
            x += pixelSize
        }

        var y = -pixelSize + (offsetGrade % pixelSize)
        while (y < h + pixelSize) {
            drawLine(
                color = AzulEletrico.copy(alpha = 0.035f),
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = 1.5f
            )
            y += pixelSize
        }

        // 2. Estrelas Pixeladas Cintilantes
        estrelas.forEach { e ->
            val px = e.xRatio * w
            val py = e.yRatio * h
            val tam = e.tamanhoPixels
            drawRect(
                color = e.cor.copy(alpha = opacidadeCintilante * 0.6f),
                topLeft = Offset(px, py),
                size = Size(tam, tam)
            )
            // Brilho da estrela pixelada
            drawRect(
                color = Color.White.copy(alpha = opacidadeCintilante * 0.8f),
                topLeft = Offset(px + tam * 0.25f, py + tam * 0.25f),
                size = Size(tam * 0.5f, tam * 0.5f)
            )
        }

        // 3. Blocos Flutuantes Estilo Sandbox/Pixel Art em Subida
        blocosSandbox.forEach { b ->
            val bx = b.xRatio * w
            val progressY = (1f - ((offsetBlocos * b.ySpeed) % 1f))
            val by = progressY * (h + 100f) - 50f
            val bSize = b.tamanho

            // Bloco Pixel Topo
            drawRect(
                color = b.cor.copy(alpha = 0.12f),
                topLeft = Offset(bx, by),
                size = Size(bSize, bSize)
            )
            // Contorno do Bloco
            drawRect(
                color = b.cor.copy(alpha = 0.22f),
                topLeft = Offset(bx, by),
                size = Size(bSize, bSize),
                style = Stroke(width = 2f)
            )
            // Pixel interno de destaque
            drawRect(
                color = Color.White.copy(alpha = 0.18f),
                topLeft = Offset(bx + 2f, by + 2f),
                size = Size(bSize * 0.35f, bSize * 0.35f)
            )
        }

        // 4. Silhueta de Controle Pixel Art 8-bit (Baixa Opacidade)
        desenharControlePixelArt(
            drawScope = this,
            centerX = w * 0.85f,
            centerY = h * 0.22f,
            pixelScale = 4f,
            cor = RoxoGame.copy(alpha = 0.08f)
        )

        // 5. Silhueta de Dado Pixel Art 8-bit (Baixa Opacidade)
        desenharDadoPixelArt(
            drawScope = this,
            centerX = w * 0.15f,
            centerY = h * 0.78f,
            pixelScale = 4.5f,
            cor = RosaCaos.copy(alpha = 0.08f)
        )
    }
}

// Auxiliar para desenhar Controle em Pixel Art Matrix 8-bit
private fun desenharControlePixelArt(
    drawScope: androidx.compose.ui.graphics.drawscope.DrawScope,
    centerX: Float,
    centerY: Float,
    pixelScale: Float,
    cor: Color
) {
    // Matriz 8-bit 12x8 do controle
    val pixelMap = listOf(
        "  11111111  ",
        " 1111111111 ",
        "111111111111",
        "11 11  11  1",
        "11111  11111",
        "111111111111",
        " 11      11 ",
        "  1      1  "
    )

    val rows = pixelMap.size
    val cols = pixelMap[0].length
    val startX = centerX - (cols * pixelScale) / 2f
    val startY = centerY - (rows * pixelScale) / 2f

    for (r in 0 until rows) {
        for (c in 0 until cols) {
            if (pixelMap[r][c] == '1') {
                drawScope.drawRect(
                    color = cor,
                    topLeft = Offset(startX + c * pixelScale, startY + r * pixelScale),
                    size = Size(pixelScale, pixelScale)
                )
            }
        }
    }
}

// Auxiliar para desenhar Dado em Pixel Art Matrix 8-bit
private fun desenharDadoPixelArt(
    drawScope: androidx.compose.ui.graphics.drawscope.DrawScope,
    centerX: Float,
    centerY: Float,
    pixelScale: Float,
    cor: Color
) {
    val pixelMap = listOf(
        "1111111111",
        "1  1    11",
        "1   1  1 1",
        "11111111 1",
        "1  1   1 1",
        "1 1  1 1 1",
        "11111111 1",
        "1  1   1 1",
        "1 1  1 1 1",
        "1111111111"
    )

    val rows = pixelMap.size
    val cols = pixelMap[0].length
    val startX = centerX - (cols * pixelScale) / 2f
    val startY = centerY - (rows * pixelScale) / 2f

    for (r in 0 until rows) {
        for (c in 0 until cols) {
            if (pixelMap[r][c] == '1') {
                drawScope.drawRect(
                    color = cor,
                    topLeft = Offset(startX + c * pixelScale, startY + r * pixelScale),
                    size = Size(pixelScale, pixelScale)
                )
            }
        }
    }
}

@Composable
fun FundoGamerCanvas(
    modifier: Modifier = Modifier
) {
    FundoPixelArtAnimado(modifier = modifier)
}

@Composable
fun FundoCartaoJogoArtistico(
    jogoId: String,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        when (jogoId.lowercase()) {
            "minecraft" -> {
                var bx = w * 0.5f
                while (bx < w) {
                    var by = 0f
                    while (by < h) {
                        drawRect(
                            color = VerdeSucesso.copy(alpha = 0.08f),
                            topLeft = Offset(bx, by),
                            size = Size(18f, 18f),
                            style = Stroke(width = 1f)
                        )
                        by += 22f
                    }
                    bx += 22f
                }
            }
            "easportsfc" -> {
                drawCircle(
                    color = AzulEletrico.copy(alpha = 0.14f),
                    center = Offset(w * 0.85f, h * 0.5f),
                    radius = h * 0.42f,
                    style = Stroke(width = 2f)
                )
                drawLine(
                    color = AzulEletrico.copy(alpha = 0.12f),
                    start = Offset(w * 0.85f, 0f),
                    end = Offset(w * 0.85f, h),
                    strokeWidth = 2f
                )
            }
            "amongus" -> {
                drawCircle(color = Color.White.copy(alpha = 0.22f), center = Offset(w * 0.7f, h * 0.2f), radius = 3.5f)
                drawCircle(color = Color.White.copy(alpha = 0.22f), center = Offset(w * 0.85f, h * 0.35f), radius = 2.5f)
                drawCircle(color = Color.White.copy(alpha = 0.22f), center = Offset(w * 0.78f, h * 0.75f), radius = 4f)
                drawCircle(color = Color.White.copy(alpha = 0.22f), center = Offset(w * 0.92f, h * 0.82f), radius = 3f)
            }
            "thesims4" -> {
                val plumbob = Path().apply {
                    moveTo(w * 0.82f, h * 0.1f)
                    lineTo(w * 0.92f, h * 0.5f)
                    lineTo(w * 0.82f, h * 0.9f)
                    lineTo(w * 0.72f, h * 0.5f)
                    close()
                }
                drawPath(path = plumbob, color = VerdeSucesso.copy(alpha = 0.12f))
            }
            "roblox" -> {
                var rx = w * 0.6f
                while (rx < w) {
                    var ry = 10f
                    while (ry < h) {
                        drawCircle(color = RosaCaos.copy(alpha = 0.1f), center = Offset(rx, ry), radius = 5f)
                        ry += 24f
                    }
                    rx += 24f
                }
            }
            "fortnite" -> {
                drawCircle(
                    color = RoxoGame.copy(alpha = 0.15f),
                    center = Offset(w * 0.85f, h * 0.5f),
                    radius = 42f,
                    style = Stroke(width = 2f)
                )
                drawCircle(
                    color = RosaCaos.copy(alpha = 0.12f),
                    center = Offset(w * 0.85f, h * 0.5f),
                    radius = 24f,
                    style = Stroke(width = 1.5f)
                )
            }
            "valorant", "cs2" -> {
                drawCircle(
                    color = RosaCaos.copy(alpha = 0.15f),
                    center = Offset(w * 0.82f, h * 0.5f),
                    radius = 38f,
                    style = Stroke(width = 2f)
                )
                drawLine(
                    color = RosaCaos.copy(alpha = 0.15f),
                    start = Offset(w * 0.82f - 50f, h * 0.5f),
                    end = Offset(w * 0.82f + 50f, h * 0.5f),
                    strokeWidth = 2f
                )
                drawLine(
                    color = RosaCaos.copy(alpha = 0.15f),
                    start = Offset(w * 0.82f, h * 0.5f - 50f),
                    end = Offset(w * 0.82f, h * 0.5f + 50f),
                    strokeWidth = 2f
                )
            }
            "freefire" -> {
                val flamePath = Path().apply {
                    moveTo(w * 0.82f, h * 0.9f)
                    quadraticTo(w * 0.72f, h * 0.6f, w * 0.82f, h * 0.1f)
                    quadraticTo(w * 0.92f, h * 0.6f, w * 0.82f, h * 0.9f)
                }
                drawPath(path = flamePath, color = AmareloOuro.copy(alpha = 0.12f))
            }
            "gtav" -> {
                val skyline = Path().apply {
                    moveTo(w * 0.55f, h)
                    lineTo(w * 0.55f, h * 0.6f)
                    lineTo(w * 0.65f, h * 0.6f)
                    lineTo(w * 0.65f, h * 0.3f)
                    lineTo(w * 0.75f, h * 0.3f)
                    lineTo(w * 0.75f, h * 0.5f)
                    lineTo(w * 0.88f, h * 0.5f)
                    lineTo(w * 0.88f, h * 0.2f)
                    lineTo(w, h * 0.2f)
                    lineTo(w, h)
                    close()
                }
                drawPath(path = skyline, color = VerdeSucesso.copy(alpha = 0.08f))
            }
            "stardewvalley" -> {
                val leafPath = Path().apply {
                    moveTo(w * 0.7f, h)
                    quadraticTo(w * 0.85f, h * 0.3f, w, h * 0.2f)
                    quadraticTo(w * 0.9f, h * 0.7f, w * 0.7f, h)
                }
                drawPath(path = leafPath, color = VerdeSucesso.copy(alpha = 0.12f))
            }
            "terraria" -> {
                var y = 0f
                while (y < h) {
                    drawLine(
                        color = RoxoGame.copy(alpha = 0.1f),
                        start = Offset(w * 0.65f, y),
                        end = Offset(w, y + 10f),
                        strokeWidth = 2f
                    )
                    y += 16f
                }
            }
            "brawlstars", "fallguys" -> {
                val crownPath = Path().apply {
                    moveTo(w * 0.75f, h * 0.75f)
                    lineTo(w * 0.7f, h * 0.25f)
                    lineTo(w * 0.82f, h * 0.5f)
                    lineTo(w * 0.88f, h * 0.2f)
                    lineTo(w * 0.94f, h * 0.5f)
                    lineTo(w, h * 0.25f)
                    lineTo(w * 0.95f, h * 0.75f)
                    close()
                }
                drawPath(path = crownPath, color = AmareloOuro.copy(alpha = 0.12f))
            }
            "rocketleague", "mariokart" -> {
                val step = 16f
                var cx = w * 0.65f
                while (cx < w) {
                    var cy = 0f
                    while (cy < h) {
                        drawRect(
                            color = AmareloOuro.copy(alpha = 0.09f),
                            topLeft = Offset(cx, cy),
                            size = Size(step, step)
                        )
                        cy += step * 2
                    }
                    cx += step * 2
                }
            }
            "overcooked" -> {
                drawCircle(
                    color = AmareloOuro.copy(alpha = 0.12f),
                    center = Offset(w * 0.82f, h * 0.5f),
                    radius = 35f,
                    style = Stroke(width = 3f)
                )
            }
            "lol" -> {
                drawLine(
                    color = AzulEletrico.copy(alpha = 0.12f),
                    start = Offset(w * 0.6f, 0f),
                    end = Offset(w, h),
                    strokeWidth = 3f
                )
                drawLine(
                    color = AzulEletrico.copy(alpha = 0.12f),
                    start = Offset(w * 0.75f, 0f),
                    end = Offset(w, h * 0.6f),
                    strokeWidth = 2f
                )
            }
            "pummelparty" -> {
                drawRect(
                    color = RoxoGame.copy(alpha = 0.12f),
                    topLeft = Offset(w * 0.75f, h * 0.25f),
                    size = Size(40f, 40f),
                    style = Stroke(width = 2f)
                )
            }
            "humanfallflat" -> {
                drawCircle(
                    color = VerdeSucesso.copy(alpha = 0.12f),
                    center = Offset(w * 0.82f, h * 0.5f),
                    radius = 32f,
                    style = Stroke(width = 2f)
                )
            }
            else -> {
                drawCircle(
                    color = RoxoGame.copy(alpha = 0.12f),
                    center = Offset(w * 0.85f, h * 0.5f),
                    radius = 45f,
                    style = Stroke(width = 2f)
                )
            }
        }
    }
}

@Composable
fun IlustracaoDadoIsometrico(
    modifier: Modifier = Modifier,
    tamanho: Dp = 80.dp
) {
    Canvas(modifier = modifier.size(tamanho)) {
        val s = size.width
        val cx = s / 2f
        val cy = s / 2f
        val r = s * 0.4f

        val topPath = Path().apply {
            moveTo(cx, cy - r)
            lineTo(cx + r * 0.866f, cy - r * 0.5f)
            lineTo(cx, cy)
            lineTo(cx - r * 0.866f, cy - r * 0.5f)
            close()
        }
        drawPath(path = topPath, color = RosaCaos)

        val leftPath = Path().apply {
            moveTo(cx - r * 0.866f, cy - r * 0.5f)
            lineTo(cx, cy)
            lineTo(cx, cy + r)
            lineTo(cx - r * 0.866f, cy + r * 0.5f)
            close()
        }
        drawPath(path = leftPath, color = RoxoGame)

        val rightPath = Path().apply {
            moveTo(cx, cy)
            lineTo(cx + r * 0.866f, cy - r * 0.5f)
            lineTo(cx + r * 0.866f, cy + r * 0.5f)
            lineTo(cx, cy + r)
            close()
        }
        drawPath(path = rightPath, color = AzulEletrico)

        drawCircle(color = Color.White, center = Offset(cx, cy - r * 0.5f), radius = s * 0.04f)
        drawCircle(color = Color.White, center = Offset(cx - r * 0.43f, cy + r * 0.25f), radius = s * 0.04f)
        drawCircle(color = Color.White, center = Offset(cx + r * 0.43f, cy + r * 0.25f), radius = s * 0.04f)
    }
}

@Composable
fun IlustracaoControleGamer(
    modifier: Modifier = Modifier,
    tamanho: Dp = 60.dp
) {
    Canvas(modifier = modifier.size(tamanho)) {
        val w = size.width
        val h = size.height

        val bodyPath = Path().apply {
            moveTo(w * 0.2f, h * 0.3f)
            quadraticTo(w * 0.5f, h * 0.2f, w * 0.8f, h * 0.3f)
            quadraticTo(w * 0.95f, h * 0.5f, w * 0.85f, h * 0.8f)
            quadraticTo(w * 0.7f, h * 0.9f, w * 0.6f, h * 0.65f)
            quadraticTo(w * 0.5f, h * 0.6f, w * 0.4f, h * 0.65f)
            quadraticTo(w * 0.3f, h * 0.9f, w * 0.15f, h * 0.8f)
            quadraticTo(w * 0.05f, h * 0.5f, w * 0.2f, h * 0.3f)
        }

        drawPath(
            path = bodyPath,
            brush = Brush.linearGradient(listOf(RoxoGame, AzulEletrico))
        )

        val dpX = w * 0.28f
        val dpY = h * 0.48f
        drawRect(color = Color.White, topLeft = Offset(dpX - 8f, dpY - 3f), size = Size(16f, 6f))
        drawRect(color = Color.White, topLeft = Offset(dpX - 3f, dpY - 8f), size = Size(6f, 16f))

        val abX = w * 0.72f
        val abY = h * 0.48f
        drawCircle(color = RosaCaos, center = Offset(abX + 7f, abY), radius = 3.5f)
        drawCircle(color = AmareloOuro, center = Offset(abX - 7f, abY), radius = 3.5f)
        drawCircle(color = AzulEletrico, center = Offset(abX, abY - 7f), radius = 3.5f)
        drawCircle(color = Color(0xFF45D483), center = Offset(abX, abY + 7f), radius = 3.5f)
    }
}
