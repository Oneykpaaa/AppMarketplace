package com.example.appmarketplace.Modelos

data class ModeloChat(
    val id: String = "",
    val de: String = "",
    val para: String = "",
    val ultimoMensaje: String = "",
    val tiempo: Long = 0,
    val nombreReceptor: String = "",
    val imagenProducto: Int = 0
)
