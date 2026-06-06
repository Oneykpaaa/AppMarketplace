package com.example.appmarketplace.Adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appmarketplace.Modelos.ModeloCategoria
import com.example.appmarketplace.databinding.ItemCategoriaBinding

class AdaptadorCategoria(
    private val listaCategorias: List<ModeloCategoria>,
    private val onCategoriaClick: (ModeloCategoria) -> Unit
) : RecyclerView.Adapter<AdaptadorCategoria.HolderCategoria>() {

    class HolderCategoria(val binding: ItemCategoriaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderCategoria {
        val binding = ItemCategoriaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HolderCategoria(binding)
    }

    override fun onBindViewHolder(holder: HolderCategoria, position: Int) {
        val modelo = listaCategorias[position]
        holder.binding.chipCategoria.text = modelo.nombre
        
        holder.itemView.setOnClickListener {
            onCategoriaClick(modelo)
        }
    }

    override fun getItemCount(): Int = listaCategorias.size
}
