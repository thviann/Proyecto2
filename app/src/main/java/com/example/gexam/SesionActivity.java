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

public class SesionActivity extends AppCompatActivity {

    EditText txtNom;
    EditText txtPass;

    Button btn1;

    TextView irRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.sesion);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        // REFERENCIAS
        txtNom = findViewById(R.id.editTextLoginUsuario);
        txtPass = findViewById(R.id.editTextLoginPassword);

        btn1 = findViewById(R.id.buttonIniciarSesion);

        irRegistro = findViewById(R.id.textViewIrRegistro);

        // BOTON INICIAR SESION
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String user = txtNom.getText().toString().trim();
                String pass = txtPass.getText().toString().trim();

                // VALIDAR CAMPOS VACIOS
                if(user.isEmpty() || pass.isEmpty())
                {
                    Toast.makeText(SesionActivity.this,
                            "Completa todos los campos",
                            Toast.LENGTH_SHORT).show();

                    return;
                }

                // LOGIN DE PRUEBA
                if(user.equals("root") && pass.equals("toor"))
                {
                    Intent i = new Intent(
                            SesionActivity.this,
                            InicioActivity.class
                    );

                    startActivity(i);

                    txtNom.setText("");
                    txtPass.setText("");

                    finish();
                }
                else
                {
                    txtPass.setText("");

                    txtPass.requestFocus();

                    Toast.makeText(SesionActivity.this,
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // IR A REGISTRO
        irRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(
                        SesionActivity.this,
                        RegistroActivity.class
                );

                startActivity(i);
            }
        });
    }
}