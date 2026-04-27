package com.example.quizgame

data class Pregunta (
    val texto: String,
    val opciones: List<String>,
    val correcta: Int
)