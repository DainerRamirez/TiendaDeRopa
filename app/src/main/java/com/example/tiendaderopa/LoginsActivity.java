package com.example.tiendaderopa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginsActivity extends AppCompatActivity {

    EditText etUsuario, etContrasena;
    Button btnLogin;
    SQLiteHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logins);

        etUsuario = findViewById(R.id.etUsuario);
        etContrasena = findViewById(R.id.etContrasena);
        btnLogin = findViewById(R.id.btnLogin);

        // Instancia correctamente creada
        dbHelper = new SQLiteHelper(LoginsActivity.this);

        btnLogin.setOnClickListener(v -> {
            String usuario = etUsuario.getText().toString().trim();
            String contrasena = etContrasena.getText().toString().trim();

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                Toast.makeText(LoginsActivity.this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Metodo validado correctamente
            boolean acceso = dbHelper.validarUsuario(usuario, contrasena);

            if (acceso) {
                Toast.makeText(LoginsActivity.this, "Acceso correcto", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(LoginsActivity.this, MenuActivity.class));
                finish();
            } else {
                Toast.makeText(LoginsActivity.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
