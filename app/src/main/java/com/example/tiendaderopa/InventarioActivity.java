package com.example.tiendaderopa;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InventarioActivity extends AppCompatActivity {

    TextView txtInventario;
    SQLiteHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventario);

        txtInventario = findViewById(R.id.txtInventario);
        dbHelper = new SQLiteHelper(this);

        mostrarInventario();
    }

    private void mostrarInventario() {
        try {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.rawQuery("SELECT * FROM ropa", null);

            StringBuilder builder = new StringBuilder();
            while (cursor.moveToNext()) {
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"));
                int precio = cursor.getInt(cursor.getColumnIndexOrThrow("precio"));
                int imagen = cursor.getInt(cursor.getColumnIndexOrThrow("imagen"));

                builder.append("• ").append(nombre)
                        .append(" - $").append(precio)
                        .append(" [img: ").append(imagen).append("]\n");
            }

            cursor.close();
            db.close();

            if (builder.length() == 0) {
                builder.append("No hay prendas registradas en el inventario.");
            }

            txtInventario.setText(builder.toString());

        } catch (Exception e) {
            txtInventario.setText("Error al cargar inventario: " + e.getMessage());
        }
    }
}
