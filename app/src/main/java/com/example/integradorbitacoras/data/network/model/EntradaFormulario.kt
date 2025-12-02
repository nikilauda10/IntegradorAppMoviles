package com.example.integradorbitacoras.data.network.model

data class EntradaFormulario(
    val matricula: String,
    val nombre:String,
    val apellidoPaterno:String,
    val apellidoMaterno:String,
    val horaUso: Float,
    val horaFin: Float,
    val comentarios:String,
    val photoURL: String
)