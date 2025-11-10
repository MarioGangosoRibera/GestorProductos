package com.example.gestorproductos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestorproductos.databinding.ItemProductoBinding

class ProductoAdapter (
    private val productos: MutableList<Producto>,
    private val listener: MainActivity
): RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>(){
    inner class ProductoViewHolder(val binding: ItemProductoBinding) :
            RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val binding = ItemProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = productos[position]
        with(holder.binding) {
            tvNombre.text = producto.nombre
            tvPrecio.text = "%.2f €".format(producto.precio)

            // 🔸 1. Desactivar el listener antes de modificar el switch
            switchStock.setOnCheckedChangeListener(null)

            // 🔸 2. Actualizar su estado visual
            switchStock.isChecked = producto.stock
            switchStock.text = if (producto.stock) "Disponible" else "Agotado"

            // 🔸 3. Reactivar el listener después de configurar el estado
            switchStock.setOnCheckedChangeListener { _, isChecked ->
                producto.stock = isChecked
                switchStock.text = if (isChecked) "Disponible" else "Agotado"
                listener.onCambiarEstado(position)
            }

            // Botón eliminar
            btnEliminar.setOnClickListener {
                listener.onEliminar(position)
            }
        }
    }


    override fun getItemCount(): Int = productos.size

    //Helpers para modificar la lista desde la activity
    fun agregar(producto: Producto){
        productos.add(producto)
        notifyItemInserted(productos.size -1)
    }

    fun eliminar(pos: Int){
        if (pos in productos.indices){
            productos.removeAt(pos)
            notifyItemRemoved(pos)
            notifyItemRangeChanged(pos, productos.size)
        }
    }

    fun actualizar(pos: Int){
        if (pos in productos.indices) notifyItemChanged(pos)
    }

}