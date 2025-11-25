package com.example.taskmaster;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1) Crear base de datos y tabla
        DBHelper dbHelper = new DBHelper(this);
        dbHelper.getWritableDatabase(); // Esto dispara onCreate() si la BD no existe

        // 2) Esperar 5 segundos y redirigir a ListarActivity
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(MainActivity.this, ListarActivity.class);
            startActivity(intent);
            finish(); // Opcional: cerrar la pantalla de inicio
        }, 5000);
    }
}
