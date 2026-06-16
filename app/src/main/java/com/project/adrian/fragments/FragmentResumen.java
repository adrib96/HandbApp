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
    AdapterAcciones adapter;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView=inflater.inflate(R.layout.fragment_resumen, container, false);
        list = (ListView) rootView.findViewById(R.id.lv_acciones);
        return rootView;
    }

    public void onActivityCreated(Bundle state) {
        super.onActivityCreated(state);
        actualizaResumen();
    }

    public void actualizaResumen() {
        final com.project.adrian.activity.Activity_Partido activity = (com.project.adrian.activity.Activity_Partido) getActivity();
        if (activity == null || activity.p == null) return;

        equipo = activity.p.getAcciones();

        if (list != null) {
            if (adapter == null) {
                adapter = new AdapterAcciones(activity, 0, equipo);
                if (activity.p.nombreRival != null) {
                    adapter.setNombreRival(activity.p.nombreRival);
                }
                list.setAdapter(adapter);
            } else {
                adapter.notifyDataSetChanged();
            }
            
            // Desplazar al final para ver la última acción introducida
            list.post(new Runnable() {
                @Override
                public void run() {
                    if (adapter != null && adapter.getCount() > 0) {
                        list.setSelection(adapter.getCount() - 1);
                        list.smoothScrollToPosition(adapter.getCount() - 1);
                    }
                }
            });
        }
    }

}
