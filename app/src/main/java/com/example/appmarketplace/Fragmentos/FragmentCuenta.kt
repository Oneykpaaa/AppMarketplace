package com.example.appmarketplace.Fragmentos

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.appmarketplace.LoginEmailActivity
import com.example.appmarketplace.RegistroEmailActivity
import com.example.appmarketplace.databinding.FragmentCuentaBinding

class FragmentCuenta : Fragment() {

    private var _binding: FragmentCuentaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCuentaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnIrLogin.setOnClickListener {
            startActivity(Intent(requireContext(), LoginEmailActivity::class.java))
        }

        binding.btnIrRegistro.setOnClickListener {
            startActivity(Intent(requireContext(), RegistroEmailActivity::class.java))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
