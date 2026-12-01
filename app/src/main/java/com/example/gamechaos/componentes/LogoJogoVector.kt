package com.example.gamechaos.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.gamechaos.tema.RosaCaos
import com.example.gamechaos.tema.RoxoGame
import com.example.gamechaos.tema.VerdeSucesso

@Composable
fun LogoJogoVector(
    jogoId: String,
    corTemaHex: String = "#7047EB",
    modifier: Modifier = Modifier,
    tamanho: Dp = 56.dp
) {
    val corTema = try {
        Color(android.graphics.Color.parseColor(corTemaHex))
    } catch (e: Exception) {
        RoxoGame
    }

    Box(
        modifier = modifier
            .size(tamanho)
            .clip(RoundedCornerShape(16.dp))
            .background(corTema.copy(alpha = 0.2f))
            .border(2.dp, corTema.copy(alpha = 0.8f), RoundedCornerShape(16.dp))
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(tamanho - 16.dp)) {
            val w = size.width
            val h = size.height

            when (jogoId.lowercase()) {
                "minecraft" -> {
                    // Bloco Isométrico de Grama / Minério
                    val cx = w / 2f
                    val cy = h / 2f
                    val r = w * 0.42f

                    // Topo (Grama)
                    val topP = Path().apply {
                        moveTo(cx, cy - r)
                        lineTo(cx + r * 0.866f, cy - r * 0.5f)
                        lineTo(cx, cy)
                        lineTo(cx - r * 0.866f, cy - r * 0.5f)
                        close()
                    }
                    drawPath(path = topP, color = VerdeSucesso)

                    // Lado Esquerdo (Terra)
                    val leftP = Path().apply {
                        moveTo(cx - r * 0.866f, cy - r * 0.5f)
                        lineTo(cx, cy)
                        lineTo(cx, cy + r)
                        lineTo(cx - r * 0.866f, cy + r * 0.5f)
                        close()
                    }
                    drawPath(path = leftP, color = Color(0xFF8B5A2B))

                    // Lado Direito (Terra)
                    val rightP = Path().apply {
                        moveTo(cx, cy)
                        lineTo(cx + r * 0.866f, cy - r * 0.5f)
                        lineTo(cx + r * 0.866f, cy + r * 0.5f)
                        lineTo(cx, cy + r)
                        close()
                    }
                    drawPath(path = rightP, color = Color(0xFF654321))
                }

                "easportsfc" -> {
                    // Escudo Esportivo + Bola de Futebol
                    val shieldP = Path().apply {
                        moveTo(w * 0.2f, h * 0.1f)
                        lineTo(w * 0.8f, h * 0.1f)
                        lineTo(w * 0.8f, h * 0.5f)
                        quadraticTo(w * 0.8f, h * 0.9f, w * 0.5f, h * 0.98f)
                        quadraticTo(w * 0.2f, h * 0.9f, w * 0.2f, h * 0.5f)
                        close()
                    }
                    drawPath(path = shieldP, color = AzulEletrico)

                    // Desenho da Bola de Futebol no Centro
                    drawCircle(color = Color.White, center = Offset(w * 0.5f, h * 0.48f), radius = w * 0.25f)
                    val pentagonP = Path().apply {
                        val cx = w * 0.5f
                        val cy = h * 0.48f
                        val pr = w * 0.11f
                        moveTo(cx, cy - pr)
                        lineTo(cx + pr * 0.95f, cy - pr * 0.31f)
                        lineTo(cx + pr * 0.59f, cy + pr * 0.81f)
                        lineTo(cx - pr * 0.59f, cy + pr * 0.81f)
                        lineTo(cx - pr * 0.95f, cy - pr * 0.31f)
                        close()
                    }
                    drawPath(path = pentagonP, color = Color(0xFF17172B))
                }

                "amongus" -> {
                    // Corpo Tripulante + Visor Azul
                    val bodyP = Path().apply {
                        moveTo(w * 0.35f, h * 0.25f)
                        quadraticTo(w * 0.5f, h * 0.1f, w * 0.65f, h * 0.25f)
                        lineTo(w * 0.65f, h * 0.8f)
                        lineTo(w * 0.55f, h * 0.8f)
                        lineTo(w * 0.55f, h * 0.9f)
                        lineTo(w * 0.45f, h * 0.9f)
                        lineTo(w * 0.45f, h * 0.8f)
                        lineTo(w * 0.35f, h * 0.8f)
                        close()
                    }
                    drawPath(path = bodyP, color = RosaCaos)

                    // Visor
                    val visorP = Path().apply {
                        moveTo(w * 0.45f, h * 0.3f)
                        quadraticTo(w * 0.75f, h * 0.3f, w * 0.75f, h * 0.45f)
                        quadraticTo(w * 0.75f, h * 0.6f, w * 0.45f, h * 0.6f)
                        quadraticTo(w * 0.4f, h * 0.45f, w * 0.45f, h * 0.3f)
                        close()
                    }
                    drawPath(path = visorP, color = Color(0xFF80D8FF))
                }

                "thesims4" -> {
                    // Plumbob (Cristal Diamante Verde)
                    val plumbobTop = Path().apply {
                        moveTo(w * 0.5f, h * 0.05f)
                        lineTo(w * 0.82f, h * 0.5f)
                        lineTo(w * 0.5f, h * 0.5f)
                        close()
                    }
                    drawPath(path = plumbobTop, color = Color(0xFF69F0AE))

                    val plumbobLeft = Path().apply {
                        moveTo(w * 0.5f, h * 0.05f)
                        lineTo(w * 0.18f, h * 0.5f)
                        lineTo(w * 0.5f, h * 0.5f)
                        close()
                    }
                    drawPath(path = plumbobLeft, color = VerdeSucesso)

                    val plumbobBottom = Path().apply {
                        moveTo(w * 0.5f, h * 0.5f)
                        lineTo(w * 0.82f, h * 0.5f)
                        lineTo(w * 0.5f, h * 0.95f)
                        close()
                    }
                    drawPath(path = plumbobBottom, color = Color(0xFF00C853))

                    val plumbobBottomLeft = Path().apply {
                        moveTo(w * 0.5f, h * 0.5f)
                        lineTo(w * 0.18f, h * 0.5f)
                        lineTo(w * 0.5f, h * 0.95f)
                        close()
                    }
                    drawPath(path = plumbobBottomLeft, color = Color(0xFF00E676))
                }

                "roblox" -> {
                    // Quadrado inclinado estilizado
                    val rx = w * 0.15f
                    val ry = h * 0.15f
                    val rw = w * 0.7f
                    val rh = h * 0.7f

                    val roPath = Path().apply {
                        moveTo(rx + rw * 0.2f, ry)
                        lineTo(rx + rw, ry + rh * 0.2f)
                        lineTo(rx + rw * 0.8f, ry + rh)
                        lineTo(rx, ry + rh * 0.8f)
                        close()
                    }
                    drawPath(path = roPath, color = Color(0xFFFF5252))

                    // Buraco central do logo Roblox
                    val innerP = Path().apply {
                        moveTo(rx + rw * 0.45f, ry + rh * 0.35f)
                        lineTo(rx + rw * 0.65f, ry + rh * 0.42f)
                        lineTo(rx + rw * 0.55f, ry + rh * 0.65f)
                        lineTo(rx + rw * 0.35f, ry + rh * 0.58f)
                        close()
                    }
                    drawPath(path = innerP, color = Color(0xFF17172B))
                }

                "fortnite" -> {
                    // Emblema de Batalha 'F' / Escudo
                    val fP = Path().apply {
                        moveTo(w * 0.25f, h * 0.15f)
                        lineTo(w * 0.85f, h * 0.15f)
                        lineTo(w * 0.85f, h * 0.38f)
                        lineTo(w * 0.52f, h * 0.38f)
                        lineTo(w * 0.52f, h * 0.52f)
                        lineTo(w * 0.78f, h * 0.52f)
                        lineTo(w * 0.78f, h * 0.72f)
                        lineTo(w * 0.52f, h * 0.72f)
                        lineTo(w * 0.52f, h * 0.92f)
                        lineTo(w * 0.25f, h * 0.92f)
                        close()
                    }
                    drawPath(path = fP, color = RoxoGame)
                }

                "valorant" -> {
                    // Logo oficial V estilizado
                    val vLeft = Path().apply {
                        moveTo(w * 0.1f, h * 0.15f)
                        lineTo(w * 0.48f, h * 0.85f)
                        lineTo(w * 0.68f, h * 0.85f)
                        lineTo(w * 0.3f, h * 0.15f)
                        close()
                    }
                    drawPath(path = vLeft, color = RosaCaos)

                    val vRight = Path().apply {
                        moveTo(w * 0.62f, h * 0.15f)
                        lineTo(w * 0.9f, h * 0.15f)
                        lineTo(w * 0.75f, h * 0.45f)
                        lineTo(w * 0.48f, h * 0.45f)
                        close()
                    }
                    drawPath(path = vRight, color = Color.White)
                }

                "freefire" -> {
                    // Chama de Fogo / Emblema de Queda
                    val flameP = Path().apply {
                        moveTo(w * 0.5f, h * 0.05f)
                        quadraticTo(w * 0.85f, h * 0.35f, w * 0.75f, h * 0.65f)
                        quadraticTo(w * 0.95f, h * 0.8f, w * 0.5f, h * 0.95f)
                        quadraticTo(w * 0.05f, h * 0.8f, w * 0.25f, h * 0.65f)
                        quadraticTo(w * 0.15f, h * 0.35f, w * 0.5f, h * 0.05f)
                    }
                    drawPath(path = flameP, brush = Brush.verticalGradient(listOf(AmareloOuro, RosaCaos)))
                }

                "gtav" -> {
                    // Escudo Urbano com 'V' Numeral Romano
                    val vP = Path().apply {
                        moveTo(w * 0.2f, h * 0.15f)
                        lineTo(w * 0.5f, h * 0.85f)
                        lineTo(w * 0.8f, h * 0.15f)
                        lineTo(w * 0.62f, h * 0.15f)
                        lineTo(w * 0.5f, h * 0.55f)
                        lineTo(w * 0.38f, h * 0.15f)
                        close()
                    }
                    drawPath(path = vP, color = VerdeSucesso)
                }

                "stardewvalley" -> {
                    // Fruta Dourada / Broto de Fazenda
                    val fruitP = Path().apply {
                        moveTo(w * 0.5f, h * 0.15f)
                        quadraticTo(w * 0.85f, h * 0.3f, w * 0.8f, h * 0.7f)
                        quadraticTo(w * 0.5f, h * 0.95f, w * 0.2f, h * 0.7f)
                        quadraticTo(w * 0.15f, h * 0.3f, w * 0.5f, h * 0.15f)
                    }
                    drawPath(path = fruitP, color = AmareloOuro)

                    // Folha no topo
                    val leafP = Path().apply {
                        moveTo(w * 0.5f, h * 0.2f)
                        quadraticTo(w * 0.7f, h * 0.02f, w * 0.8f, h * 0.1f)
                        quadraticTo(w * 0.6f, h * 0.25f, w * 0.5f, h * 0.2f)
                    }
                    drawPath(path = leafP, color = VerdeSucesso)
                }

                "terraria" -> {
                    // Bloco de Solo + Arvore
                    drawRect(color = Color(0xFF8B5A2B), topLeft = Offset(w * 0.1f, h * 0.55f), size = Size(w * 0.8f, h * 0.35f))
                    drawRect(color = VerdeSucesso, topLeft = Offset(w * 0.1f, h * 0.55f), size = Size(w * 0.8f, h * 0.1f))

                    // Árvore 8-bit
                    drawRect(color = Color(0xFF654321), topLeft = Offset(w * 0.42f, h * 0.25f), size = Size(w * 0.16f, h * 0.3f))
                    drawCircle(color = VerdeSucesso, center = Offset(w * 0.5f, h * 0.22f), radius = w * 0.22f)
                }

                "brawlstars" -> {
                    // Estrela de Arena Dourada
                    val starP = Path().apply {
                        val cx = w * 0.5f
                        val cy = h * 0.5f
                        val outerR = w * 0.45f
                        val innerR = w * 0.2f
                        for (i in 0..9) {
                            val r = if (i % 2 == 0) outerR else innerR
                            val angle = Math.toRadians((i * 36 - 90).toDouble())
                            val x = (cx + r * Math.cos(angle)).toFloat()
                            val y = (cy + r * Math.sin(angle)).toFloat()
                            if (i == 0) moveTo(x, y) else lineTo(x, y)
                        }
                        close()
                    }
                    drawPath(path = starP, color = AmareloOuro)
                }

                "rocketleague" -> {
                    // Carro com Rastro de Turbo
                    val carP = Path().apply {
                        moveTo(w * 0.15f, h * 0.65f)
                        lineTo(w * 0.35f, h * 0.35f)
                        lineTo(w * 0.75f, h * 0.35f)
                        lineTo(w * 0.9f, h * 0.65f)
                        close()
                    }
                    drawPath(path = carP, color = AzulEletrico)
                    drawCircle(color = Color.White, center = Offset(w * 0.32f, h * 0.68f), radius = w * 0.1f)
                    drawCircle(color = Color.White, center = Offset(w * 0.73f, h * 0.68f), radius = w * 0.1f)
                    // Fogo turbo
                    drawRect(color = RosaCaos, topLeft = Offset(0f, h * 0.45f), size = Size(w * 0.15f, h * 0.15f))
                }

                "fallguys", "pummelparty" -> {
                    // Coroa Estilizada Dourada
                    val crownP = Path().apply {
                        moveTo(w * 0.15f, h * 0.75f)
                        lineTo(w * 0.1f, h * 0.25f)
                        lineTo(w * 0.35f, h * 0.55f)
                        lineTo(w * 0.5f, h * 0.2f)
                        lineTo(w * 0.65f, h * 0.55f)
                        lineTo(w * 0.9f, h * 0.25f)
                        lineTo(w * 0.85f, h * 0.75f)
                        close()
                    }
                    drawPath(path = crownP, color = AmareloOuro)
                }

                "overcooked" -> {
                    // Chapéu de Chef
                    val hatP = Path().apply {
                        moveTo(w * 0.25f, h * 0.65f)
                        lineTo(w * 0.75f, h * 0.65f)
                        lineTo(w * 0.75f, h * 0.85f)
                        lineTo(w * 0.25f, h * 0.85f)
                        close()
                    }
                    drawPath(path = hatP, color = Color.White)
                    drawCircle(color = Color.White, center = Offset(w * 0.32f, h * 0.45f), radius = w * 0.18f)
                    drawCircle(color = Color.White, center = Offset(w * 0.5f, h * 0.38f), radius = w * 0.22f)
                    drawCircle(color = Color.White, center = Offset(w * 0.68f, h * 0.45f), radius = w * 0.18f)
                }

                "mariokart" -> {
                    // Volante de Corrida
                    drawCircle(color = Color(0xFFFF5252), center = Offset(w * 0.5f, h * 0.5f), radius = w * 0.42f, style = Stroke(width = 5f))
                    drawCircle(color = AmareloOuro, center = Offset(w * 0.5f, h * 0.5f), radius = w * 0.15f)
                    drawLine(color = Color(0xFFFF5252), start = Offset(w * 0.1f, h * 0.5f), end = Offset(w * 0.9f, h * 0.5f), strokeWidth = 4f)
                    drawLine(color = Color(0xFFFF5252), start = Offset(w * 0.5f, h * 0.5f), end = Offset(w * 0.5f, h * 0.9f), strokeWidth = 4f)
                }

                "cs2" -> {
                    // Mira Tática Crosshair
                    drawCircle(color = AmareloOuro, center = Offset(w * 0.5f, h * 0.5f), radius = w * 0.38f, style = Stroke(width = 3f))
                    drawCircle(color = AmareloOuro, center = Offset(w * 0.5f, h * 0.5f), radius = w * 0.08f)
                    drawLine(color = AmareloOuro, start = Offset(0f, h * 0.5f), end = Offset(w, h * 0.5f), strokeWidth = 2f)
                    drawLine(color = AmareloOuro, start = Offset(w * 0.5f, 0f), end = Offset(w * 0.5f, h), strokeWidth = 2f)
                }

                "lol" -> {
                    // Nexus Crystal Rúnico
                    val nexusP = Path().apply {
                        moveTo(w * 0.5f, h * 0.1f)
                        lineTo(w * 0.85f, h * 0.5f)
                        lineTo(w * 0.5f, h * 0.9f)
                        lineTo(w * 0.15f, h * 0.5f)
                        close()
                    }
                    drawPath(path = nexusP, brush = Brush.verticalGradient(listOf(AmareloOuro, AzulEletrico)))
                }

                "humanfallflat" -> {
                    // Boneco Ragdoll Estilizado
                    drawCircle(color = VerdeSucesso, center = Offset(w * 0.5f, h * 0.25f), radius = w * 0.15f)
                    drawLine(color = VerdeSucesso, start = Offset(w * 0.5f, h * 0.4f), end = Offset(w * 0.5f, h * 0.7f), strokeWidth = 5f)
                    drawLine(color = VerdeSucesso, start = Offset(w * 0.2f, h * 0.55f), end = Offset(w * 0.8f, h * 0.45f), strokeWidth = 5f)
                    drawLine(color = VerdeSucesso, start = Offset(w * 0.5f, h * 0.7f), end = Offset(w * 0.28f, h * 0.95f), strokeWidth = 5f)
                    drawLine(color = VerdeSucesso, start = Offset(w * 0.5f, h * 0.7f), end = Offset(w * 0.72f, h * 0.95f), strokeWidth = 5f)
                }

                else -> {
                    // Emblema de Controle / Dado Padrão
                    val padP = Path().apply {
                        moveTo(w * 0.15f, h * 0.35f)
                        quadraticTo(w * 0.5f, h * 0.25f, w * 0.85f, h * 0.35f)
                        quadraticTo(w * 0.95f, h * 0.6f, w * 0.8f, h * 0.85f)
                        quadraticTo(w * 0.5f, h * 0.7f, w * 0.2f, h * 0.85f)
                        quadraticTo(w * 0.05f, h * 0.6f, w * 0.15f, h * 0.35f)
                    }
                    drawPath(path = padP, color = corTema)
                }
            }
        }
    }
}
