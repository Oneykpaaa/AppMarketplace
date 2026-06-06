package com.example.appmarketplace

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.appmarketplace.Modelos.ModeloAnuncio
import com.example.appmarketplace.databinding.ActivityDetalleProductoBinding

class DetalleProductoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleProductoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleProductoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val anuncio = intent.getSerializableExtra("anuncio") as? ModeloAnuncio

        anuncio?.let {
            binding.tvTitulo.text = it.titulo
            binding.tvPrecio.text = it.precio
            binding.tvMarca.text = it.marca
            binding.tvEstado.text = it.estado
            binding.tvDescripcion.text = it.descripcion
            binding.ivProducto.setImageResource(it.imagenUrl)
        }

        binding.btnVolver.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.btnContactar.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("anuncio", anuncio)
            startActivity(intent)
        }
    }
}
