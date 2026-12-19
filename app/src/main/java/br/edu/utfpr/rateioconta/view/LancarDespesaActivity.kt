    package br.edu.utfpr.rateioconta.view

    import android.os.Bundle
    import android.widget.ArrayAdapter
    import android.widget.Button
    import android.widget.CheckBox
    import android.widget.EditText
    import android.widget.Spinner
    import android.widget.Toast
    import androidx.activity.enableEdgeToEdge
    import androidx.appcompat.app.AppCompatActivity
    import androidx.core.view.ViewCompat
    import androidx.core.view.WindowInsetsCompat
    import br.edu.utfpr.rateioconta.R
    import br.edu.utfpr.rateioconta.controller.DespesaController
    import br.edu.utfpr.rateioconta.controller.PessoaController

    class LancarDespesaActivity : AppCompatActivity() {

        private lateinit var pessoaController: PessoaController
        private lateinit var spnQuemPaga: Spinner

        private lateinit var chkCompartilhada: CheckBox
        private lateinit var despesaController: DespesaController
        private lateinit var edtValor: EditText

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContentView(R.layout.activity_lancar_despesa)
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
            pessoaController = PessoaController(this)
            spnQuemPaga = findViewById(R.id.spnQuemPaga)
            despesaController = DespesaController(this)
            edtValor = findViewById(R.id.edtValor)
            chkCompartilhada = findViewById(R.id.chkCompartilhada)
            chkCompartilhada.setOnCheckedChangeListener { _, isChecked ->
                spnQuemPaga.isEnabled = !isChecked
            }
            findViewById<Button>(R.id.btnAdicionarDespesa).setOnClickListener {
                val valorTexto = edtValor.text.toString()
                val compartilhada = chkCompartilhada.isChecked
                val pessoa = spnQuemPaga.selectedItem?.toString()

                if (despesaController.adicionar(valorTexto, compartilhada, pessoa)) {
                        Toast.makeText(this, "Despesa cadastrada!", Toast.LENGTH_SHORT).show()
                        edtValor.text.clear()
                        chkCompartilhada.isChecked = false
                } else {
                    Toast.makeText(this, "Verifique o valor e quem paga", Toast.LENGTH_SHORT).show()
                }
            }

        }

        private fun carregarPessoas() {
            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_dropdown_item_1line,
                pessoaController.participantes()
            )
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spnQuemPaga.setAdapter(adapter)
        }

        override fun onResume() {
            super.onResume()
            carregarPessoas()
        }

    }