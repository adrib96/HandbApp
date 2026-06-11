package com.project.adrian.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.annotation.NonNull;

@Entity(tableName = "estadisticas_jugadores",
        primaryKeys = {"partidoId", "jugadorDorsal"},
        foreignKeys = @ForeignKey(entity = Partido.class,
                parentColumns = "id",
                childColumns = "partidoId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("partidoId")})
public class EstadisticaJugador {
    public int partidoId;
    
    @NonNull
    public String jugadorDorsal;
    
    public boolean esPortero;

    // Estadísticas comunes (Sanciones)
    public int amarilla;
    public int dosMin;
    public int roja;

    // Estadísticas de Campo
    public int goles;
    public int lanzamientos;
    public int recuperaciones;
    public int perdidas;
    public int bloqueos;
    public int pasos;
    public int pisando;
    public int ataque_provocado;
    public int ataque_causado;

    // Estadísticas de Portero
    public int paradas;
    public int fuera;
    public int golContra;
    public int paradaContra;
    public int golPenal;
    public int paradaPenal;

    public EstadisticaJugador(int partidoId, @NonNull String jugadorDorsal, boolean esPortero) {
        this.partidoId = partidoId;
        this.jugadorDorsal = jugadorDorsal;
        this.esPortero = esPortero;
    }
}
