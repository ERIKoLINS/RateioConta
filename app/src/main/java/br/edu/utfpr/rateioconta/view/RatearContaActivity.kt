package br.edu.utfpr.rateioconta.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.utfpr.rateioconta.R
import br.edu.utfpr.rateioconta.controller.RateioController
import java.util.Locale

class RatearContaActivity : AppCompatActivity() {

    private lateinit var controller: RateioController
    private lateinit var lstRateio: ListView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ratear_conta)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        controller = RateioController(this)
        lstRateio = findViewById(R.id.lstRateio)
    }

    override fun onResume() {
        super.onResume()
        carregarLista()
    }

    private fun carregarLista() {
        val itens = controller.calcular()

        if (itens.isEmpty()) {
            Toast.makeText(this, "Cadastre pessoas e lance despesas", Toast.LENGTH_SHORT).show()
        }

        val textos = itens.map { item ->
            val valor = String.format(Locale("pt", "BR"), "%.2f", item.valor)
            "${item.nome} - R$ $valor"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, textos)
        lstRateio.adapter = adapter
    }
}