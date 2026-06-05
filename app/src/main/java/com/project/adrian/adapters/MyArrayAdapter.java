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

public class MyArrayAdapter extends ArrayAdapter<Jugador>{


    private TextView tv_nombre,tv_posicion,tv_dorsal;
    private ImageView camiseta;

    public MyArrayAdapter(@NonNull Context context, int resource, @NonNull Jugador[] objects) {
        super(context, resource, objects);
    }

    public MyArrayAdapter(@NonNull Context context, int resource, @NonNull List<Jugador> objects) {
        super(context, resource, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Jugador j=getItem(position);
        View v;
        v= LayoutInflater.from(getContext()).inflate(R.layout.basiclistitemview,parent,false);

        tv_nombre=(TextView)v.findViewById(R.id.tv_nombre);
        tv_posicion=(TextView)v.findViewById(R.id.tv_posicion);
        tv_dorsal=(TextView)v.findViewById(R.id.tv_dorsal);

        camiseta=(ImageView)v.findViewById(R.id.iv_camiseta);

        tv_nombre.setText(j.getNombre());
        tv_posicion.setText(j.getPosicion());
        tv_dorsal.setText(j.getDorsal());


        if(j.posicion.equalsIgnoreCase("portero")){
            camiseta.setImageResource(R.drawable.sudadera);
        }else{
            camiseta.setImageResource(R.drawable.camiseta);
        }

        return v;
    }
}
