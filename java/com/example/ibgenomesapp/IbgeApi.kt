package com.example.ibgenomesapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

// Interface usada pelo Retrofit para fazer requisições à API do IBGE
interface IbgeApi {

    // Realiza uma requisição GET para o endpoint:
    // https://servicodados.ibge.gov.br/api/v2/censos/nomes/{nome}
    // O {nome} será substituído pelo valor digitado pelo usuário
    @GET("v2/censos/nomes/{nome}")
    fun getNameInfo(@Path("nome") nome: String): Call<List<IbgeResponse>>
}
