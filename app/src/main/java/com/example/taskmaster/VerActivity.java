package com.example.taskmaster;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class VerActivity extends AppCompatActivity {

    private TextView txtCodigo, txtNombre, txtDescripcion;
    private Button btnEditar, btnEliminar;
    private FirebaseFirestore db;
    private String codigo;   // ID del documento en Firestore

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver);

        db = FirebaseFirestore.getInstance();

        txtCodigo = findViewById(R.id.txtCodigo);
        txtNombre = findViewById(R.id.txtNombre);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        codigo = getIntent().getStringExtra("CODIGO");
        if (codigo == null || codigo.isEmpty()) {
            Toast.makeText(this, "Código no válido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        cargarDatos();

        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(VerActivity.this, EditarActivity.class);
            intent.putExtra("CODIGO", codigo);
            startActivity(intent);
        });

        btnEliminar.setOnClickListener(v -> {
            db.collection("estudiantes")
                    .document(codigo)
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(
                                VerActivity.this,
                                "Registro eliminado",
                                Toast.LENGTH_SHORT
                        ).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(
                                VerActivity.this,
                                "Error al eliminar: " + e.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();
                    });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }

    private void cargarDatos() {
        db.collection("estudiantes")
                .document(codigo)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (!documentSnapshot.exists()) {
                        Toast.makeText(
                                VerActivity.this,
                                "Registro no encontrado",
                                Toast.LENGTH_SHORT
                        ).show();
                        finish();
                        return;
                    }

                    Task task = documentSnapshot.toObject(Task.class);
                    if (task != null) {
                        task.setId(documentSnapshot.getId());
                        txtCodigo.setText("Código: " + task.getId());
                        txtNombre.setText("Nombre: " + task.getTitle());
                        txtDescripcion.setText("Descripción: " + task.getDescription());
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(
                            VerActivity.this,
                            "Error al cargar: " + e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();
                    finish();
                });
    }
}
