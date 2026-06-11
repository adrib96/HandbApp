package com.project.adrian.adapters;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.util.List;
import java.util.Locale;

public class AdapterDatos extends ArrayAdapter<Jugador> {


    TextView es_nombre,es_goles,es_total,es_porcentaje,es_perdidas,es_pasos,es_pisando,es_ataque,es_ataqueposi,es_blocaje,es_recuperacion,es_amarilla,es_roja,es_dosmin;


    public AdapterDatos(@NonNull Context context, int resource, @NonNull Jugador[] objects) {
        super(context, resource, objects);
    }

    public AdapterDatos(@NonNull Context context, int resource, @NonNull List<Jugador> objects) {
        super(context, resource, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Jugador j=getItem(position);
        View v;
        v= LayoutInflater.from(getContext()).inflate(R.layout.list_datos,parent,false);

        // Colores de fondo alternos para mejor lectura
        if (position % 2 == 1) {
            v.setBackgroundColor(0xFFF9F9F9); // Gris muy claro
        } else {
            v.setBackgroundColor(0xFFFFFFFF); // Blanco
        }

        es_nombre=(TextView)v.findViewById(R.id.es_nombre) ;
        es_nombre.setText(j.getNombre());

        es_goles=(TextView)v.findViewById(R.id.es_goles);
        es_goles.setText(String.valueOf(j.getGoles()));

        es_total=(TextView)v.findViewById(R.id.es_lanzamientos);
        es_total.setText(String.valueOf(j.getLanzamientos()));

        es_porcentaje=(TextView)v.findViewById(R.id.es_porcentaje);
        if(j.getLanzamientos()==0){
            es_porcentaje.setText("0%");
        }else{
            double goles=j.getGoles();
            double lanzamientos=j.getLanzamientos();
            double porcentaje=((goles/lanzamientos)*100);
            es_porcentaje.setText(String.format(Locale.getDefault(), "%.1f%%", porcentaje));
        }


        es_perdidas=(TextView)v.findViewById(R.id.es_perdida);
        es_perdidas.setText(String.valueOf(j.getPerdida()));

        es_pasos=(TextView)v.findViewById(R.id.es_pasos);
        es_pasos.setText(String.valueOf(j.getPasos()));

        es_pisando=(TextView)v.findViewById(R.id.es_pisando);
        es_pisando.setText(String.valueOf(j.getPisando()));

        es_ataque=(TextView)v.findViewById(R.id.es_ataque);
        es_ataque.setText(String.valueOf(j.getAtaque_causado()));

        es_ataqueposi=(TextView)v.findViewById(R.id.es_ataqueposi);
        es_ataqueposi.setText(String.valueOf(j.getAtaque_provocado()));

        es_blocaje=(TextView)v.findViewById(R.id.es_blocaje);
        es_blocaje.setText(String.valueOf(j.getBlocaje()));

        es_recuperacion=(TextView)v.findViewById(R.id.es_recuperacion);
        es_recuperacion.setText(String.valueOf(j.getRecuperacion()));

        es_amarilla=(TextView)v.findViewById(R.id.es_amarilla);
        es_amarilla.setText(String.valueOf(j.getAmarilla()));

        es_roja=(TextView)v.findViewById(R.id.es_roja);
        es_roja.setText(String.valueOf(j.getRoja()));

        es_dosmin=(TextView)v.findViewById(R.id.es_dosmin);
        es_dosmin.setText(String.valueOf(j.getDosmin()));

        return v;
    }
    @Override
    public int getViewTypeCount() {
        if(getCount() > 0){
            return getCount();
        }else{
            return super.getViewTypeCount();
        }

    }

    @Override
    public int getItemViewType(int position) {

        return 0;
    }

}
