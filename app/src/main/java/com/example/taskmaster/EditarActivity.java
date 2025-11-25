package com.example.taskmaster;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditarActivity extends AppCompatActivity {

    private TextView txtCodigoEditar;
    private EditText edtNombreEditar, edtDescripcionEditar;
    private Button btnGuardarCambios;
    private DBHelper dbHelper;
    private int codigo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        dbHelper = new DBHelper(this);

        txtCodigoEditar = findViewById(R.id.txtCodigoEditar);
        edtNombreEditar = findViewById(R.id.edtNombreEditar);
        edtDescripcionEditar = findViewById(R.id.edtDescripcionEditar);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambios);

        codigo = getIntent().getIntExtra("CODIGO", -1);
        if (codigo == -1) {
            Toast.makeText(this, "Código no válido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Task task = dbHelper.getEstudianteById(codigo);
        if (task == null) {
            Toast.makeText(this, "Registro no encontrado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        txtCodigoEditar.setText("Código: " + task.getId());
        edtNombreEditar.setText(task.getTitle());
        edtDescripcionEditar.setText(task.getDescription());

        btnGuardarCambios.setOnClickListener(v -> guardarCambios());
    }

    private void guardarCambios() {
        String nombre = edtNombreEditar.getText().toString().trim();
        String descripcion = edtDescripcionEditar.getText().toString().trim();

        if (nombre.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int filas = dbHelper.updateEstudiante(codigo, nombre, descripcion);

        if (filas > 0) {
            Toast.makeText(this, "Registro actualizado", Toast.LENGTH_SHORT).show();
            finish(); // volvemos a VerActivity
        } else {
            Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show();
        }
    }
}
