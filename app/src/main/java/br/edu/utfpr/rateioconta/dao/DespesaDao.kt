package br.edu.utfpr.rateioconta.dao

import android.content.ContentValues
import br.edu.utfpr.rateioconta.model.Despesa

class DespesaDao(private val helper: BancoHelper) {

    fun inserir(despesa: Despesa) {
        val valores = ContentValues()
        valores.put("valor", despesa.valor)
        valores.put("compartilhada", if (despesa.compartilhada) 1 else 0)
        valores.put("pessoa", despesa.pessoa)
        helper.writableDatabase.insert("despesas", null, valores)
    }

    fun somaCompartilhadas(): Double {
        val cursor = helper.readableDatabase.query(
            "despesas",
            arrayOf("SUM(valor)"),
            "compartilhada = ?",
            arrayOf("1"),
            null, null, null
        )
        cursor.moveToFirst()
        val soma = cursor.getDouble(0)
        cursor.close()
        return soma
    }
    fun somaEspecificasPorPessoa(): Map<String, Double> {
        val map = mutableMapOf<String, Double>()
        val cursor = helper.readableDatabase.query(
            "despesas",
            arrayOf("pessoa", "SUM(valor)"),
            "compartilhada = ?",
            arrayOf("0"),
            "pessoa", null, null
        )
        while (cursor.moveToNext()) {
            val pessoa = cursor.getString(0)
            val soma = cursor.getDouble(1)
            map[pessoa] = soma
        }
        cursor.close()
        return map
    }
}