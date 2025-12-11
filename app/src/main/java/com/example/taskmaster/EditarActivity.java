package com.example.taskmaster;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class EditarActivity extends AppCompatActivity {

    private TextView txtCodigoEditar;
    private EditText edtNombreEditar, edtDescripcionEditar;
    private Button btnGuardarCambios;
    private FirebaseFirestore db;
    private String codigo;   // ID del documento en Firestore

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        db = FirebaseFirestore.getInstance();

        txtCodigoEditar = findViewById(R.id.txtCodigoEditar);
        edtNombreEditar = findViewById(R.id.edtNombreEditar);
        edtDescripcionEditar = findViewById(R.id.edtDescripcionEditar);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambios);

        // ID del documento que viene desde VerActivity
        codigo = getIntent().getStringExtra("CODIGO");
        if (codigo == null || codigo.isEmpty()) {
            Toast.makeText(this, "Código no válido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Cargar datos actuales desde Firestore
        db.collection("estudiantes")
                .document(codigo)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (!documentSnapshot.exists()) {
                        Toast.makeText(
                                EditarActivity.this,
                                "Registro no encontrado",
                                Toast.LENGTH_SHORT
                        ).show();
                        finish();
                        return;
                    }

                    Task task = documentSnapshot.toObject(Task.class);
                    if (task != null) {
                        task.setId(documentSnapshot.getId());
                        txtCodigoEditar.setText("Código: " + task.getId());
                        edtNombreEditar.setText(task.getTitle());
                        edtDescripcionEditar.setText(task.getDescription());
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(
                            EditarActivity.this,
                            "Error al cargar: " + e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();
                    finish();
                });

        btnGuardarCambios.setOnClickListener(v -> guardarCambios());
    }

    private void guardarCambios() {
        String nombre = edtNombreEditar.getText().toString().trim();
        String descripcion = edtDescripcionEditar.getText().toString().trim();

        if (nombre.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        db.collection("estudiantes")
                .document(codigo)
                .update(
                        "title", nombre,
                        "description", descripcion
                )
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(
                            EditarActivity.this,
                            "Registro actualizado",
                            Toast.LENGTH_SHORT
                    ).show();
                    finish();  // vuelve a VerActivity
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(
                            EditarActivity.this,
                            "Error al actualizar: " + e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();
                });
    }
}
