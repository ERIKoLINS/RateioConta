package br.edu.utfpr.rateioconta.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.utfpr.rateioconta.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<Button>(R.id.btnCadastroPessoas).setOnClickListener {
            val intent = Intent(this, CadastroPessoaActivity::class.java)
            startActivity(intent)
        }
        findViewById<Button>(R.id.btnLancarDespesas).setOnClickListener {
            val intent = Intent(this, LancarDespesaActivity::class.java)
            startActivity(intent)
        }
        findViewById<Button>(R.id.btnRatearConta).setOnClickListener {
            val intent = Intent(this, RatearContaActivity::class.java)
            startActivity(intent)
        }
    }
}