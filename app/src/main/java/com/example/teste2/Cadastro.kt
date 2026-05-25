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
import android.util.Log

class Cadastro : AppCompatActivity() {

    private lateinit var texto_usuario: TextView
    private lateinit var usuario: EditText
    private lateinit var texto_email: TextView
    private lateinit var email: EditText
    private lateinit var telefone: EditText

    private lateinit var texto_senha: TextView
    private lateinit var senha: EditText


    private lateinit var cadastrar: Button
    private lateinit var helper: DatabaseHelper



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)

        helper = DatabaseHelper(this)



        texto_usuario = findViewById(R.id.texto_usuario)
        usuario = findViewById(R.id.inputUsuario)

        texto_email = findViewById(R.id.text_email)
        email = findViewById(R.id.inputEmail)



        texto_senha = findViewById(R.id.text_senha)
        senha = findViewById(R.id.inputSenha)
        telefone = findViewById(R.id.inputTelefone)

        cadastrar = findViewById(R.id.btnCadastrar)


        cadastrar.setOnClickListener {

            if(helper.verificarEmailExiste(email.text.toString())){
                email.error = "Este e-mail já está cadastrado!"
                Toast.makeText(this, "E-mail já em uso. Tente fazer login.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if(!isSenhaForte(senha.text.toString())){
                senha.error = "A senha deve ter no mínimo 8 caracteres, 1 letra maiúscula, 1 minúscula, 1 número e 1 caractere especial."
                Toast.makeText(this, "Senha muito fraca!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            Log.e("MeusUsuarios", "")
            if(!validTelefone(telefone.text.toString())){
                telefone.error = "O telefone deve ser valido"
                Toast.makeText(this, "Telefone Inválido!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val salt = gerarSalt()
            val senha_hash = gerarHashSenha(senha.text.toString() + salt + Config.pepper)


            val usuario = CadastroModel(usuario.text.toString(), email.text.toString(),telefone.text.toString(), senha_hash, salt)
            val row_id = helper.addUsuario(usuario)


            Toast.makeText(this, row_id.toString(), Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

    }
}