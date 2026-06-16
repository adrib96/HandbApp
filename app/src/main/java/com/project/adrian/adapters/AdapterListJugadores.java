package com.project.adrian.adapters;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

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
        Jugador j = getItem(position);
        
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_jugadores, parent, false);
        }

        TextView tv_nombre = convertView.findViewById(R.id.tv_nombre2);
        TextView tv_dorsal = convertView.findViewById(R.id.tv_dorsal2);
        ImageView camiseta = convertView.findViewById(R.id.iv_camisetas);

        if (j != null) {
            tv_nombre.setText(j.getNombre());
            tv_dorsal.setText(j.getDorsal());

            if (j.posicion != null && j.posicion.equalsIgnoreCase("portero")) {
                camiseta.setImageResource(R.drawable.sudadera);
            } else {
                camiseta.setImageResource(R.drawable.camiseta);
            }
        }

        return convertView;
    }

    @Override
    public int getViewTypeCount() {
        return 1;
    }

    @Override
    public int getItemViewType(int position) {
        return 0;
    }
}
