package com.project.adrian.entities;


import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "jugadores")
public class Jugador implements Serializable{
    @PrimaryKey
    @NonNull
    public String dorsal;
    public String nombre;
    public String posicion;
    public String perfil;
    public int amarilla;
    public int dosmin;
    public int roja;
    public int azul;
    //
    int lanzamientos;
    int paradas;
    int goles;
    int fuera;
    int recuperacion;
    int blocaje;
    int ataque_provocado;
    int ataque_causado;
    int pasos;
    int pisando;
    int perdida;
    int golContra;
    int paradaContra;
    int golPenal;
    int paradaPenal;

    int[] lanz6m=new int[4];

    int[] lanz9m=new int[4];

    int[] lanz7m=new int[4];





    public Jugador() {
    }

    public Jugador(String n,String p,String per,String d){
        nombre=n;
        posicion=p;
        perfil=per;
        dorsal=d;

    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public String getDorsal() {
        return dorsal;
    }

    public void setDorsal(String dorsal) {
        this.dorsal = dorsal;
    }

    public int getAmarilla() {
        return amarilla;
    }

    public void setAmarilla(int amarilla) {
        this.amarilla = amarilla;
    }

    public int getDosmin() {
        return dosmin;
    }

    public void setDosmin(int dosmin) {
        this.dosmin = dosmin;
    }

    public int getRoja() {
        return roja;
    }

    public void setRoja(int roja) {
        this.roja = roja;
    }

    public int getAzul() {
        return azul;
    }

    public void setAzul(int azul) {
        this.azul = azul;
    }

    public int getLanzamientos() {
        return lanzamientos;
    }

    public void setLanzamientos(int lanzamientos) {
        this.lanzamientos = lanzamientos;
    }

    public int getParadas() {
        return paradas;
    }

    public void setParadas(int paradas) {
        this.paradas = paradas;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    public int getFuera() {
        return fuera;
    }

    public void setFuera(int fuera) {
        this.fuera = fuera;
    }

    public int[] getLanz6m() {
        return lanz6m;
    }

    public void setLanz6m(int[] lanz6m) {
        this.lanz6m = lanz6m;
    }

    public void setLanz6mIzq(int[] lanz6m) {
        this.lanz6m = lanz6m;
    }

    public int[] getLanz9m() {
        return lanz9m;
    }

    public void setLanz9m(int[] lanz9m) {
        this.lanz9m = lanz9m;
    }


    public int[] getLanz7m() {
        return lanz7m;
    }

    public void setLanz7m(int[] lanz7m) {
        this.lanz7m = lanz7m;
    }

    public int getRecuperacion() {
        return recuperacion;
    }

    public void setRecuperacion(int recuperacion) {
        this.recuperacion = recuperacion;
    }

    public int getBlocaje() {
        return blocaje;
    }

    public void setBlocaje(int blocaje) {
        this.blocaje = blocaje;
    }

    public int getAtaque_provocado() {
        return ataque_provocado;
    }

    public void setAtaque_provocado(int ataque_provocado) {
        this.ataque_provocado = ataque_provocado;
    }

    public int getAtaque_causado() {
        return ataque_causado;
    }

    public void setAtaque_causado(int ataque_causado) {
        this.ataque_causado = ataque_causado;
    }

    public int getPasos() {
        return pasos;
    }

    public void setPasos(int pasos) {
        this.pasos = pasos;
    }

    public int getPisando() {
        return pisando;
    }

    public void setPisando(int pisando) {
        this.pisando = pisando;
    }

    public int getPerdida() {
        return perdida;
    }

    public void setPerdida(int perdida) {
        this.perdida = perdida;
    }

    public int getGolContra() {
        return golContra;
    }

    public void setGolContra(int golContra) {
        this.golContra = golContra;
    }

    public int getParadaContra() {
        return paradaContra;
    }

    public void setParadaContra(int paradaContra) {
        this.paradaContra = paradaContra;
    }

    public int getGolPenal() {
        return golPenal;
    }

    public void setGolPenal(int golPenal) {
        this.golPenal = golPenal;
    }

    public int getParadaPenal() {
        return paradaPenal;
    }

    public void setParadaPenal(int paradaPenal) {
        this.paradaPenal = paradaPenal;
    }
}
