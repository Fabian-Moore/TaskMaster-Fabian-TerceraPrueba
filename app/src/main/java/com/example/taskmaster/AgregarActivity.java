package com.example.taskmaster;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class AgregarActivity extends AppCompatActivity {

    private EditText edtNombre, edtDescripcion;
    private Button btnGuardar;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        db = FirebaseFirestore.getInstance();

        edtNombre = findViewById(R.id.edtNombre);
        edtDescripcion = findViewById(R.id.edtDescripcion);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(v -> guardarEstudiante());
    }

    private void guardarEstudiante() {
        String nombre = edtNombre.getText().toString().trim();
        String descripcion = edtDescripcion.getText().toString().trim();

        if (nombre.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Deshabilitamos el botón para evitar toques repetidos
        btnGuardar.setEnabled(false);
        Toast.makeText(this, "Guardando en Firebase...", Toast.LENGTH_SHORT).show();

        Task task = new Task(nombre, descripcion);

        db.collection("estudiantes")
                .add(task)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(
                            AgregarActivity.this,
                            "Guardado OK (ID: " + documentReference.getId() + ")",
                            Toast.LENGTH_SHORT
                    ).show();
                    finish(); // volvemos a ListarActivity
                })
                .addOnFailureListener(e -> {
                    btnGuardar.setEnabled(true);
                    Toast.makeText(
                            AgregarActivity.this,
                            "Error al guardar: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
    }
}
