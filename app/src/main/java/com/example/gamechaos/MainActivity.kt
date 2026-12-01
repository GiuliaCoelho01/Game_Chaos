package com.example.gamechaos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gamechaos.dados.BancoDeDados
import com.example.gamechaos.navegacao.NavegacaoAplicativo
import com.example.gamechaos.tema.TemaAplicativo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Inicializa persistência local
        BancoDeDados.obterInstancia(applicationContext)

        setContent {
            TemaAplicativo {
                NavegacaoAplicativo()
            }
        }
    }
}
