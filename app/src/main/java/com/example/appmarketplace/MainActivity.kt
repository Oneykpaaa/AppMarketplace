package com.example.appmarketplace

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appmarketplace.Fragmentos.FragmentChats
import com.example.appmarketplace.Fragmentos.FragmentCuenta
import com.example.appmarketplace.Fragmentos.FragmentInicio
import com.example.appmarketplace.Fragmentos.FragmentMisanuncios
import com.example.appmarketplace.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        verFragmentInicio()

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.Item_Inicio -> {
                    verFragmentInicio()
                    true
                }
                R.id.Item_Mis_Anuncios -> {
                    verFragmentmisanuncios()
                    true
                }
                R.id.Item_Chats -> {
                    verFragmentChats()
                    true
                }
                R.id.Item_Cuenta -> {
                    verFragmentCuenta()
                    true
                }
                else -> false
            }
        }

        binding.fab.setOnClickListener { view ->
            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                .setAction("Action", null)
                .setAnchorView(R.id.fab).show()
        }
    }

    private fun verFragmentInicio() {
        binding.TituloRl.text = "Inicio"
        val fragment = FragmentInicio()
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(binding.fragment1.id, fragment, "FragmentInicio")
        fragmentTransaction.commit()
    }

    private fun verFragmentChats() {
        binding.TituloRl.text = "Chats"
        val fragment = FragmentChats()
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(binding.fragment1.id, fragment, "FragmentChats")
        fragmentTransaction.commit()
    }

    private fun verFragmentmisanuncios() {
        binding.TituloRl.text = "Mis Anuncios"
        val fragment = FragmentMisanuncios()
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(binding.fragment1.id, fragment, "FragmentMisanuncios")
        fragmentTransaction.commit()
    }

    private fun verFragmentCuenta() {
        binding.TituloRl.text = "Cuenta"
        val fragment = FragmentCuenta()
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(binding.fragment1.id, fragment, "FragmentCuenta")
        fragmentTransaction.commit()
    }
}