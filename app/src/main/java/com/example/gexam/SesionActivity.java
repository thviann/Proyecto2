package com.example.gexam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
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

public class SesionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sesion);

        EditText txtNom = findViewById(R.id.editTextLoginUsuario);
        EditText txtPass = findViewById(R.id.editTextLoginPassword);
        Button btn1 = findViewById(R.id.buttonIniciarSesion);
        TextView txtRegistro = findViewById(R.id.textViewIrRegistro);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String matricula = txtNom.getText().toString();
                String password = txtPass.getText().toString();

                if (!matricula.isEmpty() && !password.isEmpty()) {
                    validarLogin(matricula, password);
                } else {
                    Toast.makeText(SesionActivity.this, "Por favor, llena los campos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        txtRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SesionActivity.this, RegistroActivity.class);
                startActivity(intent);
            }
        });
    }

    private void validarLogin(final String matricula, final String password) {
        String url = "http://10.0.2.2/gexam/login.php";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        if(response.trim().equals("Login exitoso")) {
                            Toast.makeText(SesionActivity.this, "¡Bienvenido a GEXAM!", Toast.LENGTH_SHORT).show();

                            // AHORA SALTAMOS A LA PANTALLA 'InicioActivity' DE VIANNEY
                            Intent intent = new Intent(SesionActivity.this, InicioActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(SesionActivity.this, "Matrícula o contraseña incorrecta", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(SesionActivity.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> parametros = new HashMap<>();
                parametros.put("matricula", matricula);
                parametros.put("password", password);
                return parametros;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }
}