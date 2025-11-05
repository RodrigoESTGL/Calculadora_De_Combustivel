package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class CombustivelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_combustivel)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtCombustivel = findViewById<EditText>(R.id.edt_Combustivel)
        val btncombustivel = findViewById<Button>(R.id.btn_PxoCombustivel)

        val toobarC = findViewById<MaterialToolbar>(R.id.Toolbar_preco_combustivel)
        setSupportActionBar(toobarC)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)


        btncombustivel.setOnClickListener{
            val combustivel = edtCombustivel.text.toString().toDouble()

            val intent = Intent(this, ConsumoActivity::class.java)
            // Passa os dados para a proxima tela
            intent.putExtra("CONSUMO_COMBUSTIVEL", combustivel)
            startActivity(intent)

            val viagem = Viagem(
                600.0,
                5.5,
                12
            )

            intent.putExtras("viagem", viagem)

        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}

private fun Intent.putExtras(s: String, viagem: Viagem) {

}
