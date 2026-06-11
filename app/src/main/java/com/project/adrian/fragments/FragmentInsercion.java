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

    private com.project.adrian.database.AppDatabase db;
    private final java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        comunicacion=(Comunicador)getActivity();
        if (getArguments() != null) {
            pp=(Partido) getArguments().getSerializable("partido");
        }
        db = com.project.adrian.database.AppDatabase.getDatabase(getContext());
    }

    private void actualizarEstadistica(final String dorsal, final int codigo) {
        if (activity == null) return;
        final int partidoId = activity.partidoId;
        if (partidoId == -1) return;

        executor.execute(new Runnable() {
            @Override
            public void run() {
                com.project.adrian.entities.EstadisticaJugador stats = db.estadisticaDao().getStatsByJugador(partidoId, dorsal);
                if (stats != null) {
                    switch (codigo) {
                        case 0: // GOL
                            stats.goles++;
                            stats.lanzamientos++;
                            break;
                        case 1: // PARADA (RIVAL) o PARADA propia si es portero
                            if (stats.esPortero) stats.paradas++;
                            stats.lanzamientos++;
                            break;
                        case 2: // FUERA
                            stats.fuera++;
                            stats.lanzamientos++;
                            break;
                        case 3: // RECU
                            stats.recuperaciones++;
                            break;
                        case 4: // BLOCAJE
                            stats.bloqueos++;
                            break;
                        case 5: // ATAQUE PROVOCADO
                            stats.ataque_provocado++;
                            break;
                        case 6: // PASOS
                            stats.pasos++;
                            break;
                        case 7: // PISANDO
                            stats.pisando++;
                            break;
                        case 8: // PERDIDA
                            stats.perdidas++;
                            break;
                        case 9: // ATAQUE CAUSADO
                            stats.ataque_causado++;
                            break;
                        case 10: // AMARILLA
                            stats.amarilla++;
                            break;
                        case 11: // 2MIN
                            stats.dosMin++;
                            break;
                        case 12: // ROJA
                            stats.roja++;
                            break;
                        case 14: // GOL CONTRA (PORTERO)
                            stats.golContra++;
                            break;
                        case 15: // PARADA CONTRA (PORTERO)
                            stats.paradaContra++;
                            break;
                        case 16: // GOL PENAL (PORTERO)
                            stats.golPenal++;
                            break;
                        case 17: // PARADA PENAL (PORTERO)
                            stats.paradaPenal++;
                            break;
                    }
                    db.estadisticaDao().update(stats);
                }
            }
        });
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        // Ya no leemos de ficheros .dat, usamos los datos pasados por la Activity
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_insercion, container, false);
    }

    @Override
    public void onActivityCreated(Bundle state) {
        super.onActivityCreated(state);

        activity = (Activity_Partido) getActivity();
        if (activity == null) return;
        
        p = activity.p;
        fragmentDatos = activity.fragmentDatos;
        fragmentResumen = activity.fragmentResumen;

        if (p == null) return; // Si aún no hay partido cargado, salimos

        ArrayList<Jugador> equipo = p.equipo;
        final AdapterListJugadores maa = new AdapterListJugadores(getActivity(), 0, equipo);
        list = (ListView) getView().findViewById(R.id.lv_jugadores);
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

        data.putInt("jugador",jugador);
        DialogAcciones da=new DialogAcciones();

        da.setArguments(data);
        da.show(getFragmentManager(),"example");

    }
    public void openDialogPortero(int jugador){

        Bundle data = new Bundle();

        data.putInt("jugador",jugador);
        DialogAccionesPortero da=new DialogAccionesPortero();

        da.setArguments(data);
        da.show(getFragmentManager(),"example");

    }
    public void recibirDialog(int resultado,int jugador){
        Jugador jc = p.equipo.get(jugador);
        actualizarEstadistica(jc.getDorsal(), resultado);

        switch (resultado){
            case 0: // GOL
                if (p.isEquipoLocal()) {
                    comunicacion.golLocal();
                } else {
                    comunicacion.golVisitante();
                }
                jc.setGoles(jc.getGoles() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 1, p.isEquipoLocal()));
                break;
            case 1: // PARADA RIVAL /lanzamiento fallado
                jc.setParadas(jc.getParadas() + 1); // En jugador de campo suele ser "lanzamiento fallado"
                jc.setLanzamientos(jc.getLanzamientos() + 1);
                break;
            case 2: // FUERA
                jc.setFuera(jc.getFuera() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
                break;
            case 3: // RECUPERACION
                jc.setRecuperacion(jc.getRecuperacion() + 1);
                break;
            case 4: // BLOCAJE
                jc.setBlocaje(jc.getBlocaje() + 1);
                break;
            case 5: // ATAQUE PROVOCADO
                jc.setAtaque_provocado(jc.getAtaque_provocado() + 1);
                break;
            case 6: // PASOS
                jc.setPasos(jc.getPasos() + 1);
                break;
            case 7: // PISANDO
                jc.setPisando(jc.getPisando() + 1);
                break;
            case 8: // PERDIDA
                jc.setPerdida(jc.getPerdida() + 1);
                break;
            case 9: // ATAQUE CAUSADO
                jc.setAtaque_causado(jc.getAtaque_causado() + 1);
                break;
            case 10: // AMARILLA
                jc.setAmarilla(jc.getAmarilla() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 2, p.isEquipoLocal()));
                break;
            case 11: // 2MIN
                jc.setDosmin(jc.getDosmin() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 3, p.isEquipoLocal()));
                break;
            case 12: // ROJA
                jc.setRoja(jc.getRoja() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 4, p.isEquipoLocal()));
                break;
        }
        actualizarUI();
    }
    public void recibirDialogPortero(int resultado,int jugador){
        Jugador jc = p.equipo.get(jugador);
        
        // Mapeo de resultados de portero a códigos de estadística
        int codigoEst = resultado;
        if (resultado == 0) codigoEst = 14; // GOL RECIBIDO (se trata como gol contra)
        else if (resultado == 4) codigoEst = 8; // Perdida
        else if (resultado == 5) codigoEst = 10; // Amarilla
        else if (resultado == 6) codigoEst = 11; // 2min
        else if (resultado == 7) codigoEst = 12; // Roja
        else if (resultado == 9) codigoEst = 14; // GOL CONTRA
        else if (resultado == 10) codigoEst = 15; // PARADA CONTRA
        else if (resultado == 11) codigoEst = 16; // GOL PENAL
        else if (resultado == 12) codigoEst = 17; // PARADA PENAL
        
        actualizarEstadistica(jc.getDorsal(), codigoEst);

        switch (resultado){
            case 0: // GOL RECIBIDO (Gol del rival)
                if (p.isEquipoLocal()) {
                    comunicacion.golVisitante();
                } else {
                    comunicacion.golLocal();
                }
                jc.setGolContra(jc.getGolContra() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 6, p.isEquipoLocal()));
                break;
            case 1: // PARADA
                jc.setParadas(jc.getParadas() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
                break;
            case 2: // FUERA
                jc.setFuera(jc.getFuera() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
                break;
            case 3: // RECUPERACION
                jc.setRecuperacion(jc.getRecuperacion() + 1);
                break;
            case 4: // PERDIDA
                jc.setPerdida(jc.getPerdida() + 1);
                break;
            case 5: // AMARILLA
                jc.setAmarilla(jc.getAmarilla() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 2, p.isEquipoLocal()));
                break;
            case 6: // 2MIN
                jc.setDosmin(jc.getDosmin() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 3, p.isEquipoLocal()));
                break;
            case 7: // ROJA
                jc.setRoja(jc.getRoja() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 4, p.isEquipoLocal()));
                break;
            case 9: // GOL CONTRA
                if (p.isEquipoLocal()) {
                    comunicacion.golVisitante();
                } else {
                    comunicacion.golLocal();
                }
                jc.setGolContra(jc.getGolContra() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 6, p.isEquipoLocal()));
                break;
            case 10: // PARADA CONTRA
                jc.setParadaContra(jc.getParadaContra() + 1);
                break;
            case 11: // GOL PENAL
                if (p.isEquipoLocal()) {
                    comunicacion.golVisitante();
                } else {
                    comunicacion.golLocal();
                }
                jc.setGolPenal(jc.getGolPenal() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 6, p.isEquipoLocal()));
                break;
            case 12: // PARADA PENAL
                jc.setParadaPenal(jc.getParadaPenal() + 1);
                break;
        }
        actualizarUI();
    }

    private void actualizarUI() {
        if (activity == null) activity = (Activity_Partido) getActivity();
        if (activity == null) return;
        
        FragmentDatos fd = activity.getFragmentDatos();
        if (fd != null) {
            fd.actualizaDatos();
        }
        
        FragmentResumen fr = activity.getFragmentResumen();
        if (fr != null) {
            fr.actualizaResumen();
        }
    }
}
