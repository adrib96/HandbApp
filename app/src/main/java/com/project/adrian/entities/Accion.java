package com.project.adrian.entities;

public class Accion {
    Jugador jugador;
    String minuto;
    int codigo;
    boolean local;

    public Accion(Jugador jugador,String minuto,int codigo,boolean local){
        this.jugador=jugador;
        this.minuto=minuto;
        this.codigo=codigo;
        this.local=local;
    }
/*
COD:
1- GOL
2- AMARILLA
3- 2MIN
4- ROJA
5- AZUL
6- GOL RECIBIDO


 */

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public String getMinuto() {
        return minuto;
    }

    public void setMinuto(String minuto) {
        this.minuto = minuto;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public boolean isLocal() {
        return local;
    }

    public void setLocal(boolean local) {
        this.local = local;
    }
}
