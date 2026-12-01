package com.example.gamechaos.navegacao

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamechaos.dados.ListaJogos
import com.example.gamechaos.dados.ListaMissoes
import com.example.gamechaos.modelos.Dificuldade
import com.example.gamechaos.modelos.Jogo
import com.example.gamechaos.modelos.Missao
import com.example.gamechaos.modelos.ModoJogo
import com.example.gamechaos.modelos.Resultado
import com.example.gamechaos.repositorios.RepositorioCompeticoes
import com.example.gamechaos.repositorios.RepositorioConquistas
import com.example.gamechaos.repositorios.RepositorioHistorico
import com.example.gamechaos.repositorios.RepositorioJogadores
import com.example.gamechaos.servicos.TriadeCaos
import com.example.gamechaos.telas.TelaCadastro
import com.example.gamechaos.telas.TelaCatalogoJogos
import com.example.gamechaos.telas.TelaConfiguracaoCompeticao
import com.example.gamechaos.telas.TelaConquistas
import com.example.gamechaos.telas.TelaEscolhaModo
import com.example.gamechaos.telas.TelaHistorico
import com.example.gamechaos.telas.TelaInicial
import com.example.gamechaos.telas.TelaLogin
import com.example.gamechaos.telas.TelaMissaoSecreta
import com.example.gamechaos.telas.TelaModoCaos
import com.example.gamechaos.telas.TelaPerfil
import com.example.gamechaos.telas.TelaRanking
import com.example.gamechaos.telas.TelaResultadoPartida
import com.example.gamechaos.telas.TelaSalaJogadores
import com.example.gamechaos.telas.TelaSplash
import com.example.gamechaos.telas.TelaSorteio

