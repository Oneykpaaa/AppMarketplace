package com.example.appmarketplace

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.appmarketplace.Adaptadores.AdaptadorMensaje
import com.example.appmarketplace.Modelos.ModeloAnuncio
import com.example.appmarketplace.Modelos.ModeloMensaje
import com.example.appmarketplace.databinding.ActivityChatBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private lateinit var listaMensajes: MutableList<ModeloMensaje>
    private lateinit var adaptadorMensaje: AdaptadorMensaje
    
    private var chatKey: String = ""
    private var nombreVendedor: String = ""
    private var imagenProducto: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val anuncio = intent.getSerializableExtra("anuncio") as? ModeloAnuncio
        val nombreDirecto = intent.getStringExtra("nombreVendedor")
        val chatIdDirecto = intent.getStringExtra("chatId")

        if (anuncio != null) {
            nombreVendedor = anuncio.marca
            imagenProducto = anuncio.imagenUrl
            // Usamos el ID del anuncio como chatKey directamente para consistencia
            chatKey = anuncio.id
            
            binding.tvNombreVendedor.text = nombreVendedor
            binding.tvTituloProductoChat.text = anuncio.titulo
            binding.tvPrecioProductoChat.text = anuncio.precio
            binding.ivProductoChat.setImageResource(anuncio.imagenUrl)
            binding.cvResumenProducto.visibility = View.VISIBLE
        } else {
            nombreVendedor = nombreDirecto ?: "Vendedor"
            chatKey = chatIdDirecto ?: ""
            binding.tvNombreVendedor.text = nombreVendedor
            binding.cvResumenProducto.visibility = View.GONE
        }

        binding.btnRegresar.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        if (chatKey.isNotEmpty()) {
            prepararChat()
            cargarMensajes()
        }

        binding.btnEnviar.setOnClickListener {
            val mensajeTexto = binding.etMensaje.text.toString().trim()
            if (mensajeTexto.isNotEmpty() && chatKey.isNotEmpty()) {
                enviarMensajeAFirebase(mensajeTexto)
            }
        }
    }

    private fun prepararChat() {
        listaMensajes = mutableListOf()
        adaptadorMensaje = AdaptadorMensaje(listaMensajes)
        val layoutManager = LinearLayoutManager(this)
        layoutManager.stackFromEnd = true
        binding.rvMensajes.layoutManager = layoutManager
        binding.rvMensajes.adapter = adaptadorMensaje
    }

    private fun cargarMensajes() {
        val ref = FirebaseDatabase.getInstance().getReference("Chats").child(chatKey)
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                listaMensajes.clear()
                for (ds in snapshot.children) {
                    val modelo = ds.getValue(ModeloMensaje::class.java)
                    if (modelo != null) {
                        listaMensajes.add(modelo)
                    }
                }
                adaptadorMensaje.notifyDataSetChanged()
                if (listaMensajes.isNotEmpty()) {
                    binding.rvMensajes.scrollToPosition(listaMensajes.size - 1)
                }
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    private fun enviarMensajeAFirebase(texto: String) {
        val ref = FirebaseDatabase.getInstance().getReference("Chats").child(chatKey)
        val mensajeId = ref.push().key ?: ""
        
        val datosMensaje = ModeloMensaje(
            id = mensajeId,
            de = "yo", 
            para = nombreVendedor,
            mensaje = texto,
            tiempo = System.currentTimeMillis()
        )

        ref.child(mensajeId).setValue(datosMensaje)
            .addOnSuccessListener {
                binding.etMensaje.setText("")
                actualizarListaChats(texto)
            }
    }

    private fun actualizarListaChats(ultimoMensaje: String) {
        val ref = FirebaseDatabase.getInstance().getReference("ChatList").child("yo").child(chatKey)
        
        val datosChat = HashMap<String, Any>()
        datosChat["id"] = chatKey
        datosChat["ultimoMensaje"] = ultimoMensaje
        datosChat["nombreReceptor"] = nombreVendedor
        datosChat["tiempo"] = System.currentTimeMillis()
        if (imagenProducto != 0) {
            datosChat["imagenProducto"] = imagenProducto
        }

        ref.updateChildren(datosChat)
    }
}
