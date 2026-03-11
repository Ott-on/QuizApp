package com.otton.quizapp

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.graphics.toColorInt

data class Pergunta(
    val texto: String,
    val opcoes: List<String>,
    val respostaCorreta: Int
)

class MainActivity : AppCompatActivity() {

    private val perguntas = listOf(
        Pergunta("Quem pintou a Mona Lisa?",
            listOf
                ("Pablo Picasso",
                "Leonardo da Vinci",
                "Michelangelo"), 1),
        Pergunta("O que significa XML no Android?",
            listOf
            ("Criar lógica do app",
             "Conectar banco de dados",
             "Criar layout da interface"), 2),
        Pergunta("Qual componente representa uma tela no Android?",
            listOf
                ("Activity",
                "Service",
                "Broadcast"), 0))

    private var indicePerguntaAtual = 0
    private var pontuacao = 0

    private lateinit var botoes: List<Button>

    private lateinit var imageFinal: ImageView
    private lateinit var tvPergunta: TextView
    private lateinit var btnOpcao1: Button
    private lateinit var btnOpcao2: Button
    private lateinit var btnOpcao3: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar
        tvPergunta = findViewById(R.id.tvPergunta)
        btnOpcao1 = findViewById(R.id.btnOpcao1)
        btnOpcao2 = findViewById(R.id.btnOpcao2)
        btnOpcao3 = findViewById(R.id.btnOpcao3)
        imageFinal = findViewById(R.id.imagemResultado)

        botoes = listOf(btnOpcao1, btnOpcao2, btnOpcao3)

        // Restaurar progresso
        savedInstanceState?.let {
            indicePerguntaAtual = it.getInt("indice", 0)
            pontuacao = it.getInt("pontuacao", 0)
        }

        exibirPergunta()

        for (botao in botoes.indices)
        {
            botoes[botao].setOnClickListener { verificarResposta(botao, botoes[botao]) }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun exibirPergunta() {

        if (indicePerguntaAtual < perguntas.size) {

            val pergunta = perguntas[indicePerguntaAtual]
            tvPergunta.text = pergunta.texto

            for (botao in botoes.indices)
            {
                botoes[botao].backgroundTintList =
                    android.content.res.ColorStateList.valueOf("#0057EE".toColorInt())
                botoes[botao].text = pergunta.opcoes[botao]
            }

        } else {
            // Fim do quiz
            tvPergunta.text = "Fim! Pontuação: $pontuacao/${perguntas.size}"
            for (botao in botoes) {
                botao.visibility = Button.GONE
            }

            if (pontuacao == perguntas.size) {
                imageFinal.setImageResource(R.drawable.obrigadoporparticipar)
            } else if (pontuacao >= perguntas.size/2) {
                imageFinal.setImageResource(R.drawable.mediana)
            } else {
                imageFinal.setImageResource(R.drawable.pontuacaobaixa)
            }

            imageFinal.visibility = ImageView.VISIBLE
        }
    }

    private fun verificarResposta(opcaoEscolhida: Int, btnUsado: Button) {

        val pergunta = perguntas[indicePerguntaAtual]

        for (botao in botoes.indices) {

            if(botao == pergunta.respostaCorreta) {
                botoes[botao].backgroundTintList =
                    android.content.res.ColorStateList.valueOf(Color.GREEN)
            } else {
                botoes[botao].backgroundTintList =
                    android.content.res.ColorStateList.valueOf(Color.RED)
            }
        }

        if(opcaoEscolhida == pergunta.respostaCorreta) {
            pontuacao++
        }

        btnUsado.postDelayed({
            indicePerguntaAtual++
            exibirPergunta()

        }, 1000)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("indice", indicePerguntaAtual)
        outState.putInt("pontuacao", pontuacao)
    }
}