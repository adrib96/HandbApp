package com.project.adrian.entities;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import java.io.Serializable;
import java.util.ArrayList;

@Entity(tableName = "partidos")
public class Partido implements Serializable {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @Ignore
    public ArrayList<Jugador> equipo = new ArrayList<Jugador>();

    @Ignore
    public ArrayList<Accion> acciones = new ArrayList<Accion>();

    public boolean equipoLocal;

    public String nombreRival;

    public int marcadorLocal;

    public int marcadorVisitante;

    public long fecha;

    public Partido() {
        this.fecha = System.currentTimeMillis();
    }

    public ArrayList<Jugador> getEquipo() {
        return equipo;
    }

    public void setEquipo(ArrayList<Jugador> equipo) {
        this.equipo = equipo;
    }

    public ArrayList<Accion> getAcciones() {
        return acciones;
    }

    public void setAcciones(ArrayList<Accion> acciones) {
        this.acciones = acciones;
    }

    public boolean isEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(boolean equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public String getNombreRival() {
        return nombreRival;
    }

    public void setNombreRival(String nombreRival) {
        this.nombreRival = nombreRival;
    }

    public int getMarcadorRival() {
        return marcadorLocal;
    }

    public void setMarcadorRival(int marcadorRival) {
        this.marcadorLocal = marcadorRival;
    }

    public int getMarcadorPropio() {
        return marcadorVisitante;
    }

    public void setMarcadorPropio(int marcadorPropio) {
        this.marcadorVisitante = marcadorPropio;
    }
}
