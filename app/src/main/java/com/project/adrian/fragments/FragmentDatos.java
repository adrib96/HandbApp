package com.project.adrian.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.project.adrian.adapters.AdapterDatos;
import com.project.adrian.entities.Jugador;
import com.project.adrian.entities.Partido;
import com.project.adrian.handbapp.R;

import java.io.Serializable;
import java.util.ArrayList;


public class FragmentDatos extends Fragment implements Serializable{
    View rootView;
    ListView list;
    ArrayList<Jugador> equipo;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        rootView=inflater.inflate(R.layout.fragment_datos, container, false);

        Partido p=(Partido) getArguments().getSerializable("partido");

        equipo=p.equipo;

        final AdapterDatos maa=new AdapterDatos(getActivity(),0,equipo);////
        list = (ListView)rootView.findViewById(R.id.lv_datos);
        list.setAdapter(maa);

        return rootView;

    }
    public void actualizaDatos(){
        Partido p=(Partido) getArguments().getSerializable("partido");

        equipo=p.equipo;

        final AdapterDatos maa=new AdapterDatos(getActivity(),0,equipo);////
        list = (ListView)rootView.findViewById(R.id.lv_datos);
        list.setAdapter(maa);
    }


}
