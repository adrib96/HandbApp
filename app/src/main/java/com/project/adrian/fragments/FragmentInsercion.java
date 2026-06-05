package com.project.adrian.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.project.adrian.adapters.AdapterListJugadores;
import com.project.adrian.activity.Activity_Partido;
import com.project.adrian.dialogs.DialogAcciones;
import com.project.adrian.dialogs.DialogAccionesPortero;
import com.project.adrian.entities.Accion;
import com.project.adrian.entities.Jugador;
import com.project.adrian.entities.Partido;
import com.project.adrian.interfaces.Comunicador;
import com.project.adrian.handbapp.R;


import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class FragmentInsercion extends Fragment implements Serializable{

    final ArrayList<Partido> arr = new ArrayList<Partido>();
    Partido p=null;
    Partido pp;

    ListView list;
    ListView acciones;


    Comunicador comunicacion;

    int jugadorSeleccionado;
    int primerElemento=0;

    int totalItems=0;

    FragmentDatos fragmentDatos;
    FragmentResumen fragmentResumen;
    Activity_Partido activity;
    boolean primera=true;


    @Override
    public void onCreate(Bundle savedInstanceState) {

        comunicacion=(Comunicador)getActivity();
        fragmentDatos=(FragmentDatos) getArguments().getSerializable("fragmentDatos");
        fragmentResumen=(FragmentResumen) getArguments().getSerializable("fragmentResumen");
        activity=(Activity_Partido) getArguments().getSerializable("activity");
        super.onCreate(savedInstanceState);
        pp=(Partido) getArguments().getSerializable("partido");
        Bundle data = new Bundle();
        data.putSerializable("partido",p);

    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            ObjectInputStream ois =
                    new ObjectInputStream(
                            getActivity().openFileInput("partidos.dat"));

            while (true) {
                p = (Partido) ois.readObject();
                arr.add(p);

            }

        } catch (Exception ex) {
            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
        }
        p=arr.get(arr.size()-1);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {



        View view =  inflater.inflate(R.layout.fragment_insercion, container, false);

        return view;

    }
    @Override
    public void onActivityCreated(Bundle state) {
        super.onActivityCreated(state);

        if(primera==true) {
            Bundle data = new Bundle();
            Partido fake = new Partido();
            data.putSerializable("partido", fake);
            fragmentResumen.setArguments(data);
        }
        primera=false;

        Bundle data = new Bundle();
        data.putSerializable("partido",p);
        fragmentDatos.setArguments(data);


        ArrayList<Jugador> equipo=p.equipo;
        final AdapterListJugadores maa=new AdapterListJugadores(getActivity(),0,equipo);////
        list = (ListView)getView().findViewById(R.id.lv_jugadores);
        list.setAdapter(maa);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                if(p.equipo.get(i).getPosicion().equalsIgnoreCase("portero")) {

                    openDialogPortero(i);

                }else{
                    openDialog(i);
                }


                Toast.makeText(getActivity(),p.equipo.get(i).getNombre(), Toast.LENGTH_SHORT).show();

            }

        });


        list.setOnScrollListener(new AbsListView.OnScrollListener() {
            private int currentVisibleItemCount;
            private int currentScrollState;
            private int currentFirstVisibleItem;
            private int totalItem;


            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                // TODO Auto-generated method stub
                this.currentScrollState = scrollState;
            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem,
                                 int visibleItemCount, int totalItemCount) {
                // TODO Auto-generated method stub
                this.currentFirstVisibleItem = firstVisibleItem;
                this.currentVisibleItemCount = visibleItemCount;
                this.totalItem = totalItemCount;
                primerElemento=firstVisibleItem;
                totalItems=visibleItemCount;
            }

        });
    }

    public void openDialog(int jugador){

        Bundle data = new Bundle();

        FragmentInsercion fragment=this;
        data.putSerializable("fragment",fragment);
        data.putInt("jugador",jugador);
        DialogAcciones da=new DialogAcciones();

        da.setArguments(data);
        da.show(getFragmentManager(),"example");

    }
    public void openDialogPortero(int jugador){

        Bundle data = new Bundle();

        FragmentInsercion fragment=this;
        data.putSerializable("fragment",fragment);
        data.putInt("jugador",jugador);
        DialogAccionesPortero da=new DialogAccionesPortero();

        da.setArguments(data);
        da.show(getFragmentManager(),"example");

    }
    public void recibirDialog(int resultado,int jugador){
        ArrayList<Jugador> aux=new ArrayList<>();
        ArrayList<Accion>aux2=new ArrayList<>();
        Accion a;
        Jugador jc= p.equipo.get(jugador);
        switch (resultado){
            case 0:
                if (p.isEquipoLocal()==true) {
                    comunicacion.golLocal();
                }else{
                    comunicacion.golVisitante();
                }
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setGoles(jc.getGoles()+1);
                jc.setLanzamientos(jc.getLanzamientos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                //
                //ACCIONES
                a=new Accion(jc,activity.obtenTiempo(),1,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;

                //

                break;
            case 1:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }

                p.equipo.clear();
                jc.setParadas(jc.getParadas()+1);
                jc.setLanzamientos(jc.getLanzamientos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }

                break;
            case 2:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setFuera(jc.getFuera()+1);
                jc.setLanzamientos(jc.getLanzamientos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
            break;
            case 3:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setRecuperacion(jc.getRecuperacion()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 4:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setBlocaje(jc.getBlocaje()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
            break;
            case 5:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setAtaque_provocado(jc.getAtaque_provocado()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 6:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setPasos(jc.getPasos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
            break;
            case 7:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setPisando(jc.getPisando()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 8:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setPerdida(jc.getPerdida()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
            break;
            case 9:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setAtaque_causado(jc.getAtaque_causado()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 10:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setAmarilla(jc.getAmarilla()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),2,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
            break;
            case 11:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setDosmin(jc.getDosmin()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),3,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;

            case 12:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setRoja(jc.getRoja()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),4,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
            break;
            case 13:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setAzul(jc.getAzul()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),5,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
        }
        Bundle data = new Bundle();
        data.putSerializable("partido",p);
        fragmentResumen.setArguments(data);
        fragmentDatos.setArguments(data);
        fragmentDatos.actualizaDatos();
    }
    public void recibirDialogPortero(int resultado,int jugador){
        ArrayList<Jugador> aux=new ArrayList<Jugador>();
        Accion a;
        ArrayList<Accion>aux2=new ArrayList<Accion>();
        Jugador jc= p.equipo.get(jugador);
        switch (resultado){
            case 0:
                if (p.isEquipoLocal()==true) {
                    comunicacion.golVisitante();
                }else{
                    comunicacion.golLocal();
                }
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setGoles(jc.getGoles()+1);
                jc.setLanzamientos(jc.getLanzamientos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                //ACCIONES
                a=new Accion(jc,activity.obtenTiempo(),6,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                //

                break;
            case 1:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setParadas(jc.getParadas()+1);
                jc.setLanzamientos(jc.getLanzamientos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }

                break;
            case 2:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setFuera(jc.getFuera()+1);
                jc.setLanzamientos(jc.getLanzamientos()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 3:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setRecuperacion(jc.getRecuperacion()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 4:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setPerdida(jc.getPerdida()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 5:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setAmarilla(jc.getAmarilla()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),2,p.isEquipoLocal());

                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
            case 6:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setDosmin(jc.getDosmin()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),3,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
            case 7:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setRoja(jc.getRoja()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),4,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
            case 8:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setAzul(jc.getAzul()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),5,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
            case 9:
                if (p.isEquipoLocal()==true) {
                    comunicacion.golVisitante();
                }else{
                    comunicacion.golLocal();
                }
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setGolContra(jc.getGolContra()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),6,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
            case 10:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setParadaContra(jc.getParadaContra()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
            case 11:
                if (p.isEquipoLocal()==true) {
                    comunicacion.golVisitante();
                }else{
                    comunicacion.golLocal();
                }
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setGolPenal(jc.getGolPenal()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                a=new Accion(jc,activity.obtenTiempo(),6,p.isEquipoLocal());
                aux2=p.acciones;
                aux2.add(a);
                p.acciones=aux2;
                break;
            case 12:
                for(int i=0;i<p.equipo.size();i++){
                    aux.add(p.equipo.get(i));
                }
                p.equipo.clear();
                jc.setParadaPenal(jc.getParadaPenal()+1);
                for(int i=0;i<jugador;i++){
                    p.equipo.add(aux.get(i));
                }
                p.equipo.add(jc);
                for(int i=jugador+1;i<aux.size();i++){
                    p.equipo.add(aux.get(i));
                }
                break;
        }
        Bundle data = new Bundle();
        data.putSerializable("partido",p);
        fragmentResumen.setArguments(data);
        fragmentDatos.setArguments(data);
        fragmentDatos.actualizaDatos();
    }
}
