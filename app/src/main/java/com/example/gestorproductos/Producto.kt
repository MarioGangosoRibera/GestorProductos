package com.example.gestorproductos

data class Producto (
    var nombre: String,
    var precio: Double,
    var stock: Boolean = true
)