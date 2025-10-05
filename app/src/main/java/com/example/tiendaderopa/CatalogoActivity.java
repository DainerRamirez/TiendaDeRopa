package com.example.tiendaderopa;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaderopa.adapters.RopaAdapter;
import com.example.tiendaderopa.model.Ropa;

import java.util.ArrayList;

public class CatalogoActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    RopaAdapter adapter;
    ArrayList<Ropa> listaRopa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalogo);

        recyclerView = findViewById(R.id.recyclerCatalogo);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listaRopa = new ArrayList<>();
        listaRopa.add(new Ropa("Camisa", 45000, R.drawable.camisa));
        listaRopa.add(new Ropa("Pantalón", 75000, R.drawable.pantalon));
        listaRopa.add(new Ropa("Chaqueta", 120000, R.drawable.chaqueta));

        adapter = new RopaAdapter(this, listaRopa);
        recyclerView.setAdapter(adapter);
    }
}