package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        val combustivel = intent.getDoubleExtra("CONSUMO_COMBUSTIVEL", 0.0)
        val consumo = intent.getIntExtra("CONSUMO_LITRO", 0)
        val distancia = intent.getIntExtra("DISTANCIA" , 0)
        val valorViagem = intent.getDoubleExtra("VALOR_VIAGEM", 0.0)
        val valorLitros = intent.getIntExtra("VALOR_LITROS", 0)

        println("LOG RODRIGO $combustivel")
        println("LOG RODRIGO $consumo")
        println("LOG RODRIGO $distancia")
        println("VALOR_LITROS $valorLitros")



        val txtResultadoLitros = findViewById<TextView>(R.id.resultado_litros)
        val txtResultadoViagem = findViewById<TextView>(R.id.resultado_Viagem)

        // Pegar os dados inseridos pelo utilizador
        val dadosConsumo = findViewById<TextView>(R.id.dados_consumo)
        val dadosCombustivel = findViewById<TextView>(R.id.dados_combustivel)
        val dadosKM = findViewById<TextView>(R.id.dados_km)

        val btnVoltar = findViewById<Button>(R.id.btn_voltar)

        txtResultadoLitros.text= "Quantos litros: $valorLitros Litros"
        txtResultadoViagem.text = "Valor da viagem: $valorViagem€"

        dadosConsumo.text = "$consumo"
        dadosCombustivel.text = "$combustivel€"
        dadosKM.text = "$distancia"


        btnVoltar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

    }
}