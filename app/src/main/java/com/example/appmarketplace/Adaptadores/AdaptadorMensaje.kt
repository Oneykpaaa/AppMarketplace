package com.example.appmarketplace.Adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.appmarketplace.Modelos.ModeloMensaje
import com.example.appmarketplace.databinding.ItemMensajeEnviadoBinding
import com.example.appmarketplace.databinding.ItemMensajeRecibidoBinding
import java.text.SimpleDateFormat
import java.util.*

class AdaptadorMensaje(private val listaMensajes: List<ModeloMensaje>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val MSG_ENVIADO = 0
        private const val MSG_RECIBIDO = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (listaMensajes[position].de == "yo") MSG_ENVIADO else MSG_RECIBIDO
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == MSG_ENVIADO) {
            val binding = ItemMensajeEnviadoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            HolderEnviado(binding)
        } else {
            val binding = ItemMensajeRecibidoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            HolderRecibido(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val modelo = listaMensajes[position]
        val hora = formatarTiempo(modelo.tiempo)
        
        if (getItemViewType(position) == MSG_ENVIADO) {
            val holderEnviado = holder as HolderEnviado
            holderEnviado.binding.tvMensaje.text = modelo.mensaje
            holderEnviado.binding.tvTiempo.text = hora
        } else {
            val holderRecibido = holder as HolderRecibido
            holderRecibido.binding.tvMensaje.text = modelo.mensaje
            holderRecibido.binding.tvTiempo.text = hora
        }
    }

    private fun formatarTiempo(tiempo: Long): String {
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return sdf.format(Date(tiempo))
    }

    override fun getItemCount(): Int = listaMensajes.size

    inner class HolderEnviado(val binding: ItemMensajeEnviadoBinding) : RecyclerView.ViewHolder(binding.root)
    inner class HolderRecibido(val binding: ItemMensajeRecibidoBinding) : RecyclerView.ViewHolder(binding.root)
}
