package br.edu.utfpr.rateioconta.controller

import android.content.Context
import br.edu.utfpr.rateioconta.dao.BancoHelper
import br.edu.utfpr.rateioconta.dao.DespesaDao
import br.edu.utfpr.rateioconta.model.Despesa

class DespesaController(context: Context) {
    private val dao = DespesaDao(BancoHelper(context.applicationContext))

    fun adicionar (valorTexto: String, compartilhada: Boolean, pessoa: String?): Boolean {
        val valor = valorTexto.replace(",", ".").toDoubleOrNull()
        if (valor == null) {
            return false
        }
        if (valor <= 0) {
            return false
        }
        if (!compartilhada && pessoa.isNullOrBlank()) {
            return false
        }

        val despesa = Despesa(
            valor = valor,
            compartilhada = compartilhada,
            pessoa = if (compartilhada) null else pessoa
        )

        dao.inserir(despesa)
        return true
    }
}