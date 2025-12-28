package com.example.messenger

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class LoginFragment : Fragment(R.layout.login_fragment) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btn = view.findViewById<Button>(R.id.btnLogin)
        val tvRegister = view.findViewById<TextView>(R.id.tvRegister)

        btn.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_chatListFragment)
        }
        tvRegister.setOnClickListener { findNavController().navigate(R.id.action_loginFragment_to_RegisterFragment) }
    }
}