package com.example.tiendaderopa;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaderopa.adapters.RopaAdapter;
import com.example.tiendaderopa.model.Ropa;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView listaRopa;
    RopaAdapter adapter;
    ArrayList<Ropa> ropaList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaRopa = findViewById(R.id.listaRopa);
        listaRopa.setLayoutManager(new LinearLayoutManager(this));

        ropaList = new ArrayList<>();
        ropaList.add(new Ropa("Camisa", 45000, R.drawable.camisa));
        ropaList.add(new Ropa("Pantalón", 75000, R.drawable.pantalon));
        ropaList.add(new Ropa("Chaqueta", 120000, R.drawable.chaqueta));

        adapter = new RopaAdapter(this, ropaList);
        listaRopa.setAdapter(adapter);
    }
}