package com.forestsimulator3d

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Primeiro marco do projeto.
 * Esta tela valida o empacotamento Android; a cena 3D Filament será adicionada
 * na próxima etapa, depois de confirmar que o APK instala e abre no aparelho.
 */
class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 24, 28, 24)
            setBackgroundColor(Color.rgb(27, 39, 31))
        }

        val title = TextView(this).apply {
            text = "FOREST SIMULATOR 3D"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "BASE ANDROID • PROTÓTIPO 0.1"
            textSize = 13f
            setTextColor(Color.rgb(190, 205, 188))
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 26)
        }

        status = TextView(this).apply {
            text = "Projeto instalado e iniciado.\nPróxima etapa: renderização 3D."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "TESTAR A INTERFACE"
            setOnClickListener {
                status.text = "Tudo certo!\nBase Android funcionando."
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        root.addView(button)
        setContentView(root)
    }
}
