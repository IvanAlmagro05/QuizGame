package com.example.quizgame

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val jugadores = intent.getStringArrayListExtra("jugadores")!!
        val puntos = intent.getIntegerArrayListExtra("puntos")!!

        val layout = findViewById<LinearLayout>(R.id.layoutResultados)
        val btnReiniciar = findViewById<Button>(R.id.btnReiniciar)

        val ranking = jugadores.zip(puntos).sortedByDescending { it.second }

        for ((nombre, puntuacion) in ranking){
            val txt = TextView(this)
            txt.text = "$nombre -> $puntuacion puntos"
            txt.textSize = 18f

            txt.setTextColor(getColor(android.R.color.white))

            layout.addView(txt)
        }
        btnReiniciar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()

        }

    }
}
