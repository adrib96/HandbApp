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

import com.project.adrian.entities.Accion;

import com.project.adrian.handbapp.R;

import java.util.List;

public class AdapterAcciones extends ArrayAdapter<Accion> {


    TextView tv_cartel1,tv_cartel2;
    ImageView icono;


    public AdapterAcciones(@NonNull Context context, int resource, @NonNull Accion[] objects) {
        super(context, resource, objects);
    }

    public AdapterAcciones(@NonNull Context context, int resource, @NonNull List<Accion> objects) {
        super(context, resource, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Accion a=getItem(position);
        View v;
        v= LayoutInflater.from(getContext()).inflate(R.layout.list_accion,parent,false);

        tv_cartel2=(TextView)v.findViewById(R.id.tv_cartel2);

        tv_cartel1=(TextView)v.findViewById(R.id.tv_cartel1);

        icono=(ImageView)v.findViewById(R.id.icono);

        if(a.getCodigo()==1) {

            if(a.isLocal()){
                icono.setImageResource(R.drawable.gol_local);
                tv_cartel1.setText(a.getJugador().getNombre());
                tv_cartel2.setText(a.getMinuto());
            }else{
                icono.setImageResource(R.drawable.gol_visitante);
                tv_cartel1.setText(a.getMinuto());
                tv_cartel2.setText(a.getJugador().getNombre());
            }
        }if(a.getCodigo()==2){
            icono.setImageResource(R.drawable.amarilla);
            if(a.isLocal()){
                tv_cartel1.setText(a.getJugador().getNombre());
                tv_cartel2.setText(a.getMinuto());
            }else{
                tv_cartel1.setText(a.getMinuto());
                tv_cartel2.setText(a.getJugador().getNombre());
            }
        }if(a.getCodigo()==3){
            icono.setImageResource(R.drawable.dosmin);
            if(a.isLocal()){
                tv_cartel1.setText(a.getJugador().getNombre());
                tv_cartel2.setText(a.getMinuto());
            }else{
                tv_cartel1.setText(a.getMinuto());
                tv_cartel2.setText(a.getJugador().getNombre());
            }
        }if(a.getCodigo()==4){
            icono.setImageResource(R.drawable.roja);
            if(a.isLocal()){
                tv_cartel1.setText(a.getJugador().getNombre());
                tv_cartel2.setText(a.getMinuto());
            }else{
                tv_cartel1.setText(a.getMinuto());
                tv_cartel2.setText(a.getJugador().getNombre());
            }
        }if(a.getCodigo()==5){
            icono.setImageResource(R.drawable.azul);
            if(a.isLocal()){
                tv_cartel1.setText(a.getJugador().getNombre());
                tv_cartel2.setText(a.getMinuto());
            }else{
                tv_cartel1.setText(a.getMinuto());
                tv_cartel2.setText(a.getJugador().getNombre());
            }
        }if(a.getCodigo()==6){
            if(a.isLocal()){
                icono.setImageResource(R.drawable.gol_visitante);
                tv_cartel1.setText(a.getMinuto());
                tv_cartel2.setText("Rival");
            }else{
                icono.setImageResource(R.drawable.gol_local);
                tv_cartel1.setText("Rival");
                tv_cartel2.setText(a.getMinuto());
            }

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
