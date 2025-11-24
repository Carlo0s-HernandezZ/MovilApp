/*
 * Esta actividad es el punto inicial de carga de la aplicación. Muestra una interfaz de bienvenida
 * durante un tiempo predefinido (2 segundos) y luego redirige al usuario a la actividad de inicio
 * de sesión (LoginActivity).
 * */
package com.carloscode.gestorcam.activities;

// Importaciones necesarias
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.carloscode.gestorcam.R;

public class MainActivity extends AppCompatActivity {

    /**
     * @brief Método de ciclo de vida llamado cuando la actividad es creada por primera vez.
     *
     * 1. Establece el layout de splash screen (`activity_splash.xml`).
     * 2. Oculta la ActionBar (si existe) para una presentación limpia.
     * 3. Configura un temporizador (Handler) para crear un retraso de 2000 ms (2 segundos).
     * 4. Al cumplirse el tiempo, inicia la {@link LoginActivity} y llama a {@code finish()} para cerrar esta actividad.
     *
     * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Cargamos el layout 'activity_splash.xml'
        setContentView(R.layout.activity_splash);

        // 2. Ocultamos la barra de acción
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // 3. Añadimos el código del Handler (el temporizador de 2 segundos)
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Este código se ejecuta después de 2 segundos

                // 4. Iniciar la LoginActivity
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);

                // 5. Cerrar esta actividad (MainActivity)
                finish();
            }
        }, 2000); // 2000 milisegundos = 2 segundos
    }
}