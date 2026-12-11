package com.edson.skills

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 32, 24, 32)
        layout.setBackgroundColor(Color.rgb(10, 10, 10))

        val titulo = TextView(this)
        titulo.text = "EDSON SKILLS"
        titulo.textSize = 32f
        titulo.setTextColor(Color.RED)
        titulo.gravity = Gravity.CENTER

        val versao = TextView(this)
        versao.text = "VERSION 2.0 • OPPO EDITION"
        versao.textSize = 14f
        versao.setTextColor(Color.WHITE)
        versao.gravity = Gravity.CENTER

        layout.addView(titulo)
        layout.addView(versao)

        val funcoes = listOf(
            "DESEMPENHO",
            "LABORATÓRIO DE SENSIBILIDADE",
            "EDITOR DE HUD",
            "ESTATÍSTICAS",
            "EDSON AI"
        )

        for (nome in funcoes) {
            val botao = Button(this)
            botao.text = nome
            botao.setTextColor(Color.WHITE)
            botao.setBackgroundColor(Color.rgb(130, 0, 0))

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            )
            params.setMargins(0, 12, 0, 0)
            layout.addView(botao, params)
        }

        setContentView(layout)
    }
}