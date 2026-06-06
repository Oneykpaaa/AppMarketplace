package com.example.appmarketplace.Adaptadores

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appmarketplace.DetalleProductoActivity
import com.example.appmarketplace.Modelos.ModeloAnuncio
import com.example.appmarketplace.databinding.ItemAnuncioBinding

class AdaptadorAnuncio(private val listaAnuncios: List<ModeloAnuncio>) :
    RecyclerView.Adapter<AdaptadorAnuncio.HolderAnuncio>() {

    class HolderAnuncio(val binding: ItemAnuncioBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderAnuncio {
        val binding = ItemAnuncioBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HolderAnuncio(binding)
    }

    override fun onBindViewHolder(holder: HolderAnuncio, position: Int) {
        val modelo = listaAnuncios[position]
        holder.binding.tvTitulo.text = modelo.titulo
        holder.binding.tvPrecio.text = modelo.precio
        holder.binding.tvFecha.text = modelo.fecha
        holder.binding.ivAnuncio.setImageResource(modelo.imagenUrl)

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetalleProductoActivity::class.java)
            intent.putExtra("anuncio", modelo)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listaAnuncios.size
}
