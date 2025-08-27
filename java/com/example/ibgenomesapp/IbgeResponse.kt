package com.example.ibgenomesapp

// Representa o objeto principal da resposta da API
data class IbgeResponse(
    val nome: String,             // Nome consultado
    val sexo: String?,            // Sexo (pode ser null)
    val localidade: String,       // Localidade (ex: BR para Brasil)
    val res: List<Periodo>?       // Lista de frequências por período (pode ser null)
)

// Representa cada item dentro da lista "res" (frequência por período)
data class Periodo(
    val periodo: String,          // Intervalo de anos (ex: "[2000,2010[")
    val frequencia: Int           // Quantas pessoas receberam esse nome nesse período
)
