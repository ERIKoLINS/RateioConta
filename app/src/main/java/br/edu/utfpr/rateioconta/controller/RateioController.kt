package br.edu.utfpr.rateioconta.controller

import android.content.Context
import br.edu.utfpr.rateioconta.dao.BancoHelper
import br.edu.utfpr.rateioconta.dao.DespesaDao
import br.edu.utfpr.rateioconta.dao.PessoaDao
import br.edu.utfpr.rateioconta.model.ItemRateio

class RateioController(context: Context) {

    private val helper = BancoHelper(context.applicationContext)
    private val pessoaDao = PessoaDao(helper)
    private val despesaDao = DespesaDao(helper)

    fun calcular(): List<ItemRateio> {
        val pessoas = pessoaDao.listarParaRatear()
        if (pessoas.isEmpty()) return emptyList()

        val cota = despesaDao.somaCompartilhadas() / pessoas.size
        val especificas = despesaDao.somaEspecificasPorPessoa()

        val resultado = mutableListOf<ItemRateio>()
        for (pessoa in pessoas) {
            if(pessoa.nome in especificas) {
                resultado.add(ItemRateio(pessoa.nome, cota + (especificas[pessoa.nome] ?: 0.0)))
            } else {
                resultado.add(ItemRateio(pessoa.nome, cota))
            }
        }
        return resultado
    }
}