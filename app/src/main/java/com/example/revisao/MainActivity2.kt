package com.example.revisao

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.revisao.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMain2Binding.inflate(layoutInflater)

        setContentView(binding.root)

        val loginUsuario = intent.getStringExtra("LOGIN_USUÁRIO") ?: "Desconhecido"
        binding.txtUsuario.text = "Bem-vindo, $loginUsuario"
    }


}