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


private TextView tv_nombre,tv_dorsal;
private ImageView camiseta;


public AdapterListJugadores(@NonNull Context context, int resource, @NonNull Jugador[] objects) {
        super(context, resource, objects);
        }

public AdapterListJugadores(@NonNull Context context, int resource, @NonNull List<Jugador> objects) {
        super(context, resource, objects);
        }

@NonNull
@Override
public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Jugador j=getItem(position);
        View v;
        v= LayoutInflater.from(getContext()).inflate(R.layout.list_jugadores,parent,false);

        tv_nombre=(TextView)v.findViewById(R.id.tv_nombre2);

        tv_dorsal=(TextView)v.findViewById(R.id.tv_dorsal2);

        camiseta=(ImageView)v.findViewById(R.id.iv_camisetas);

        tv_nombre.setText(j.getNombre());

        tv_dorsal.setText(j.getDorsal());

        if(j.posicion.equalsIgnoreCase("portero")){
                camiseta.setImageResource(R.drawable.sudadera);
        }else{
                camiseta.setImageResource(R.drawable.camiseta);
        }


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
