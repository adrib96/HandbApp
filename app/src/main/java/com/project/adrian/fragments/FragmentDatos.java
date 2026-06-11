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
        rootView = inflater.inflate(R.layout.fragment_datos, container, false);
        return rootView;
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        actualizaDatos();
    }

    public void actualizaDatos() {
        com.project.adrian.activity.Activity_Partido activity = (com.project.adrian.activity.Activity_Partido) getActivity();
        if (activity == null || activity.p == null) return;

        equipo = activity.p.getEquipo();

        if (rootView != null) {
            final AdapterDatos maa = new AdapterDatos(activity, 0, equipo);
            list = (ListView) rootView.findViewById(R.id.lv_datos);
            if (list != null) {
                list.setAdapter(maa);
                maa.notifyDataSetChanged();
            }
        }
    }


}
