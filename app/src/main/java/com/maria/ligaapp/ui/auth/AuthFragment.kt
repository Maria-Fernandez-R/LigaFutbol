package com.maria.ligaapp.ui.auth

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.maria.ligaapp.R
import com.maria.ligaapp.databinding.FragmentAuthBinding

class AuthFragment : Fragment(R.layout.fragment_auth) {

    private var _binding: FragmentAuthBinding? = null
    private val binding get() = _binding!!

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentAuthBinding.bind(view)

        binding.btnLogin.setOnClickListener {

            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            binding.tvLoginMessage.visibility = View.GONE

            if (email.isEmpty() || password.isEmpty()) {
                binding.tvLoginMessage.text = "Rellena todos los campos"
                binding.tvLoginMessage.visibility = View.VISIBLE
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->

                    if (task.isSuccessful) {
                        findNavController().navigate(R.id.action_authFragment_to_homeFragment)

                        // Aquí luego navegaremos al HomeFragment
                    } else {
                        val error = task.exception?.message ?: ""

                        val mensaje = when {
                            error.contains("password is invalid", ignoreCase = true) ||
                                    error.contains("invalid credential", ignoreCase = true) ||
                                    error.contains("wrong-password", ignoreCase = true) ->
                                "Correo o contraseña incorrectos"

                            error.contains("no user record", ignoreCase = true) ||
                                    error.contains("user-not-found", ignoreCase = true) ->
                                "Usuario no registrado"

                            error.contains("badly formatted", ignoreCase = true) ||
                                    error.contains("invalid-email", ignoreCase = true) ->
                                "Correo inválido"

                            error.contains("too-many-requests", ignoreCase = true) ->
                                "Demasiados intentos. Inténtalo más tarde"

                            else ->
                                "No se pudo iniciar sesión"
                        }

                        binding.tvLoginMessage.text = mensaje
                        binding.tvLoginMessage.visibility = View.VISIBLE
                    }
                }
        }

        binding.tvRegister.setOnClickListener {
            findNavController().navigate(R.id.registerFragment)
        }
    }

    override fun onStart() {
        super.onStart()

        val currentUser = auth.currentUser
        if (currentUser != null) {
            findNavController().navigate(R.id.action_authFragment_to_homeFragment)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}