package com.example.ac_bd_1111;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBSalar extends SQLiteOpenHelper {

    public DBSalar(@Nullable Context context) {
        super(context, "Salar.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE roles(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT UNIQUE NOT NULL," +
                "descripcion TEXT)");
        db.execSQL("CREATE TABLE usuarios(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT," +
                "apellido TEXT," +
                "correo TEXT UNIQUE," +
                "contraseña TEXT, " +
                "telefono TEXT," +
                "fecha_nac TEXT," +
                "verificado INTEGER DEFAULT 0," +
                "id_rol INTEGER," +
                "FOREIGN KEY(id_rol) REFERENCES roles(id))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }

    public boolean insertarRol(String nombre, String descripcion) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nombre", nombre);
        v.put("descripcion", descripcion);
        long r = db.insert("roles", null, v);
        return r != -1;
    }

    public boolean actualizarRol(int id, String nombre, String descripcion) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("nombre", nombre);
        v.put("descripcion", descripcion);
        int rows = db.update("roles", v, "id=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean eliminarRol(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete("roles", "id=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public ArrayList<Rol> obtenerRoles() {
        ArrayList<Rol> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, nombre, descripcion FROM roles ORDER BY id DESC", null);
        if (c.moveToFirst()) {
            do {
                lista.add(new Rol(c.getInt(0), c.getString(1), c.getString(2)));
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }
}
