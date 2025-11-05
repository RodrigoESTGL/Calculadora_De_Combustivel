package com.example.fuelcalculator

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class ConsumoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consumo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recuperar os dados da tela anterior
        // Pegar o que o utilizador no novo campo
        // Passar os dados da tela anterior e atual colocados pelo utilizador para a proxima tela
        // Navegar para a proxima tela


        val combustivel = intent.getDoubleExtra("CONSUMO_COMBUSTIVEL", 0.0)

        val edtconsumo = findViewById<EditText>(R.id.edtConsumo)
        val btnConsumo = findViewById<Button>(R.id.btn_consumo)

        val toolbarconsumo = findViewById<MaterialToolbar>(R.id.toolbar_consumo)
        setSupportActionBar(toolbarconsumo)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        btnConsumo.setOnClickListener {
            val consumo = edtconsumo.text.toString().toInt()
            val intent = Intent(this, DistanciaActivity::class.java)
            intent.putExtra("CONSUMO_LITRO", consumo)
            intent.putExtra("CONSUMO_COMBUSTIVEL", combustivel)
            startActivity(intent)


            Build.VERSION.SDK_INT

            val viagem =
                if(Build.VERSION.SDK_INT >= 33){
               intent.getParcelableExtra("viagem", Viagem::class.java)
            }
            else{
               intent.getParcelableExtra("viagem")
            }


            println(viagem)

        }
    }

        override fun onOptionsItemSelected(item: MenuItem): Boolean {
            return when (item.itemId) {
                android.R.id.home -> {
                    finish()
                    true
                }

                else -> super.onOptionsItemSelected(item)
            }
        }
    }