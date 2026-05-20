package com.example.gexam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import java.util.HashMap;
import java.util.Map;

public class RegistroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.registro);

        EditText etNombre = findViewById(R.id.editTextNombre);
        EditText etMatricula = findViewById(R.id.editTextUsuario);
        EditText etPassword = findViewById(R.id.editTextPassword);
        Button btnRegistrar = findViewById(R.id.button);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString();
                String matricula = etMatricula.getText().toString();
                String password = etPassword.getText().toString();

                if (!nombre.isEmpty() && !matricula.isEmpty() && !password.isEmpty()) {
                    ejecutarServicio(matricula, nombre, password);
                } else {
                    Toast.makeText(RegistroActivity.this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void ejecutarServicio(final String matricula, final String nombre, final String password) {
        String url = "http://10.0.2.2/gexam/registro.php";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(RegistroActivity.this, response, Toast.LENGTH_LONG).show();

                        // REGRESA A LA NUEVA PANTALLA DE SESIÓN DE VIANNEY
                        Intent intent = new Intent(RegistroActivity.this, SesionActivity.class);
                        startActivity(intent);
                        finish();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(RegistroActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> parametros = new HashMap<>();
                parametros.put("matricula", matricula);
                parametros.put("nombre", nombre);
                parametros.put("password", password);
                return parametros;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }
}