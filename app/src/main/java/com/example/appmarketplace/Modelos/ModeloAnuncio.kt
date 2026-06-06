package com.example.appmarketplace.Modelos

import java.io.Serializable

data class ModeloAnuncio(
    val id: String,
    val titulo: String,
    val precio: String,
    val categoria: String,
    val fecha: String,
    val imagenUrl: Int,
    val marca: String,
    val estado: String,
    val descripcion: String
) : Serializable
