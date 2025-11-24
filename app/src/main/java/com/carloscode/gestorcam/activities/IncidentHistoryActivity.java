/**
 * Esta actividad carga todas las imágenes relevantes del almacenamiento del dispositivo,
 * junto con su fecha y descripción asociada (obtenida a través de DescriptionManager),
 * y las presenta en una lista vertical utilizando un RecyclerView.
 */
package com.carloscode.gestorcam.activities;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.carloscode.gestorcam.R;
import com.carloscode.gestorcam.models.IncidentPhoto;
import com.carloscode.gestorcam.utils.DescriptionManager;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class IncidentHistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;
    private IncidentHistoryAdapter adapter;
    private List<IncidentPhoto> photoList = new ArrayList<>();

    /**
     * @brief Método de ciclo de vida llamado cuando la actividad es creada por primera vez.
     *
     * Inicializa las vistas, configura la Toolbar, el RecyclerView y su adaptador,
     * y llama a la función para cargar las fotos.
     *
     * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incident_history);

        Toolbar toolbar = findViewById(R.id.history_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            // Habilita la flecha de "Atrás"
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        rvHistory = findViewById(R.id.rv_full_history);
        // Configura el RecyclerView para mostrar los elementos en una lista vertical
        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        adapter = new IncidentHistoryAdapter(this, photoList);
        rvHistory.setAdapter(adapter);

        // Inicia el proceso de carga de fotos
        loadPhotosFromGallery();
    }

    /**
     * @brief Carga las fotos de incidentes desde la galería del dispositivo.
     *
     * Consulta el MediaStore de Android para obtener el ID, la fecha y el nombre del archivo.
     * Utiliza DescriptionManager para obtener la descripción asociada a cada foto.
     * Actualiza la lista interna (photoList) y notifica al adaptador.
     */
    private void loadPhotosFromGallery() {
        photoList.clear();

        // Pedimos ID, FECHA y NOMBRE DEL ARCHIVO (para buscar la descripción)
        String[] projection = {
                MediaStore.Images.Media._ID,
                MediaStore.Images.Media.DATE_ADDED,
                MediaStore.Images.Media.DISPLAY_NAME
        };
        // Ordena los resultados por fecha de adición, del más nuevo al más antiguo
        String sortOrder = MediaStore.Images.Media.DATE_ADDED + " DESC";

        try (Cursor cursor = getContentResolver().query(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                projection,
                null, null, sortOrder)) {

            if (cursor != null) {
                int idCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID);
                int dateCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATE_ADDED);
                int nameCol = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DISPLAY_NAME);

                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

                while (cursor.moveToNext()) {
                    long id = cursor.getLong(idCol);
                    // Construye la URI completa para el archivo
                    Uri uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id);

                    long dateAdded = cursor.getLong(dateCol);
                    // Convierte la fecha de segundos a milisegundos y luego a String
                    String dateStr = sdf.format(new Date(dateAdded * 1000));

                    // Obtenemos el nombre del archivo para buscar la descripción guardada
                    String fileName = cursor.getString(nameCol);
                    String description = DescriptionManager.getDescription(this, fileName);

                    // Añade el objeto a la lista
                    photoList.add(new IncidentPhoto(uri, dateStr, description));
                }
                // Notifica al adaptador que los datos han cambiado
                adapter.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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