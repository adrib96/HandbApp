package com.project.adrian.fragments;


import android.os.Bundle;
import android.os.SystemClock;
import android.os.Vibrator;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.project.adrian.handbapp.R;

import java.io.Serializable;

import static android.content.Context.VIBRATOR_SERVICE;


public class FragmentMarcador extends Fragment implements Serializable{
    TextView tv_resulLocal;
    TextView tv_resulVisitante;
    TextView tv_nomlocal;
    TextView tv_nomvisitante;

    int soloUna=0;
    String tiempoActual;
    boolean parado=true;
    LinearLayout layCrono;
    Chronometer crono;
    View RootView;


public FragmentMarcador(){

}
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
       RootView = inflater.inflate(R.layout.fragment_marcador, container, false);
       tv_resulLocal= (TextView)RootView.findViewById(R.id.tv_resulLocal);
        tv_resulVisitante = (TextView)RootView.findViewById(R.id.tv_resulVisitante);
        tv_nomlocal = (TextView)RootView.findViewById(R.id.tv_nomLocal);
        tv_nomvisitante = (TextView)RootView.findViewById(R.id.tv_nomVisitante);

        return RootView;
    }

    @Override
    public void onActivityCreated(Bundle state) {
        super.onActivityCreated(state);




    }

    public void sumarLocal(){

            String texto=tv_resulLocal.getText().toString();
            int marcador=Integer.parseInt(texto);
            marcador=marcador+1;
            tv_resulLocal.setText(Integer.toString(marcador));
            System.out.println("Suma Local REALIZADO");
        }
    public void sumarVisitante(){

        String texto=tv_resulVisitante.getText().toString();
        int marcador=Integer.parseInt(texto);
        marcador=marcador+1;
        tv_resulVisitante.setText(Integer.toString(marcador));
        System.out.println(" Suma visitante REALIZADO");
    }

}
