package com.example.teste2

import LoginViewModel
import SessionManager
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch


class Login : AppCompatActivity() {
    private lateinit var login: Button
    private lateinit var inputEmail: EditText
    private lateinit var inputSenha: EditText

    private lateinit var helper: DatabaseHelper
    private lateinit var sessionHelper: SessionManager
    private lateinit var viewModel: LoginViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        helper = DatabaseHelper(this)
        sessionHelper = SessionManager(this)
        viewModel = LoginViewModel(sessionHelper, helper)
        login = findViewById(R.id.btnLogar)
        inputEmail = findViewById(R.id.loginInput)
        inputSenha = findViewById(R.id.senhaInput)

        login.setOnClickListener {

            val usuario =  helper.buscarUsuarioPorEmail(inputEmail.text.toString())
            if (usuario != null){
                val hash = gerarHashSenha(inputSenha.text.toString() + usuario.salt + Config.pepper)
                if(hash == usuario.senha){


                    val expiracao = getExpiracao()
                    val token = gerarToken()

                    val sessao = SessionModel(usuario.email, token, expiracao)
                    helper.addSessao(sessao)
                    viewModel.realizarLogin(sessao.email, sessao.token) {
                        Toast.makeText(this, "Login efetuado com sucesso! Bem-vindo, ${usuario.usuario}", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, Inicial::class.java)
                        startActivity(intent)
                        finish()
                    }


                }else{
                    Toast.makeText(this, "E-mail ou senha incorretos.", Toast.LENGTH_LONG).show()
                }
            }else {
                Toast.makeText(this, "E-mail ou senha incorretos.", Toast.LENGTH_LONG).show()
            }

        }




    }
}