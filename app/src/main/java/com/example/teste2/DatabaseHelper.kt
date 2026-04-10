package com.example.teste2
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "MeuBanco.db"
        private const val DATABASE_VERSION = 2
        const val TABLE_NAME = "Usuarios"
        const val COL_ID = "id"
        const val COL_NOME = "nome"
        const val COL_EMAIL = "email"
        const val COL_SENHA = "senha"
    }

    // Chamado na primeira vez que o banco é acessado
    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = "CREATE TABLE $TABLE_NAME ($COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, $COL_NOME TEXT, $COL_EMAIL TEXT, $COL_SENHA TEXT)"
        db?.execSQL(createTable)
    }

    // Chamado quando a versão do banco muda
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }
}