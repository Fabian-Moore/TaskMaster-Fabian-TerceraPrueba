package com.example.taskmaster;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "taskmaster.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_NAME = "ESTUDIANTES";
    public static final String COL_ID = "CODIGO";
    public static final String COL_NOMBRE = "NOMBRE";
    public static final String COL_DESCRIPCION = "DESCRIPCION";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOMBRE + " VARCHAR, " +
                COL_DESCRIPCION + " VARCHAR)";
        db.execSQL(sql);

        // Datos de ejemplo (opcional)
        db.execSQL("INSERT INTO " + TABLE_NAME +
                " (" + COL_NOMBRE + ", " + COL_DESCRIPCION + ") VALUES " +
                "('Estudiar Android', 'Revisar layouts y actividades')," +
                "('Comprar pan', 'Antes de las 18:00')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ---------- MÉTODOS DE APOYO PARA EL CRUD ----------

    // Leer todos los registros
    public List<Task> getAllEstudiantes() {
        List<Task> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT " + COL_ID + ", " + COL_NOMBRE + ", " + COL_DESCRIPCION +
                        " FROM " + TABLE_NAME,
                null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String nombre = cursor.getString(1);
                String descripcion = cursor.getString(2);

                lista.add(new Task(id, nombre, descripcion));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }

    // Insertar un registro
    public long insertEstudiante(String nombre, String descripcion) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOMBRE, nombre);
        values.put(COL_DESCRIPCION, descripcion);

        long id = db.insert(TABLE_NAME, null, values);
        db.close();
        return id;
    }

    // Obtener un registro por ID
    public Task getEstudianteById(int codigo) {
        SQLiteDatabase db = this.getReadableDatabase();
        Task task = null;

        Cursor cursor = db.rawQuery(
                "SELECT " + COL_ID + ", " + COL_NOMBRE + ", " + COL_DESCRIPCION +
                        " FROM " + TABLE_NAME +
                        " WHERE " + COL_ID + " = ?",
                new String[]{String.valueOf(codigo)}
        );

        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            String nombre = cursor.getString(1);
            String descripcion = cursor.getString(2);
            task = new Task(id, nombre, descripcion);
        }

        cursor.close();
        db.close();
        return task;
    }

    // Actualizar un registro
    public int updateEstudiante(int codigo, String nombre, String descripcion) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOMBRE, nombre);
        values.put(COL_DESCRIPCION, descripcion);

        int rows = db.update(
                TABLE_NAME,
                values,
                COL_ID + " = ?",
                new String[]{String.valueOf(codigo)}
        );

        db.close();
        return rows;
    }

    // Eliminar un registro
    public int deleteEstudiante(int codigo) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(
                TABLE_NAME,
                COL_ID + " = ?",
                new String[]{String.valueOf(codigo)}
        );
        db.close();
        return rows;
    }
}
