package com.example.teste2

import java.security.MessageDigest
import java.security.SecureRandom

fun gerarHashSenha(senha: String): String {

    val bytes = senha.toByteArray(Charsets.UTF_8)

    val md = MessageDigest.getInstance("SHA-256")

    val digest = md.digest(bytes)
    return digest.joinToString("") { "%02x".format(it) }
}

fun gerarSalt(): String {
    val random = SecureRandom()
    val saltBytes = ByteArray(16)
    random.nextBytes(saltBytes)

    return saltBytes.joinToString("") { "%02x".format(it) }
}

fun isSenhaForte(senha: String): Boolean {

    val regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$".toRegex()
    return regex.matches(senha)
}