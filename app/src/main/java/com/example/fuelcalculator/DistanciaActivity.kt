package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class DistanciaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distancia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Pegar os valores anteriores
        val combustivel = intent.getDoubleExtra("CONSUMO_COMBUSTIVEL", 0.0)
        val consumo = intent.getIntExtra("CONSUMO_LITRO", 0)

        println("LOG RODRIGO $combustivel")
        println("LOG RODRIGO $consumo")

        val edtDistancia = findViewById<EditText>(R.id.edt_distancia)
        val btnDistancia = findViewById<Button>(R.id.btn_distancia)

        val toobarD = findViewById<MaterialToolbar>(R.id.toolbarDis)
        setSupportActionBar(toobarD)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)   

        btnDistancia.setOnClickListener {

            val distancia = edtDistancia.text.toString().toInt()

            val valorLitros = distancia / consumo
            val valorViagem = valorLitros * combustivel

            println("LOG RODRIGO $valorViagem")

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("CONSUMO_LITRO", consumo)
            intent.putExtra("CONSUMO_COMBUSTIVEL", combustivel)
            intent.putExtra("DISTANCIA", distancia)
            intent.putExtra("VALOR_LITROS", valorLitros)
            intent.putExtra("VALOR_VIAGEM", valorViagem)
            startActivity(intent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}