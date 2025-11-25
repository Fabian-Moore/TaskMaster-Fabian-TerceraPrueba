package com.example.taskmaster;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VerActivity extends AppCompatActivity {

    private TextView txtCodigo, txtNombre, txtDescripcion;
    private Button btnEditar, btnEliminar;
    private DBHelper dbHelper;
    private int codigo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver);

        dbHelper = new DBHelper(this);

        txtCodigo = findViewById(R.id.txtCodigo);
        txtNombre = findViewById(R.id.txtNombre);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        codigo = getIntent().getIntExtra("CODIGO", -1);
        if (codigo == -1) {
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
            int filas = dbHelper.deleteEstudiante(codigo);
            if (filas > 0) {
                Toast.makeText(this, "Registro eliminado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show();
            }
            // Cerramos VerActivity para volver a ListarActivity
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Por si se editó y volvemos acá, recargamos la info
        cargarDatos();
    }

    private void cargarDatos() {
        Task task = dbHelper.getEstudianteById(codigo);
        if (task == null) {
            Toast.makeText(this, "Registro no encontrado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        txtCodigo.setText("Código: " + task.getId());
        txtNombre.setText("Nombre: " + task.getTitle());
        txtDescripcion.setText("Descripción: " + task.getDescription());
    }
}
