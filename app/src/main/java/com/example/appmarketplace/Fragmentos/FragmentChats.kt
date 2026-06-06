package com.example.appmarketplace.Fragmentos

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.appmarketplace.Adaptadores.AdaptadorChat
import com.example.appmarketplace.Modelos.ModeloChat
import com.example.appmarketplace.databinding.FragmentChatsBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class FragmentChats : Fragment() {

    private var _binding: FragmentChatsBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var listaChats: MutableList<ModeloChat>
    private lateinit var adaptadorChat: AdaptadorChat

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        prepararRecycler()
        cargarListaChats()
    }

    private fun prepararRecycler() {
        listaChats = mutableListOf()
        adaptadorChat = AdaptadorChat(listaChats)
        binding.rvListaChats.adapter = adaptadorChat
    }

    private fun cargarListaChats() {
        val ref = FirebaseDatabase.getInstance().getReference("ChatList").child("yo")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                listaChats.clear()
                for (ds in snapshot.children) {
                    val modelo = ds.getValue(ModeloChat::class.java)
                    if (modelo != null) {
                        listaChats.add(modelo)
                    }
                }
                // Ordenar por tiempo (más reciente primero)
                listaChats.sortByDescending { it.tiempo }
                adaptadorChat.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
