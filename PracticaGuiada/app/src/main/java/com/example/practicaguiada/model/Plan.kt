package com.example.practicaguiada.model

data class Plan (
    val id: Long,
    val titulo: String,
    val descripcion: String,
    val realizado: Boolean = false
)

fun planes() = listOf(
    Plan(1L, "Ruta por el monte", "Prepara las cosas importantes"),
    Plan(2L, "Dia en la playa", "Trae toalla y bañador")
)