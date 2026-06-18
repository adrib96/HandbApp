package com.project.adrian.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.project.adrian.activity.Activity_Partido;
import com.project.adrian.adapters.AdapterListJugadores;
import com.project.adrian.dialogs.DialogAcciones;
import com.project.adrian.dialogs.DialogAccionesPortero;
import com.project.adrian.entities.Accion;
import com.project.adrian.entities.Jugador;
import com.project.adrian.entities.Partido;
import com.project.adrian.handbapp.R;
import com.project.adrian.interfaces.Comunicador;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FragmentInsercion extends Fragment implements Serializable {

    Partido p = null;
    Partido pp;

    ListView list;

    Comunicador comunicacion;

    Activity_Partido activity;

    private com.project.adrian.database.AppDatabase db;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        comunicacion = (Comunicador) getActivity();
        if (getArguments() != null) {
            pp = (Partido) getArguments().getSerializable("partido");
        }
        db = com.project.adrian.database.AppDatabase.getDatabase(getContext());
    }

    private void actualizarEstadistica(final String dorsal, final int codigo) {
        if (activity == null) return;
        final int partidoId = activity.partidoId;
        if (partidoId == -1) return;

        executor.execute(() -> {
            com.project.adrian.entities.EstadisticaJugador stats = db.estadisticaDao().getStatsByJugador(partidoId, dorsal);
            if (stats != null) {
                switch (codigo) {
                    case 0 -> { // GOL
                        stats.goles++;
                        stats.lanzamientos++;
                    }
                    case 1 -> { // PARADA (RIVAL) o PARADA propia si es portero
                        if (stats.esPortero) stats.paradas++;
                        stats.lanzamientos++;
                    }
                    case 2 -> { // FUERA
                        stats.fuera++;
                        stats.lanzamientos++;
                    }
                    case 3 -> stats.recuperaciones++; // RECU
                    case 4 -> stats.bloqueos++; // BLOCAJE
                    case 5 -> stats.ataque_provocado++; // ATAQUE PROVOCADO
                    case 6 -> stats.pasos++; // PASOS
                    case 7 -> stats.pisando++; // PISANDO
                    case 8 -> stats.perdidas++; // PERDIDA
                    case 9 -> stats.ataque_causado++; // ATAQUE CAUSADO
                    case 10 -> stats.amarilla++; // AMARILLA
                    case 11 -> stats.dosMin++; // 2MIN
                    case 12 -> stats.roja++; // ROJA
                    case 14 -> stats.golContra++; // GOL CONTRA (PORTERO)
                    case 15 -> stats.paradaContra++; // PARADA CONTRA (PORTERO)
                    case 16 -> stats.golPenal++; // GOL PENAL (PORTERO)
                    case 17 -> stats.paradaPenal++; // PARADA PENAL (PORTERO)
                }
                db.estadisticaDao().update(stats);
            }
        });
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_insercion, container, false);
        list = view.findViewById(R.id.lv_jugadores);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        actualizaLista();
    }

    public void actualizaLista() {
        if (getActivity() == null) return;
        
        com.project.adrian.activity.Activity_Partido act = (com.project.adrian.activity.Activity_Partido) getActivity();
        if (act.p == null) return;
        
        p = act.p;
        final ArrayList<Jugador> equipo = p.equipo;
        
        if (list != null && equipo != null) {
            final AdapterListJugadores maa = new AdapterListJugadores(getActivity(), 0, equipo);
            list.setAdapter(maa);
            
            list.setOnItemClickListener((adapterView, v, i, l) -> {
                // Usamos la posición 'i' del adaptador directamente sobre la lista 'equipo'
                Jugador seleccionado = equipo.get(i);
                String pos = seleccionado.getPosicion() != null ? seleccionado.getPosicion().toLowerCase() : "";

                if (pos.contains("portero") || pos.contains("portera")) {
                    openDialogPortero(i);
                } else {
                    openDialog(i);
                }
            });
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        actualizaLista();
    }

    public void openDialog(int jugador) {
        Bundle data = new Bundle();
        data.putInt("jugador", jugador);
        DialogAcciones da = new DialogAcciones();
        da.setArguments(data);
        da.show(getParentFragmentManager(), "example");
    }

    public void openDialogPortero(int jugador) {
        Bundle data = new Bundle();
        data.putInt("jugador", jugador);
        DialogAccionesPortero da = new DialogAccionesPortero();
        da.setArguments(data);
        da.show(getParentFragmentManager(), "example");
    }

    public void recibirDialog(int resultado, int jugador) {
        Jugador jc = p.equipo.get(jugador);
        actualizarEstadistica(jc.getDorsal(), resultado);

        switch (resultado) {
            case 0 -> { // GOL
                if (p.isEquipoLocal()) {
                    comunicacion.golLocal();
                } else {
                    comunicacion.golVisitante();
                }
                jc.setGoles(jc.getGoles() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 1, p.isEquipoLocal()));
            }
            case 1 -> { // PARADA RIVAL
                jc.setParadas(jc.getParadas() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
            }
            case 2 -> { // FUERA
                jc.setFuera(jc.getFuera() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
            }
            case 3 -> jc.setRecuperacion(jc.getRecuperacion() + 1);
            case 4 -> jc.setBlocaje(jc.getBlocaje() + 1);
            case 5 -> jc.setAtaque_provocado(jc.getAtaque_provocado() + 1);
            case 6 -> jc.setPasos(jc.getPasos() + 1);
            case 7 -> jc.setPisando(jc.getPisando() + 1);
            case 8 -> jc.setPerdida(jc.getPerdida() + 1);
            case 9 -> jc.setAtaque_causado(jc.getAtaque_causado() + 1);
            case 10 -> { // AMARILLA
                jc.setAmarilla(jc.getAmarilla() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 2, p.isEquipoLocal()));
            }
            case 11 -> { // 2MIN
                jc.setDosmin(jc.getDosmin() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 3, p.isEquipoLocal()));
            }
            case 12 -> { // ROJA
                jc.setRoja(jc.getRoja() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 4, p.isEquipoLocal()));
            }
        }
        actualizarUI();
    }

    public void recibirDialogPortero(int resultado, int jugador) {
        Jugador jc = p.equipo.get(jugador);
        
        int codigoEst = switch (resultado) {
            case 0, 9 -> 14; // GOL RECIBIDO / GOL CONTRA
            case 4 -> 8; // Perdida
            case 5 -> 10; // Amarilla
            case 6 -> 11; // 2min
            case 7 -> 12; // Roja
            case 10 -> 15; // PARADA CONTRA
            case 11 -> 16; // GOL PENAL
            case 12 -> 17; // PARADA PENAL
            default -> resultado;
        };
        
        actualizarEstadistica(jc.getDorsal(), codigoEst);

        switch (resultado) {
            case 0, 9 -> { // GOL RECIBIDO / GOL CONTRA
                if (p.isEquipoLocal()) {
                    comunicacion.golVisitante();
                } else {
                    comunicacion.golLocal();
                }
                jc.setGolContra(jc.getGolContra() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 6, p.isEquipoLocal()));
            }
            case 1 -> { // PARADA
                jc.setParadas(jc.getParadas() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
            }
            case 2 -> { // FUERA
                jc.setFuera(jc.getFuera() + 1);
                jc.setLanzamientos(jc.getLanzamientos() + 1);
            }
            case 3 -> jc.setRecuperacion(jc.getRecuperacion() + 1);
            case 4 -> jc.setPerdida(jc.getPerdida() + 1);
            case 5 -> { // AMARILLA
                jc.setAmarilla(jc.getAmarilla() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 2, p.isEquipoLocal()));
            }
            case 6 -> { // 2MIN
                jc.setDosmin(jc.getDosmin() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 3, p.isEquipoLocal()));
            }
            case 7 -> { // ROJA
                jc.setRoja(jc.getRoja() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 4, p.isEquipoLocal()));
            }
            case 10 -> jc.setParadaContra(jc.getParadaContra() + 1);
            case 11 -> { // GOL PENAL
                if (p.isEquipoLocal()) {
                    comunicacion.golVisitante();
                } else {
                    comunicacion.golLocal();
                }
                jc.setGolPenal(jc.getGolPenal() + 1);
                p.acciones.add(new Accion(jc, activity.obtenTiempo(), 6, p.isEquipoLocal()));
            }
            case 12 -> jc.setParadaPenal(jc.getParadaPenal() + 1);
        }
        actualizarUI();
    }

    private void actualizarUI() {
        if (activity == null) activity = (Activity_Partido) getActivity();
        if (activity == null) return;
        
        FragmentDatos fd = activity.getFragmentDatos();
        if (fd != null) fd.actualizaDatos();
        
        FragmentResumen fr = activity.getFragmentResumen();
        if (fr != null) fr.actualizaResumen();
    }
}
