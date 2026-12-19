package br.edu.utfpr.rateioconta.controller

import android.content.Context
import br.edu.utfpr.rateioconta.dao.BancoHelper
import br.edu.utfpr.rateioconta.dao.PessoaDao
import br.edu.utfpr.rateioconta.model.Pessoa

class PessoaController(context: Context) {
    private val dao = PessoaDao(BancoHelper(context.applicationContext))

    fun cadastrar(nome: String): Boolean {
        val pessoa = Pessoa(nome = nome.trim())
        if (pessoa.nome.isEmpty()) {
            return false
        }
        dao.inserirEmTodas(pessoa)
        dao.inserirParaRatear(pessoa)
        return true
    }

    fun sugestoes(): List<String> {
        return dao.listarTodas().map { it.nome }
    }

    fun participantes(): List<String> {
        return dao.listarParaRatear().map { it.nome }
    }
}