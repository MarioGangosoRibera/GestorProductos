package com.example.gestorproductos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestorproductos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val listaProductos = mutableListOf<Producto>()
    private lateinit var adapter: ProductoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //RecyclerView
        adapter = ProductoAdapter(listaProductos, this)
        binding.rvProductos.layoutManager = LinearLayoutManager(this)
        binding.rvProductos.adapter = adapter

        //Boton añadir
        binding.btnAgregar.setOnClickListener { agregarProducto() }

        //Precargar algunos productos
        precargarProductos()
        calcularTotal()
    }

    private fun calcularTotal() {
        val total = listaProductos
            .filter { it.stock }
            .sumOf { it.precio }
        binding.tvTotal.text = "Total: %.2f €".format(total)
    }

    private fun precargarProductos() {
        val p1 = Producto("teclado", 55.0, true)
        val p2 = Producto("Raton",23.7, true)
        val p3 = Producto("Monitor", 150.0, true)
        listaProductos.addAll(listOf(p1,p2,p3))
        adapter.notifyDataSetChanged()
    }

    private fun agregarProducto() {
        val nombre = binding.etNombre.text.toString().trim()
        val precioStr = binding.etPrecio.text.toString().trim()
        if (nombre.isEmpty()){
            mostrarToast("Introduce el nombre")
            return
        }
        val precio = precioStr.toDoubleOrNull()
        if (precio == null){
            mostrarToast("Precio no valido")
            return
        }
        val producto = Producto(nombre, precio, true)
        adapter.agregar(producto)

        //Limpiar inputs
        binding.etNombre.text?.clear()
        binding.etPrecio.text?.clear()
        calcularTotal()
    }

    fun onEliminar(pos: Int){
        adapter.eliminar(pos)
        calcularTotal()
        mostrarToast("Producto eliminado")
    }

    fun onCambiarEstado(pos: Int){
        adapter.actualizar(pos)
        calcularTotal()
    }

    private fun mostrarToast(msg: String) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show()
    }
}


