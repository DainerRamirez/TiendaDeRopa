package com.example.tiendaderopa;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

// ✅ Importación agregada para reconocer la clase Ropa
import com.example.tiendaderopa.model.Ropa;
import com.example.tiendaderopa.adapters.RopaAdapter;

public class SQLiteActivity extends AppCompatActivity {

    EditText nombreInput, precioInput;
    Spinner imagenSpinner;
    Button guardarBtn;
    RecyclerView recyclerInventario;
    SQLiteHelper dbHelper;
    ArrayList<Ropa> listaInventario;
    RopaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sqlite);

        nombreInput = findViewById(R.id.nombreInput);
        precioInput = findViewById(R.id.precioInput);
        imagenSpinner = findViewById(R.id.imagenSpinner);
        guardarBtn = findViewById(R.id.guardarBtn);
        recyclerInventario = findViewById(R.id.recyclerInventario);

        dbHelper = new SQLiteHelper(this);
        listaInventario = new ArrayList<>();
        adapter = new RopaAdapter(this, listaInventario);
        recyclerInventario.setLayoutManager(new LinearLayoutManager(this));
        recyclerInventario.setAdapter(adapter);

        configurarSpinner();
        guardarBtn.setOnClickListener(v -> guardarPrenda());
        cargarInventario();
    }

    private void configurarSpinner() {
        String[] opciones = {"camisa", "pantalon", "chaqueta"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, opciones);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        imagenSpinner.setAdapter(spinnerAdapter);
    }

    private int obtenerDrawable(String nombre) {
        switch (nombre) {
            case "camisa": return R.drawable.camisa;
            case "pantalon": return R.drawable.pantalon;
            case "chaqueta": return R.drawable.chaqueta;
            default: return R.drawable.ic_launcher_foreground;
        }
    }

    private void guardarPrenda() {
        String nombre = nombreInput.getText().toString().trim();
        String precioStr = precioInput.getText().toString().trim();
        String imagenSeleccionada = imagenSpinner.getSelectedItem().toString();

        if (nombre.isEmpty() || precioStr.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        int precio = Integer.parseInt(precioStr);
        int imagen = obtenerDrawable(imagenSeleccionada);

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL("INSERT INTO ropa (nombre, precio, imagen) VALUES (?, ?, ?)",
                new Object[]{nombre, precio, imagen});
        Toast.makeText(this, "Prenda guardada", Toast.LENGTH_SHORT).show();

        nombreInput.setText("");
        precioInput.setText("");
        imagenSpinner.setSelection(0);

        cargarInventario();
    }

    private void cargarInventario() {
        listaInventario.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM ropa", null);

        while (cursor.moveToNext()) {
            String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
            int precio = cursor.getInt(cursor.getColumnIndexOrThrow("precio"));
            int imagen = cursor.getInt(cursor.getColumnIndexOrThrow("imagen"));
            listaInventario.add(new Ropa(nombre, precio, imagen));
        }

        cursor.close();
        adapter.notifyDataSetChanged();
    }
}
