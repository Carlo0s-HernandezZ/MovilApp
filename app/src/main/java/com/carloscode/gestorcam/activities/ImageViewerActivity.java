/**
 * Esta actividad recibe una URI de imagen a través de un Intent, la carga de forma
 * asíncrona utilizando la librería Glide y la muestra en un modo inmersivo (pantalla completa)
 * para una mejor experiencia de visualización.
 */

package com.carloscode.gestorcam.activities;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.carloscode.gestorcam.R;

public class ImageViewerActivity extends AppCompatActivity {

    /**
     * @brief Método de ciclo de vida llamado cuando la actividad es creada por primera vez.
     *
     * Inicializa las vistas, configura la Toolbar, recupera la URI de la imagen pasada
     * por el Intent, la carga en el ImageView con Glide y activa el modo de pantalla
     * completa inmersivo.
     *
     * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_viewer);

        Toolbar toolbar = findViewById(R.id.image_viewer_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            // Habilita la flecha de "Atrás"
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle(""); // Opcional: quitar título si solo quieres la flecha
        }

        ImageView fullScreenImageView = findViewById(R.id.full_screen_image_view);

        // Recibir la URI de la imagen
        String imageUriString = getIntent().getStringExtra("image_uri");
        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);
            // Carga la imagen con Glide
            Glide.with(this)
                    .load(imageUri)
                    .into(fullScreenImageView);
        } else {
            // Manejar caso donde no se pasó URI
            finish();
            return;
        }

        // Para ocultar la barra de estado y navegación para una experiencia inmersiva
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
    }

    /**
     * @brief Maneja la acción de presionar el botón de navegación "Arriba" (la flecha "Atrás") en la Toolbar.
     *
     * Cierra la actividad, simulando el comportamiento del botón "Atrás" del dispositivo.
     *
     * @return true para indicar que el evento ha sido manejado.
     */
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}