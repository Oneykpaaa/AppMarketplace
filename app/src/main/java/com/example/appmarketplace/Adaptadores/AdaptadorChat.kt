package com.example.appmarketplace.Adaptadores

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appmarketplace.ChatActivity
import com.example.appmarketplace.Modelos.ModeloChat
import com.example.appmarketplace.databinding.ItemChatBinding
import java.text.SimpleDateFormat
import java.util.*

class AdaptadorChat(private val listaChats: List<ModeloChat>) :
    RecyclerView.Adapter<AdaptadorChat.HolderChat>() {

    class HolderChat(val binding: ItemChatBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HolderChat {
        val binding = ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HolderChat(binding)
    }

    override fun onBindViewHolder(holder: HolderChat, position: Int) {
        val modelo = listaChats[position]
        holder.binding.tvNombreVendedor.text = modelo.nombreReceptor
        holder.binding.tvUltimoMensaje.text = modelo.ultimoMensaje
        holder.binding.tvTiempo.text = formatarTiempo(modelo.tiempo)
        
        if (modelo.imagenProducto != 0) {
            holder.binding.ivProductoChatList.setImageResource(modelo.imagenProducto)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ChatActivity::class.java)
            intent.putExtra("nombreVendedor", modelo.nombreReceptor)
            intent.putExtra("chatId", modelo.id)
            holder.itemView.context.startActivity(intent)
        }
    }

    private fun formatarTiempo(tiempo: Long): String {
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return sdf.format(Date(tiempo))
    }

    override fun getItemCount(): Int = listaChats.size
}
