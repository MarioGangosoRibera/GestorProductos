package com.example.gestorproductos

interface ProductoListener {
    fun onEliminar(pos: Int)
    fun onCambiarEstado(pos: Int)
}