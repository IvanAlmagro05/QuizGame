package com.example.quizgame

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val campos = listOf(
            findViewById<EditText>(R.id.j1),
            findViewById(R.id.j2),
            findViewById(R.id.j3),
            findViewById(R.id.j4),
            findViewById(R.id.j5),
            findViewById(R.id.j6)
        )
        findViewById<Button>(R.id.btnStart).setOnClickListener {
            val jugadores = ArrayList<String>()
            for (c in campos) {
                if (c.text.isNotEmpty()) {
                    jugadores.add(c.text.toString())
                }
            }

            if (jugadores.isEmpty()) {
                Toast.makeText(
                    this, "introduce al menos un jugador",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent(this, GameActivity::class.java)
            intent.putStringArrayListExtra("jugadores", jugadores)
            startActivity(intent)
        }
    }
}