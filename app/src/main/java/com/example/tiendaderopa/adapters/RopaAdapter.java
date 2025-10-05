package com.example.tiendaderopa.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.tiendaderopa.R;
import com.example.tiendaderopa.model.Ropa;

import java.util.ArrayList;

public class RopaAdapter extends RecyclerView.Adapter<RopaAdapter.ViewHolder> {

    private Activity activity;
    private ArrayList<Ropa> listaRopa;

    public RopaAdapter(Activity activity, ArrayList<Ropa> listaRopa) {
        this.activity = activity;
        this.listaRopa = listaRopa;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(activity).inflate(R.layout.item_ropa, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Ropa ropa = listaRopa.get(position);
        holder.txtNombre.setText(ropa.getNombre());
        holder.txtPrecio.setText("$" + ropa.getPrecio());
        holder.imgRopa.setImageResource(ropa.getImagen());
    }

    @Override
    public int getItemCount() {
        return listaRopa.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtPrecio;
        ImageView imgRopa;

        public ViewHolder(View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtPrecio = itemView.findViewById(R.id.txtPrecio);
            imgRopa = itemView.findViewById(R.id.imgRopa);
        }
    }
}