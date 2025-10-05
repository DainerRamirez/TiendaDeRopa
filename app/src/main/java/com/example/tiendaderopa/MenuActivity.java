package com.example.tiendaderopa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnCatalogo, btnInventario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnCatalogo = findViewById(R.id.btnCatalogo);
        btnInventario = findViewById(R.id.btnInventario);

        btnCatalogo.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, CatalogoActivity.class);
            startActivity(intent);
        });

        btnInventario.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, InventarioActivity.class);
            startActivity(intent);
        });
    }
}