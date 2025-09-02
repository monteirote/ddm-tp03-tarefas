package com.unisanta.tp03_parte2

data class Tarefa(
    val titulo: String,
    val descricao: String,
    var estaFeita: Boolean = false
)
