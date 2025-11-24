/*
 * Esta actividad es el punto de entrada para la autenticación del usuario. Solicita un nombre de
 * usuario y una contraseña y, tras una validación simple (credenciales codificadas),
 * concede o deniega el acceso a la aplicación principal (HomeActivity).
 * */
package com.carloscode.gestorcam.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.carloscode.gestorcam.R;
import com.carloscode.gestorcam.activities.HomeActivity;


public class LoginActivity extends AppCompatActivity {
    private EditText etUsuario;
    private EditText etContrasena;
    private Button btnEntrar;

    /**
     * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado de la actividad.
     * @brief Método de ciclo de vida llamado cuando la actividad es creada por primera vez.
     * <p>
     * Inicializa las vistas de la interfaz de usuario (campos de texto y botón), oculta la
     * barra de acción y configura el listener para el botón de inicio de sesión. La lógica
     * de validación compara las credenciales ingresadas con valores codificados ("admin"/"ambu123").
     * Si es exitosa, inicia HomeActivity y cierra la actividad actual; si falla, muestra un Toast.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Ocultar la barra de acción
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Inicializar las vistas
        etUsuario = findViewById(R.id.etUsuario);
        etContrasena = findViewById(R.id.etContrasena);
        btnEntrar = findViewById(R.id.btnEntrar);

        // Configuración de la lógica del botón "Entrar"
        btnEntrar.setOnClickListener(v -> {
            String usuario = etUsuario.getText().toString();
            String contrasena = etContrasena.getText().toString();

            // Usuario y contraseña por defecto
            if (usuario.equals("admin") && contrasena.equals("ambu123")) {
                // Credenciales correctas -> Abrir HomeActivity
                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // Cerramos LoginActivity para que no pueda volver
            } else {
                // Error
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        });
    }

}
