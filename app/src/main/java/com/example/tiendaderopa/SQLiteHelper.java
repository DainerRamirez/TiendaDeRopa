package com.example.tiendaderopa;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;

public class SQLiteHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TiendaDeRopa.db";
    private static final int DATABASE_VERSION = 2; // Incrementado para forzar recreación

    public SQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla de usuarios
        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "usuario TEXT NOT NULL, " +
                "contrasena TEXT NOT NULL)");

        ContentValues user = new ContentValues();
        user.put("usuario", "admin");
        user.put("contrasena", "1234");
        db.insert("usuarios", null, user);

        // Tabla unificada de ropa
        db.execSQL("CREATE TABLE ropa (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "precio INTEGER NOT NULL, " +
                "imagen INTEGER NOT NULL)");

        insertarProducto(db, "Camisa", 45000, R.drawable.camisa);
        insertarProducto(db, "Pantalón", 75000, R.drawable.pantalon);
        insertarProducto(db, "Chaqueta", 120000, R.drawable.chaqueta);
    }

    private void insertarProducto(SQLiteDatabase db, String nombre, int precio, int imagen) {
        ContentValues producto = new ContentValues();
        producto.put("nombre", nombre);
        producto.put("precio", precio);
        producto.put("imagen", imagen);
        db.insert("ropa", null, producto);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS ropa");
        onCreate(db);
    }

    // Metodo agregado para validar usuario
    public boolean validarUsuario(String usuario, String contrasena) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE usuario=? AND contrasena=?",
                new String[]{usuario, contrasena});
        boolean existe = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return existe;
    }
}

