package com.example.taskmaster;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Esperar 3 segundos y pasar a la lista
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(MainActivity.this, ListarActivity.class);
            startActivity(intent);
            finish();
        }, 3000);
    }
}
