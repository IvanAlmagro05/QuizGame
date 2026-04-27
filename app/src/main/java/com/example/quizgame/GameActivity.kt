package com.example.quizgame

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.chip.ChipGroup

class GameActivity : AppCompatActivity(){

    private lateinit var jugadores: ArrayList<String>
    private lateinit var puntuaciones: MutableList<Int>

    private var jugadorActual = 0
    private var preguntaActual = 0


    private val preguntas = listOf(
        Pregunta("Capital de España", listOf("Madrid","Barcelona","Sevilla"),0),
        Pregunta("2 + 2", listOf("3","4","5"),1),
        Pregunta("Color del cielo", listOf("Rojo","Azul","Verde"),1),
        Pregunta("Lenguaje Android", listOf("Kotlin","Python","PHP"),0),
        Pregunta("SO de Google", listOf("iOS","Android","Windows"),1),
        Pregunta("hoy es...", listOf("Domingo","Sabado","viernes"),2)
    )

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        jugadores = intent.getStringArrayListExtra("jugadores")!!
        puntuaciones = MutableList(jugadores.size){0}

        cargarPregunta()
        findViewById<Button>(R.id.btnResponder).setOnClickListener {
            comprobarRespuesta()
        }

    }

    private fun cargarPregunta(){
        val txtJugador =findViewById<TextView>(R.id.txtJugador)
        val txtPregunta = findViewById<TextView>(R.id.txtPregunta)
        val chipGroup = findViewById<ChipGroup>(R.id.chipGroup)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        txtJugador.text = "Turno de: ${jugadores[jugadorActual]}"
        txtPregunta.text = preguntas[preguntaActual].texto

        chipGroup.clearCheck()

        for (i in 0 until chipGroup.childCount){
            val chip = chipGroup.getChildAt(i) as com.google.android.material.chip.Chip

            chip.text = preguntas [preguntaActual].opciones[i]
        }
        progreso.progress = preguntaActual + 1
    }

    private fun comprobarRespuesta(){

        val chipGroup = findViewById<ChipGroup>(R.id.chipGroup)
        val seleccion = chipGroup.checkedChipId

        if (seleccion == -1){
            Toast.makeText(this, "Selecciona una arespuesta", Toast.LENGTH_SHORT).show()

            return
        }

        val indice = chipGroup.indexOfChild(findViewById(seleccion))

        if (indice == preguntas[preguntaActual].correcta){
            puntuaciones[jugadorActual] ++
        }
        jugadorActual = (jugadorActual + 1) % jugadores.size
        preguntaActual++

        if (preguntaActual < preguntas.size){
            cargarPregunta()
        }else{
            val intent = Intent(this, ResultActivity::class.java)
            intent.putStringArrayListExtra("jugadores", jugadores)
            intent.putIntegerArrayListExtra("puntos", ArrayList(puntuaciones))
            startActivity(intent)
            finish()
        }
    }
}