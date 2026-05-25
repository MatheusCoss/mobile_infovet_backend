package com.example.teste2

import LoginViewModel
import SessionManager
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import android.widget.Button
import android.content.Intent
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    private lateinit var text1: TextView
    private lateinit var btn1: Button
    private lateinit var btn2: Button
    private lateinit var btn3: Button
    private lateinit var btn4: Button

    private lateinit var sessionManager: SessionManager
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var viewModel: LoginViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        sessionManager = SessionManager(this)
        databaseHelper = DatabaseHelper(this) // Instancia seu helper de banco de dados

        // Passa ambos para o construtor da ViewModel
        viewModel = LoginViewModel(sessionManager, databaseHelper)

        // Executa a checagem inteligente
        viewModel.verificarSessaoValida(
            onSessaoValida = {
                Toast.makeText(this, "Login feito com sucesso.", Toast.LENGTH_LONG).show()

            },
            onSessaoExpirada = {
                // O token expirou ou não existe. Força o login.
                Toast.makeText(this, "Sessão expirada. Faça login novamente.", Toast.LENGTH_LONG).show()

            })



        text1 = findViewById(R.id.text1)
        btn1 = findViewById(R.id.button1)
        btn2 = findViewById(R.id.button2)
        btn3 = findViewById(R.id.btnUsuarios)
        btn4 = findViewById(R.id.btnLogin)

        btn1.setOnClickListener {
            viewModel.deslogar {
                Toast.makeText(this, "Deslogado", Toast.LENGTH_LONG).show()
            }
        }

        btn2.setOnClickListener {
            val intent = Intent(this, Cadastro::class.java)
            startActivity(intent)
        }

        btn3.setOnClickListener {
            val intent = Intent(this, Inicial::class.java)
            startActivity(intent)
        }

        btn4.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }


    }
}