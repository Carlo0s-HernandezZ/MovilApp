/**
 * Esta actividad proporciona una interfaz de cámara a pantalla completa, gestiona el ciclo de vida
 * de la cámara, permite al usuario tomar una foto y devuelve la URI de la imagen capturada
 * a la actividad que la invocó.
 */

package com.carloscode.gestorcam.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;

import com.carloscode.gestorcam.R;
import com.google.common.util.concurrent.ListenableFuture;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CustomCameraActivity extends AppCompatActivity {

    private ImageCapture imageCapture;
    private ExecutorService cameraExecutor;
    private PreviewView viewFinder;

    /**
     * @brief Método de ciclo de vida llamado cuando la actividad es creada por primera vez.
     *
     * Inicializa la vista, oculta la ActionBar, obtiene las referencias de los
     * componentes de UI, inicia la cámara (`startCamera()`) y configura el
     * listener para el botón de captura.
     *
     * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado de la actividad.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_camera);

        // Ocultar ActionBar para pantalla completa
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        viewFinder = findViewById(R.id.viewFinder);
        ImageButton captureButton = findViewById(R.id.camera_capture_button);

        // Iniciar la cámara
        startCamera();

        // Listener del botón de disparo
        captureButton.setOnClickListener(v -> takePhoto());

        // Inicializa el servicio ejecutor para tareas de cámara
        cameraExecutor = Executors.newSingleThreadExecutor();
    }

    /**
     * @brief Inicializa y arranca la cámara utilizando la librería CameraX.
     *
     * Este método configura el proveedor de la cámara, la vista previa (`Preview`),
     * la capacidad de captura de imagen (`ImageCapture`) y vincula estos casos de
     * uso al ciclo de vida de la actividad, seleccionando la cámara trasera.
     */
    private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(this);

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                // Configurar Vista Previa
                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(viewFinder.getSurfaceProvider());

                // Configurar Captura de Imagen
                imageCapture = new ImageCapture.Builder().build();

                // Seleccionar cámara trasera
                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

                // Unbind y Bind al ciclo de vida
                cameraProvider.unbindAll();
                cameraProvider.bindToLifecycle(
                        this, cameraSelector, preview, imageCapture);

            } catch (ExecutionException | InterruptedException e) {
                Log.e("CameraX", "Error al iniciar cámara", e);
            }
        }, ContextCompat.getMainExecutor(this));
    }

    /**
     * @brief Ejecuta el proceso de toma de fotografía.
     *
     * Crea un archivo temporal para guardar la imagen, configura las opciones de
     * salida y llama al método `takePicture` de CameraX. Si la captura es exitosa,
     * se devuelve la URI de la imagen a la actividad llamadora y se cierra la
     * actividad.
     */
    private void takePhoto() {
        if (imageCapture == null) return;

        // Crear archivo temporal para guardar la foto cruda
        String filename = "TEMP_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)
                .format(System.currentTimeMillis()) + ".jpg";
        File photoFile = new File(getExternalFilesDir(null), filename);

        ImageCapture.OutputFileOptions outputOptions =
                new ImageCapture.OutputFileOptions.Builder(photoFile).build();

        imageCapture.takePicture(
                outputOptions,
                ContextCompat.getMainExecutor(this),
                new ImageCapture.OnImageSavedCallback() {
                    /**
                     * @brief Callback ejecutado cuando la imagen ha sido guardada exitosamente.
                     *
                     * @param outputFileResults Contiene la ubicación y metadatos del archivo guardado.
                     */
                    @Override
                    public void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults) {
                        // La foto se tomó con éxito.
                        Uri savedUri = Uri.fromFile(photoFile);

                        // Devolvemos el URI a la actividad anterior (Resultado: OK)
                        Intent resultIntent = new Intent();
                        resultIntent.setData(savedUri);
                        setResult(RESULT_OK, resultIntent);
                        finish();
                    }

                    /**
                     * @brief Callback ejecutado si ocurre un error durante la captura de imagen.
                     *
                     * Muestra un error en el log y un mensaje Toast al usuario.
                     *
                     * @param exception La excepción que describe el error de captura.
                     */
                    @Override
                    public void onError(@NonNull ImageCaptureException exception) {
                        Log.e("CameraX", "Falló la captura: " + exception.getMessage(), exception);
                        Toast.makeText(getBaseContext(), "Error al capturar", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    /**
     * @brief Método de ciclo de vida llamado justo antes de que la actividad sea destruida.
     *
     * Se encarga de apagar el ExecutorService para liberar los recursos del hilo de la cámara
     * y prevenir fugas de memoria.
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        cameraExecutor.shutdown();
    }
}