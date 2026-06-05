package com.project.adrian.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.project.adrian.adapters.AdapterAcciones;
import com.project.adrian.entities.Accion;
import com.project.adrian.entities.Partido;
import com.project.adrian.handbapp.R;

import java.io.Serializable;
import java.util.ArrayList;


public class FragmentResumen extends Fragment implements Serializable{
    View rootView;
    ListView list;
    ArrayList<Accion> equipo;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView=inflater.inflate(R.layout.fragment_resumen, container, false);

        return rootView;
    }

    public void onActivityCreated(Bundle state) {
        super.onActivityCreated(state);


       Partido p=(Partido) getArguments().getSerializable("partido");

        equipo=p.acciones;

        final AdapterAcciones maa=new AdapterAcciones(getActivity(),0,equipo);////
        list = (ListView)rootView.findViewById(R.id.lv_acciones);
        list.setAdapter(maa);

    }

}
