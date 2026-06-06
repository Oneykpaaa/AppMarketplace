package com.example.appmarketplace

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.appmarketplace.databinding.ActivityLoginEmailBinding

class LoginEmailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginEmailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginEmailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.BtnLogin.setOnClickListener {
            validarDatos()
        }

        binding.TvNoTienesCuenta.setOnClickListener {
            startActivity(Intent(this, RegistroEmailActivity::class.java))
        }

        binding.TvOlvidastePassword.setOnClickListener {
            Toast.makeText(this, "Olvidé mi contraseña...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validarDatos() {
        val email = binding.EtEmail.text.toString().trim()
        val password = binding.EtPassword.text.toString().trim()

        if (email.isEmpty()) {
            binding.EtEmail.error = "Ingrese email"
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.EtEmail.error = "Email no válido"
        } else if (password.isEmpty()) {
            binding.EtPassword.error = "Ingrese contraseña"
        } else {
            // Datos correctos, proceder al login
            Toast.makeText(this, "Iniciando sesión...", Toast.LENGTH_SHORT).show()
        }
    }
}
