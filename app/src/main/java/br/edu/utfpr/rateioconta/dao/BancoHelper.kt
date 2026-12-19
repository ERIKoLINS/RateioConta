package br.edu.utfpr.rateioconta.dao

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class BancoHelper(context: Context) : SQLiteOpenHelper(context, "rateio.db", null, 1){
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE todasAsPessoa (id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT UNIQUE)")
        db.execSQL("CREATE TABLE pessoaParaRatear (id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT UNIQUE)")
        db.execSQL("CREATE TABLE despesas (id INTEGER PRIMARY KEY AUTOINCREMENT, valor REAL NOT NULL, compartilhada INTEGER NOT NULL, pessoa TEXT)")
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // por enquanto, não há nada a atualizar
    }
}
