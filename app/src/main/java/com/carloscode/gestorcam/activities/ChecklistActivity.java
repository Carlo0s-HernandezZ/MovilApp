/**
 * Esta actividad se encarga de mostrar una interfaz donde el usuario puede
 * seleccionar el estado (OK, Falla, N/A) de diferentes elementos (simulados aquí
 * con un solo Spinner) y enviar el resultado. También configura una Toolbar
 * con navegación de regreso (flecha de "Atrás").
 */

package com.carloscode.gestorcam.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.carloscode.gestorcam.R;

public class ChecklistActivity extends AppCompatActivity {

    private Spinner spinnerHerramientas;
    private Button btnEnviarChecklist;

    /**
     * @brief Método de ciclo de vida llamado cuando la actividad es creada por primera vez.
     *
     * Inicializa los componentes de la UI (Toolbar, Spinner, Button), configura la
     * Toolbar para que tenga un botón de "Atrás" y establece el listener
     * para el botón de envío.
     *
     * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checklist);

        // --- Configurar la Barra de Herramientas (Toolbar) ---
        Toolbar toolbar = findViewById(R.id.toolbar_checklist);
        setSupportActionBar(toolbar);

        // Añadir la flecha de "Atrás" en la barra de herramientas
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // --- Configurar el Spinner (Dropdown) ---
        spinnerHerramientas = findViewById(R.id.spinner_herramientas);

        String[] opciones = {"Seleccionar...", "OK", "Falla", "N/A"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, opciones);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerHerramientas.setAdapter(adapter);

        // --- Configurar el Botón de Enviar ---
        btnEnviarChecklist = findViewById(R.id.btn_enviar_checklist);
        btnEnviarChecklist.setOnClickListener(v -> {
            // Aquí iría la lógica para guardar los datos
            Toast.makeText(this, "Check List enviado", Toast.LENGTH_SHORT).show();

            // Cierra la actividad y vuelve a la pantalla Home
            finish();
        });
    }

    /**
     * @brief Maneja la acción cuando el usuario presiona el botón de navegación "Arriba" (la flecha "Atrás").
     *
     * Se llama automáticamente cuando se presiona la flecha de "Atrás" en la Toolbar.
     * Simula el comportamiento del botón "Atrás" del dispositivo, cerrando la actividad.
     *
     * @return true para indicar que el evento de navegación ha sido manejado.
     */
    @Override
    public boolean onSupportNavigateUp() {
        // Simula el comportamiento del botón "Atrás" del dispositivo
        onBackPressed();
        return true;
    }
}