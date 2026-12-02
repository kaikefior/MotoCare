// Este modelo representa os dados de uma conta de usuário.
package com.example.motocare.model

data class Usuario(
    val id: Long = 0,
    val nome: String,
    val email: String,
    val senha: String
)