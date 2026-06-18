package com.project.adrian.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.util.List;

public class AdapterListJugadores extends ArrayAdapter<Jugador> {

    public AdapterListJugadores(@NonNull Context context, int resource, @NonNull List<Jugador> objects) {
        super(context, resource, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.list_jugadores, parent, false);
        }

        Jugador j = getItem(position);
        if (j != null) {
            TextView tvNombre = view.findViewById(R.id.tv_nombre2);
            TextView tvPosicion = view.findViewById(R.id.tv_posicion2);
            TextView tvDorsal = view.findViewById(R.id.tv_dorsal2);
            ImageView ivCamiseta = view.findViewById(R.id.iv_camisetas);

            tvNombre.setText(j.nombre);
            tvPosicion.setText(j.posicion);
            tvDorsal.setText(j.dorsal);

            String pos = j.posicion != null ? j.posicion.toLowerCase() : "";
            if (pos.contains("portero") || pos.contains("portera")) {
                ivCamiseta.setImageResource(R.drawable.camiseta_portero_moderna);
            } else {
                ivCamiseta.setImageResource(R.drawable.camiseta_moderna);
            }
        }

        return view;
    }
}
