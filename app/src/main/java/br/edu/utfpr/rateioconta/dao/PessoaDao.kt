package br.edu.utfpr.rateioconta.dao

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import br.edu.utfpr.rateioconta.model.Pessoa

class PessoaDao(private val helper: BancoHelper) {

    fun inserirEmTodas(pessoa: Pessoa) {
        val valores = ContentValues()
        valores.put("nome", pessoa.nome)
        helper.writableDatabase.insertWithOnConflict(
            "todasAsPessoa", null, valores, SQLiteDatabase.CONFLICT_IGNORE
        )
    }

    fun inserirParaRatear(pessoa: Pessoa) {
        val valores = ContentValues()
        valores.put("nome", pessoa.nome)
        helper.writableDatabase.insertWithOnConflict(
            "pessoaParaRatear", null, valores, SQLiteDatabase.CONFLICT_IGNORE
        )
    }

    fun listarTodas(): List<Pessoa> {
        val lista = mutableListOf<Pessoa>()

        val cursor = helper.readableDatabase.query(
            "todasAsPessoa",
            arrayOf("id", "nome"),
            null, null, null, null, "nome"
        )

        while (cursor.moveToNext()) {
            val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
            val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
            lista.add(Pessoa(id, nome))
        }
        cursor.close()
        return lista
    }

    fun listarParaRatear(): List<Pessoa> {
        val lista = mutableListOf<Pessoa>()

        val cursor = helper.readableDatabase.query(
            "pessoaParaRatear",
            arrayOf("id", "nome"),
            null, null, null, null, "nome"
        )

        while (cursor.moveToNext()) {
            val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
            val nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
            lista.add(Pessoa(id, nome))
        }
        cursor.close()
        return lista
    }
}
