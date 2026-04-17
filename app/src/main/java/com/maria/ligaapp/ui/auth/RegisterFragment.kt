package com.maria.ligaapp.ui.auth

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.maria.ligaapp.R
import com.maria.ligaapp.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private lateinit var auth: FirebaseAuth
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentRegisterBinding.bind(view)

        binding.tvBackLogin.setOnClickListener {
            findNavController().popBackStack()
        }
        auth = FirebaseAuth.getInstance()

        binding.btnRegister.setOnClickListener {

            val email = binding.etRegisterEmail.text.toString().trim()
            val password = binding.etRegisterPassword.text.toString()

            binding.tvRegisterMessage.visibility = View.GONE

            if (email.isEmpty() || password.isEmpty()) {
                binding.tvRegisterMessage.text = "Rellena todos los campos"
                binding.tvRegisterMessage.visibility = View.VISIBLE
                return@setOnClickListener
            }

            if (password.length < 6) {
                binding.tvRegisterMessage.text = "La contraseña debe tener al menos 6 caracteres"
                binding.tvRegisterMessage.visibility = View.VISIBLE
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->

                    if (task.isSuccessful) {
                        binding.tvRegisterMessage.text = "Usuario registrado correctamente"
                        binding.tvRegisterMessage.visibility = View.VISIBLE

                        findNavController().popBackStack()
                    } else {
                        val error = task.exception?.message ?: ""

                        val mensaje = when {
                            error.contains("badly formatted", ignoreCase = true) ||
                                    error.contains("invalid-email", ignoreCase = true) ->
                                "Correo inválido"

                            error.contains("email address is already in use", ignoreCase = true) ||
                                    error.contains("email-already-in-use", ignoreCase = true) ->
                                "Ese correo ya está registrado"

                            error.contains("password should be at least", ignoreCase = true) ||
                                    error.contains("weak-password", ignoreCase = true) ->
                                "La contraseña es demasiado débil"

                            else ->
                                "No se pudo registrar el usuario"
                        }

                        binding.tvRegisterMessage.text = mensaje
                        binding.tvRegisterMessage.visibility = View.VISIBLE
                    }
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}