@Composable
fun NavegacaoAplicativo(context: Context = LocalContext.current) {
    val navController = rememberNavController()

    val repoJogadores = remember { RepositorioJogadores(context) }
    val repoCompeticoes = remember { RepositorioCompeticoes(context) }
    val repoConquistas = remember { RepositorioConquistas(context) }
    val repoHistorico = remember { RepositorioHistorico(context) }

    var jogadorAtual by remember { mutableStateOf(repoJogadores.obterJogadorAtual()) }
    var jogoSelecionado by remember { mutableStateOf<Jogo?>(null) }
    var missaoSelecionada by remember { mutableStateOf<Missao?>(null) }
    var triadeCaosAtual by remember { mutableStateOf<TriadeCaos?>(null) }
    var modoAtual by remember { mutableStateOf(ModoJogo.JOGO_ESPECIFICO) }

    val onVoltarGeral: () -> Unit = {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = RotasAplicativo.SPLASH
    ) {
        composable(RotasAplicativo.SPLASH) {
            TelaSplash(
                onNavegarInicio = { navController.navigate(RotasAplicativo.INICIO) }
            )
        }

        composable(RotasAplicativo.LOGIN) {
            TelaLogin(
                onLoginSucesso = { emailOuNome ->
                    val j = repoJogadores.realizarLogin(emailOuNome)
                        ?: repoJogadores.cadastrarJogador(emailOuNome, emailOuNome, "gamepad")
                    jogadorAtual = j
                    navController.navigate(RotasAplicativo.INICIO)
                },
                onNavegarCadastro = { navController.navigate(RotasAplicativo.CADASTRO) },
                onLoginConvidado = {
                    jogadorAtual = repoJogadores.obterJogadorAtual()
                    navController.navigate(RotasAplicativo.INICIO)
                }
            )
        }

        composable(RotasAplicativo.CADASTRO) {
            TelaCadastro(
                onCadastroSucesso = { nome, email, avatar ->
                    val novo = repoJogadores.cadastrarJogador(nome, email, avatar)
                    jogadorAtual = novo
                    navController.navigate(RotasAplicativo.INICIO)
                },
                onVoltarLogin = { navController.navigate(RotasAplicativo.LOGIN) }
            )
        }

        composable(RotasAplicativo.INICIO) {
            TelaInicial(
                jogadorAtual = jogadorAtual,
                onNavegarModo = { modo ->
                    modoAtual = modo
                    when (modo) {
                        ModoJogo.JOGO_ESPECIFICO -> navController.navigate(RotasAplicativo.CATALOGO)
                        ModoJogo.SORTEIO_COMPLETO -> navController.navigate(RotasAplicativo.SORTEIO)
                        ModoJogo.MODO_COMPETICAO -> navController.navigate(RotasAplicativo.CONFIGURACAO_COMPETICAO)
                        ModoJogo.MODO_CAOS -> navController.navigate(RotasAplicativo.MODO_CAOS)
                    }
                },
                onNavegarRota = { rota -> navController.navigate(rota) }
            )
        }

        composable(RotasAplicativo.CATALOGO) {
            TelaCatalogoJogos(
                onJogoSelecionado = { jogo ->
                    jogoSelecionado = jogo
                    navController.navigate(RotasAplicativo.SORTEIO)
                },
                onNavegarRota = { rota -> navController.navigate(rota) },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.ESCOLHA_MODO) {
            TelaEscolhaModo(
                onModoSelecionado = { modo ->
                    modoAtual = modo
                    when (modo) {
                        ModoJogo.JOGO_ESPECIFICO -> navController.navigate(RotasAplicativo.CATALOGO)
                        ModoJogo.SORTEIO_COMPLETO -> navController.navigate(RotasAplicativo.SORTEIO)
                        ModoJogo.MODO_COMPETICAO -> navController.navigate(RotasAplicativo.CONFIGURACAO_COMPETICAO)
                        ModoJogo.MODO_CAOS -> navController.navigate(RotasAplicativo.MODO_CAOS)
                    }
                },
                onNavegarRota = { rota -> navController.navigate(rota) },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.CONFIGURACAO_COMPETICAO) {
            TelaConfiguracaoCompeticao(
                onCriarSala = { nome, rodadas ->
                    repoCompeticoes.criarSala(nome, rodadas, jogadorAtual)
                    navController.navigate(RotasAplicativo.SALA_JOGADORES)
                },
                onEntrarSala = { codigo ->
                    repoCompeticoes.entrarNaSala(codigo, jogadorAtual)
                    navController.navigate(RotasAplicativo.SALA_JOGADORES)
                },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.SALA_JOGADORES) {
            val comp = repoCompeticoes.obterCompeticaoAtiva()
                ?: repoCompeticoes.criarSala("Sala do Caos", 3, jogadorAtual)
            val lista = repoJogadores.obterTodosJogadores()
                .filter { comp.jogadoresIds.contains(it.id) }
                .ifEmpty { listOf(jogadorAtual) }

            TelaSalaJogadores(
                competicao = comp,
                jogadores = lista,
                onAdicionarAmigoLocal = {
                    val amigoNovo = repoJogadores.cadastrarJogador("Amigo ${lista.size + 1}", "", "flash")
                    repoCompeticoes.entrarNaSala(comp.codigoSala, amigoNovo)
                    navController.navigate(RotasAplicativo.SALA_JOGADORES)
                },
                onIniciarPartida = {
                    navController.navigate(RotasAplicativo.SORTEIO)
                },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.SORTEIO) {
            TelaSorteio(
                jogoPreSelecionado = jogoSelecionado,
                onAvancarMissao = { j, m ->
                    jogoSelecionado = j
                    missaoSelecionada = m
                    navController.navigate(RotasAplicativo.MISSAO_SECRETA)
                },
                onConcluirMissao = { j, m ->
                    val pontos = m.dificuldade.pontos
                    val resultado = Resultado(
                        id = java.util.UUID.randomUUID().toString(),
                        jogoNome = j.nome,
                        missaoTitulo = m.titulo,
                        jogadorId = jogadorAtual.id,
                        jogadorNome = jogadorAtual.nome,
                        dificuldade = m.dificuldade,
                        pontosGanhos = pontos,
                        concluida = true,
                        modoJogo = modoAtual
                    )
                    repoHistorico.salvarResultado(resultado)

                    val jogadorUp = repoJogadores.registrarResultadoPartida(
                        jogadorId = jogadorAtual.id,
                        pontosGanhos = pontos,
                        concluida = true
                    )
                    jogadorAtual = jogadorUp

                    val comp = repoCompeticoes.obterCompeticaoAtiva()
                    if (comp != null) {
                        repoCompeticoes.registrarPontosRodada(mapOf(jogadorAtual.id to pontos))
                    }

                    repoConquistas.verificarEAtualizarConquistas(jogadorAtual, resultado)

                    navController.navigate(RotasAplicativo.RANKING) {
                        popUpTo(RotasAplicativo.INICIO)
                    }
                },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.MISSAO_SECRETA) {
            val j = jogoSelecionado ?: ListaJogos.jogos.first()
            val m = missaoSelecionada ?: ListaMissoes.missoes.first()

            TelaMissaoSecreta(
                jogo = j,
                missao = m,
                nomeJogador = jogadorAtual.nome,
                onConcluirPartida = {
                    navController.navigate(RotasAplicativo.RESULTADO_PARTIDA)
                },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.MODO_CAOS) {
            TelaModoCaos(
                jogoParam = jogoSelecionado,
                onAceitarDesafio = { triade ->
                    triadeCaosAtual = triade
                    jogoSelecionado = triade.jogo
                    missaoSelecionada = triade.missaoPrincipal
                    navController.navigate(RotasAplicativo.RESULTADO_PARTIDA)
                },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.RESULTADO_PARTIDA) {
            val jNome = jogoSelecionado?.nome ?: "Minecraft"
            val mTitulo = missaoSelecionada?.titulo ?: "Desafio do Caos"
            val dif = missaoSelecionada?.dificuldade ?: Dificuldade.FACIL
            val eCaos = triadeCaosAtual != null

            TelaResultadoPartida(
                jogoNome = jNome,
                missaoTitulo = mTitulo,
                dificuldade = dif,
                eModoCaos = eCaos,
                onSalvarResultado = { concluida, pontos ->
                    val resultado = Resultado(
                        id = java.util.UUID.randomUUID().toString(),
                        jogoNome = jNome,
                        missaoTitulo = mTitulo,
                        jogadorId = jogadorAtual.id,
                        jogadorNome = jogadorAtual.nome,
                        dificuldade = dif,
                        pontosGanhos = pontos,
                        concluida = concluida,
                        modoJogo = modoAtual
                    )
                    repoHistorico.salvarResultado(resultado)

                    val jogadorUp = repoJogadores.registrarResultadoPartida(
                        jogadorId = jogadorAtual.id,
                        pontosGanhos = pontos,
                        concluida = concluida
                    )
                    jogadorAtual = jogadorUp

                    val comp = repoCompeticoes.obterCompeticaoAtiva()
                    if (comp != null) {
                        repoCompeticoes.registrarPontosRodada(mapOf(jogadorAtual.id to pontos))
                    }

                    repoConquistas.verificarEAtualizarConquistas(jogadorAtual, resultado)

                    triadeCaosAtual = null
                    navController.navigate(RotasAplicativo.RANKING) {
                        popUpTo(RotasAplicativo.INICIO)
                    }
                },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.RANKING) {
            val comp = repoCompeticoes.obterCompeticaoAtiva()
            val todos = repoJogadores.obterTodosJogadores()
            val sala = if (comp != null) todos.filter { comp.jogadoresIds.contains(it.id) } else emptyList()

            TelaRanking(
                jogadores = todos,
                jogadoresSala = sala,
                onNavegarRota = { rota -> navController.navigate(rota) },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.PERFIL) {
            TelaPerfil(
                jogador = jogadorAtual,
                onLogout = {
                    navController.navigate(RotasAplicativo.LOGIN) {
                        popUpTo(0)
                    }
                },
                onNavegarHistorico = { navController.navigate(RotasAplicativo.HISTORICO) },
                onNavegarRota = { rota -> navController.navigate(rota) },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.HISTORICO) {
            val hist = repoHistorico.obterHistoricoPorJogador(jogadorAtual.id)
            TelaHistorico(
                resultados = hist,
                onNavegarRota = { rota -> navController.navigate(rota) },
                onVoltar = onVoltarGeral
            )
        }

        composable(RotasAplicativo.CONQUISTAS) {
            val conquistas = repoConquistas.verificarEAtualizarConquistas(jogadorAtual)
            TelaConquistas(
                conquistas = conquistas,
                onNavegarRota = { rota -> navController.navigate(rota) },
                onVoltar = onVoltarGeral
            )
        }
    }
}
