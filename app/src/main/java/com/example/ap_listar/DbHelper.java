package com.example.ap_listar;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {

    public DbHelper (@Nullable Context context){
        super(context,"Salar.db",null,2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("Create Table roles(" + "id INTEGER Primary Key Autoincrement, " +
                "nombre Text Unique Not Null," +
                "descripcion TEXT)");

        db.execSQL("Create Table usuarios(" +
                "id integer Primary Key Autoincrement, " +
                "nombre TEXT, " +
                "apellid TEXT, " +
                "correo TEXT unique, " +
                "contrasena TEXT, " +
                ""
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
