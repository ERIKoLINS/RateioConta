package br.edu.utfpr.rateioconta.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.utfpr.rateioconta.R
import br.edu.utfpr.rateioconta.controller.PessoaController

class CadastroPessoaActivity : AppCompatActivity() {
    private lateinit var autoNome: AutoCompleteTextView
    private lateinit var controller: PessoaController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro_pessoa)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        controller = PessoaController(this)
        autoNome = findViewById(R.id.autoNome)

        findViewById<Button>(R.id.btnCadastrar).setOnClickListener {
            if (controller.cadastrar(autoNome.text.toString())) {
                Toast.makeText(this, "Pessoa cadastrada!", Toast.LENGTH_SHORT).show()
                autoNome.text.clear()
                carregarSugestoes()
            } else {
                Toast.makeText(this, "Informe um nome", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        carregarSugestoes()
    }

    private fun carregarSugestoes() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            controller.sugestoes()
        )
        autoNome.setAdapter(adapter)
    }
}