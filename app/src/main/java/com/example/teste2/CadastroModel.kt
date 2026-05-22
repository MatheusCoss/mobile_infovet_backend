package com.example.teste2

data class CadastroModel(
    val usuario: String,
    val email: String,
    val telefone: String,
    val senha: String,
    val salt: String
)
