package com.example.gexam;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ExamenActivity extends AppCompatActivity {

    public static final String EXTRA_MATERIA = "extra_materia";

    private static final int[] OPCIONES_CANTIDAD = {5, 10, 15, 20};

    private String materia;
    private List<Pregunta> preguntas;
    private int[] respuestasUsuario;
    private int indiceActual;

    private View panelConfiguracion;
    private View panelExamen;
    private View panelResultado;

    private TextView textMateriaSeleccionada;
    private Spinner spinnerCantidad;
    private TextView textProgreso;
    private ProgressBar progressExamen;
    private TextView textEnunciado;
    private RadioGroup radioGroup;
    private RadioButton[] radios;
    private Button btnAnterior;
    private Button btnSiguiente;
    private TextView textCalificacion;
    private TextView textDetalleAciertos;
    private TextView textMateriaResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.examen);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainExamen), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        materia = getIntent().getStringExtra(EXTRA_MATERIA);
        if (materia == null || materia.trim().isEmpty()) {
            materia = "General";
        }

        enlazarVistas();
        configurarSpinner();
        mostrarPanel(Panel.CONFIGURACION);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (panelExamen.getVisibility() == View.VISIBLE) {
                    mostrarPanel(Panel.CONFIGURACION);
                } else if (panelResultado.getVisibility() == View.VISIBLE) {
                    mostrarPanel(Panel.CONFIGURACION);
                } else {
                    finish();
                }
            }
        });
    }

    private void enlazarVistas() {
        panelConfiguracion = findViewById(R.id.panelConfiguracion);
        panelExamen = findViewById(R.id.panelExamen);
        panelResultado = findViewById(R.id.panelResultado);

        textMateriaSeleccionada = findViewById(R.id.textMateriaSeleccionada);
        textMateriaSeleccionada.setText(materia);

        spinnerCantidad = findViewById(R.id.spinnerCantidadPreguntas);
        textProgreso = findViewById(R.id.textProgresoPregunta);
        progressExamen = findViewById(R.id.progressExamen);
        textEnunciado = findViewById(R.id.textEnunciado);
        radioGroup = findViewById(R.id.radioGroupOpciones);
        radios = new RadioButton[]{
                findViewById(R.id.radioOpcion1),
                findViewById(R.id.radioOpcion2),
                findViewById(R.id.radioOpcion3),
                findViewById(R.id.radioOpcion4)
        };
        btnAnterior = findViewById(R.id.btnAnterior);
        btnSiguiente = findViewById(R.id.btnSiguiente);
        textCalificacion = findViewById(R.id.textCalificacion);
        textDetalleAciertos = findViewById(R.id.textDetalleAciertos);
        textMateriaResultado = findViewById(R.id.textMateriaResultado);

        ImageButton btnVolver = findViewById(R.id.btnVolver);
        Button btnComenzar = findViewById(R.id.btnComenzarExamen);
        Button btnReintentar = findViewById(R.id.btnReintentar);
        Button btnVolverInicio = findViewById(R.id.btnVolverInicio);

        btnVolver.setOnClickListener(v -> finish());
        btnComenzar.setOnClickListener(v -> iniciarExamen());
        btnAnterior.setOnClickListener(v -> irPreguntaAnterior());
        btnSiguiente.setOnClickListener(v -> irPreguntaSiguiente());
        btnReintentar.setOnClickListener(v -> mostrarPanel(Panel.CONFIGURACION));
        btnVolverInicio.setOnClickListener(v -> finish());
    }

    private void configurarSpinner() {
        String[] etiquetas = new String[OPCIONES_CANTIDAD.length];
        int maxDisponible = BancoPreguntas.totalDisponibles(materia);
        for (int i = 0; i < OPCIONES_CANTIDAD.length; i++) {
            int valor = OPCIONES_CANTIDAD[i];
            if (valor > maxDisponible) {
                etiquetas[i] = valor + " (máx. " + maxDisponible + ")";
            } else {
                etiquetas[i] = String.valueOf(valor);
            }
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, etiquetas);
        spinnerCantidad.setAdapter(adapter);
    }

    private void iniciarExamen() {
        int cantidad = OPCIONES_CANTIDAD[spinnerCantidad.getSelectedItemPosition()];
        int maxDisponible = BancoPreguntas.totalDisponibles(materia);
        if (cantidad > maxDisponible) {
            cantidad = maxDisponible;
        }
        if (cantidad <= 0) {
            Toast.makeText(this, R.string.examen_sin_preguntas, Toast.LENGTH_SHORT).show();
            return;
        }

        preguntas = BancoPreguntas.obtenerPorMateria(materia, cantidad);
        respuestasUsuario = new int[preguntas.size()];
        for (int i = 0; i < respuestasUsuario.length; i++) {
            respuestasUsuario[i] = -1;
        }
        indiceActual = 0;

        mostrarPanel(Panel.EXAMEN);
        mostrarPreguntaActual();
    }

    private void mostrarPreguntaActual() {
        Pregunta pregunta = preguntas.get(indiceActual);
        int total = preguntas.size();

        textProgreso.setText(getString(R.string.examen_pregunta, indiceActual + 1, total));
        progressExamen.setProgress((int) (((indiceActual + 1f) / total) * 100));
        textEnunciado.setText(pregunta.getEnunciado());

        String[] opciones = pregunta.getOpciones();
        for (int i = 0; i < radios.length; i++) {
            if (i < opciones.length) {
                radios[i].setVisibility(View.VISIBLE);
                radios[i].setText(opciones[i]);
            } else {
                radios[i].setVisibility(View.GONE);
            }
        }

        radioGroup.clearCheck();
        int guardada = respuestasUsuario[indiceActual];
        if (guardada >= 0 && guardada < radios.length) {
            radios[guardada].setChecked(true);
        }

        btnAnterior.setEnabled(indiceActual > 0);
        btnSiguiente.setText(indiceActual == total - 1
                ? R.string.examen_finalizar
                : R.string.examen_siguiente);
    }

    private void guardarRespuestaActual() {
        int seleccion = radioGroup.getCheckedRadioButtonId();
        if (seleccion == -1) {
            respuestasUsuario[indiceActual] = -1;
            return;
        }
        for (int i = 0; i < radios.length; i++) {
            if (radios[i].getId() == seleccion) {
                respuestasUsuario[indiceActual] = i;
                break;
            }
        }
    }

    private void irPreguntaAnterior() {
        guardarRespuestaActual();
        if (indiceActual > 0) {
            indiceActual--;
            mostrarPreguntaActual();
        }
    }

    private void irPreguntaSiguiente() {
        if (radioGroup.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.examen_selecciona, Toast.LENGTH_SHORT).show();
            return;
        }
        guardarRespuestaActual();

        if (indiceActual < preguntas.size() - 1) {
            indiceActual++;
            mostrarPreguntaActual();
        } else {
            mostrarResultado();
        }
    }

    private void mostrarResultado() {
        int correctas = 0;
        for (int i = 0; i < preguntas.size(); i++) {
            if (respuestasUsuario[i] == preguntas.get(i).getIndiceCorrecto()) {
                correctas++;
            }
        }

        int total = preguntas.size();
        int porcentaje = total == 0 ? 0 : Math.round((correctas * 100f) / total);

        textMateriaResultado.setText(materia);
        textCalificacion.setText(getString(R.string.examen_porcentaje, porcentaje));
        textDetalleAciertos.setText(getString(R.string.examen_aciertos, correctas, total));

        mostrarPanel(Panel.RESULTADO);
    }

    private void mostrarPanel(Panel panel) {
        panelConfiguracion.setVisibility(panel == Panel.CONFIGURACION ? View.VISIBLE : View.GONE);
        panelExamen.setVisibility(panel == Panel.EXAMEN ? View.VISIBLE : View.GONE);
        panelResultado.setVisibility(panel == Panel.RESULTADO ? View.VISIBLE : View.GONE);
    }

    private enum Panel {
        CONFIGURACION, EXAMEN, RESULTADO
    }
}
