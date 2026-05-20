package com.example.gexam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class InicioActivity extends AppCompatActivity implements MateriaAdapter.OnMateriaListener {

    private final ArrayList<String> materias = new ArrayList<>();
    private MateriaAdapter adapter;
    private TextView textMateriasVacia;
    private EditText editNuevaMateria;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.inicio);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        materias.add("Matemáticas");
        materias.add("Historia");
        materias.add("Ciencias");

        textMateriasVacia = findViewById(R.id.textMateriasVacia);
        editNuevaMateria = findViewById(R.id.editTextNuevaMateria);
        Button btnAgregar = findViewById(R.id.btnAgregarMateria);
        RecyclerView recyclerMaterias = findViewById(R.id.recyclerMaterias);

        adapter = new MateriaAdapter(materias, this);
        recyclerMaterias.setLayoutManager(new LinearLayoutManager(this));
        recyclerMaterias.setAdapter(adapter);

        btnAgregar.setOnClickListener(v -> agregarMateria());
        actualizarEstadoVacio();
    }

    private void agregarMateria() {
        String nombre = editNuevaMateria.getText().toString().trim();
        if (nombre.isEmpty()) {
            editNuevaMateria.setError(getString(R.string.materias_hint));
            return;
        }
        for (String m : materias) {
            if (m.equalsIgnoreCase(nombre)) {
                Toast.makeText(this, R.string.materias_duplicada, Toast.LENGTH_SHORT).show();
                return;
            }
        }
        adapter.agregar(nombre);
        editNuevaMateria.setText("");
        actualizarEstadoVacio();
    }

    private void actualizarEstadoVacio() {
        boolean vacia = materias.isEmpty();
        textMateriasVacia.setVisibility(vacia ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onMateriaClick(String nombre) {
        Intent intent = new Intent(this, ExamenActivity.class);
        intent.putExtra(ExamenActivity.EXTRA_MATERIA, nombre);
        startActivity(intent);
    }

    @Override
    public void onMateriaEliminar(int position) {
        adapter.eliminar(position);
        actualizarEstadoVacio();
        Toast.makeText(this, R.string.materias_eliminada, Toast.LENGTH_SHORT).show();
    }
}
