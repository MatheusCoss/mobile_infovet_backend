package com.example.teste2

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import android.widget.Toast
import android.database.sqlite.SQLiteOpenHelper

class Cadastro : AppCompatActivity() {

    private lateinit var texto_usuario: TextView
    private lateinit var usuario: EditText
    private lateinit var texto_email: TextView
    private lateinit var email: EditText

    private lateinit var texto_senha: TextView
    private lateinit var senha: EditText

    private lateinit var cadastrar: Button
    private lateinit var helper: SQLiteOpenHelper



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)

        helper = DatabaseHelper(this)
        val db = helper.writableDatabase


        texto_usuario = findViewById(R.id.texto_usuario)
        usuario = findViewById(R.id.inputUsuario)

        texto_email = findViewById(R.id.text_email)
        email = findViewById(R.id.inputEmail)

        texto_senha = findViewById(R.id.text_senha)
        senha = findViewById(R.id.inputSenha)

        cadastrar = findViewById(R.id.btnCadastrar)


        cadastrar.setOnClickListener {
            val values = ContentValues().apply {
                put(DatabaseHelper.COL_NOME, usuario.text.toString())
                put(DatabaseHelper.COL_EMAIL, email.text.toString())
                put(DatabaseHelper.COL_SENHA, senha.text.toString())
            }
            val newRowId = db.insert(DatabaseHelper.TABLE_NAME, null, values)

            Toast.makeText(this, newRowId.toString(), Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Inicial::class.java)
            startActivity(intent)
        }

    }
}