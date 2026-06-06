package com.example.appmarketplace

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.appmarketplace.databinding.ActivityRegistroEmailBinding

class RegistroEmailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistroEmailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistroEmailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.BtnCrearCuenta.setOnClickListener {
            validarDatos()
        }

        binding.TvYaTienesCuenta.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun validarDatos() {
        val email = binding.EtEmail.text.toString().trim()
        val password = binding.EtPassword.text.toString().trim()
        val rePassword = binding.EtRePassword.text.toString().trim()
        val residencia = binding.EtResidencia.text.toString().trim()
        val telefono = binding.EtTelefono.text.toString().trim()

        if (email.isEmpty()) {
            binding.EtEmail.error = "Ingrese email"
        } else if (password.isEmpty()) {
            binding.EtPassword.error = "Ingrese contraseña"
        } else if (rePassword.isEmpty()) {
            binding.EtRePassword.error = "Repita la contraseña"
        } else if (password != rePassword) {
            binding.EtRePassword.error = "Las contraseñas no coinciden"
        } else if (residencia.isEmpty()) {
            binding.EtResidencia.error = "Ingrese número de residencia"
        } else if (telefono.isEmpty()) {
            binding.EtTelefono.error = "Ingrese número telefónico"
        } else {
            // Todos los datos son válidos
            Toast.makeText(this, "Registro en proceso...", Toast.LENGTH_SHORT).show()
        }
    }
}
