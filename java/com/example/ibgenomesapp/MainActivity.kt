package com.example.ibgenomesapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    lateinit var editNome: EditText
    lateinit var btnBuscar: Button
    lateinit var textResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editNome = findViewById(R.id.editNome)
        btnBuscar = findViewById(R.id.btnBuscar)
        textResultado = findViewById(R.id.textResultado)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://servicodados.ibge.gov.br/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(IbgeApi::class.java)

        btnBuscar.setOnClickListener {
            val nome = editNome.text.toString().trim().lowercase()
            if (nome.isBlank()) {
                textResultado.text = "Por favor, digite um nome."
                return@setOnClickListener
            }

            val call = api.getNameInfo(nome)
            call.enqueue(object : Callback<List<IbgeResponse>> {
                override fun onResponse(call: Call<List<IbgeResponse>>, response: Response<List<IbgeResponse>>) {
                    if (response.isSuccessful) {
                        val lista = response.body()
                        if (lista != null && lista.isNotEmpty()) {
                            val info = lista[0]
                            val sb = StringBuilder()
                            sb.append("Nome: ${info.nome}\n\n")
                            sb.append("Frequência por década:\n")
                            val resList = info.res
                            if (resList.isNullOrEmpty()) {
                                sb.append("Sem dados de frequências disponíveis.")
                            } else {
                                resList.forEach {
                                    sb.append("${it.periodo}: ${it.frequencia}\n")
                                }
                            }
                            textResultado.text = sb.toString()
                        } else {
                            textResultado.text = "Nome não encontrado."
                        }
                    } else {
                        textResultado.text = "Erro na resposta da API."
                    }
                }

                override fun onFailure(call: Call<List<IbgeResponse>>, t: Throwable) {
                    textResultado.text = "Erro na conexão: ${t.message}"
                }
            })
        }
    }
}
