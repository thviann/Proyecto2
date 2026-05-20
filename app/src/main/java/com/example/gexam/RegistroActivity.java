package com.example.gexam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistroActivity extends AppCompatActivity {

    EditText txtNombre;
    EditText txtMatricula;
    EditText txtPassword;
    EditText txtConfirmar;

    Button btnRegistrar;

    TextView txtIrLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.registro);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNombre = findViewById(R.id.editTextNombre);
        txtMatricula = findViewById(R.id.editTextUsuario);
        txtPassword = findViewById(R.id.editTextPassword);
        txtConfirmar = findViewById(R.id.editTextConfirmarPassword);

        btnRegistrar = findViewById(R.id.button);

        txtIrLogin = findViewById(R.id.textViewIrLogin);

        // BOTÓN REGISTRAR
        btnRegistrar.setOnClickListener(v -> {

            String nombre = txtNombre.getText().toString().trim();
            String matricula = txtMatricula.getText().toString().trim();
            String password = txtPassword.getText().toString().trim();
            String confirmar = txtConfirmar.getText().toString().trim();

            // VALIDACIONES
            if(nombre.isEmpty() ||
                    matricula.isEmpty() ||
                    password.isEmpty() ||
                    confirmar.isEmpty())
            {
                Toast.makeText(
                        RegistroActivity.this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!password.equals(confirmar))
            {
                Toast.makeText(
                        RegistroActivity.this,
                        "Las contraseñas no coinciden",
                        Toast.LENGTH_SHORT
                ).show();

                txtPassword.setText("");
                txtConfirmar.setText("");
                txtPassword.requestFocus();

                return;
            }

            Toast.makeText(
                    RegistroActivity.this,
                    "Registro exitoso",
                    Toast.LENGTH_SHORT
            ).show();

            // LIMPIAR CAMPOS
            txtNombre.setText("");
            txtMatricula.setText("");
            txtPassword.setText("");
            txtConfirmar.setText("");

            // IR A InicioActivity
            Intent i = new Intent(
                    RegistroActivity.this,
                    InicioActivity.class
            );

            startActivity(i);
            finish();
        });

        // IR A LOGIN
        txtIrLogin.setOnClickListener(v -> {

            Intent i = new Intent(
                    RegistroActivity.this,
                    SesionActivity.class
            );

            startActivity(i);
            finish();
        });
    }
}