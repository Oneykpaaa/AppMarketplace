package com.example.appmarketplace.Fragmentos

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.appmarketplace.Adaptadores.AdaptadorAnuncio
import com.example.appmarketplace.Adaptadores.AdaptadorCategoria
import com.example.appmarketplace.Modelos.ModeloAnuncio
import com.example.appmarketplace.Modelos.ModeloCategoria
import com.example.appmarketplace.R
import com.example.appmarketplace.databinding.FragmentInicioBinding

class FragmentInicio : Fragment() {

    private var _binding: FragmentInicioBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var listaAnunciosFull: List<ModeloAnuncio>
    private var categoriaSeleccionada = "Todos"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInicioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        prepararDatos()
        cargarCategorias()
        mostrarAnuncios(listaAnunciosFull)
        
        binding.EtBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filtrar(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun prepararDatos() {
        listaAnunciosFull = listOf(
            ModeloAnuncio("1", "iPhone 15 Pro", "$ 999.00", "Electrónica", "Hoy", R.mipmap.imageniphone, "Apple", "Nuevo", "El último iPhone con procesador A17 Pro y cámara de 48MP."),
            ModeloAnuncio("2", "Sofá Cama", "$ 450.00", "Hogar", "Ayer", R.mipmap.imagensofa, "IKEA", "Usado - Como nuevo", "Sofá muy cómodo que se convierte en cama matrimonial en segundos."),
            ModeloAnuncio("3", "Zapatillas Nike", "$ 120.00", "Moda", "Hace 3 días", R.mipmap.imagenzapatilla, "Nike", "Nuevo", "Zapatillas Air Max originales, muy cómodas para correr o caminar."),
            ModeloAnuncio("4", "Bicicleta de Montaña", "$ 300.00", "Deportes", "Hace 1 semana", R.mipmap.imagenbicliqueta, "Trek", "Usado", "Bicicleta de montaña con suspensión delantera y 21 velocidades."),
            ModeloAnuncio("5", "Laptop Gaming", "$ 1,200.00", "Electrónica", "Hace 2 horas", R.drawable.icono_anuncio, "ASUS", "Nuevo", "Laptop con RTX 4060, 16GB RAM y 512GB SSD. Perfecta para jugar."),
            ModeloAnuncio("6", "Honda Civic 2020", "$ 18,000.00", "Vehículos", "Hace 5 horas", R.drawable.icono_anuncio, "Honda", "Usado", "Auto en excelentes condiciones, un solo dueño, servicios de agencia.")
        )
    }

    private fun cargarCategorias() {
        val listaCategorias = listOf(
            ModeloCategoria("Todos"),
            ModeloCategoria("Electrónica"),
            ModeloCategoria("Vehículos"),
            ModeloCategoria("Hogar"),
            ModeloCategoria("Moda"),
            ModeloCategoria("Deportes"),
            ModeloCategoria("Juguetes")
        )
        val adaptador = AdaptadorCategoria(listaCategorias) { categoria ->
            categoriaSeleccionada = categoria.nombre
            filtrar(binding.EtBuscar.text.toString())
        }
        binding.rvCategorias.adapter = adaptador
    }

    private fun mostrarAnuncios(lista: List<ModeloAnuncio>) {
        val adaptador = AdaptadorAnuncio(lista)
        binding.rvAnuncios.adapter = adaptador
    }

    private fun filtrar(texto: String) {
        val listaFiltrada = listaAnunciosFull.filter { anuncio ->
            val coincideBusqueda = anuncio.titulo.lowercase().contains(texto.lowercase())
            val coincideCategoria = categoriaSeleccionada == "Todos" || anuncio.categoria == categoriaSeleccionada
            coincideBusqueda && coincideCategoria
        }
        mostrarAnuncios(listaFiltrada)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
