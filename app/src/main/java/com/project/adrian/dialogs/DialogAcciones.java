package com.project.adrian.dialogs;


import android.app.Dialog;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AlertDialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;


import com.project.adrian.fragments.FragmentInsercion;
import com.project.adrian.handbapp.R;

public class DialogAcciones extends DialogFragment {


    public int jugador;

    int c;

    public int getC(){
        return c;
    }
    public void setC(int c){
        this.c=c;
    }


    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
         LayoutInflater inflater = getActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_acciones, null);

        final int jugador=getArguments().getInt("jugador");
        final FragmentInsercion fragment=(FragmentInsercion) getArguments().getSerializable("fragment");


        AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());

        builder.setView(view);

        LinearLayout lay_gol,lay_parada,lay_fuera,lay_recu,lay_blocaje,lay_ataque,lay_pasos,lay_pisando,lay_perdida,lay_ataque2,lay_amarilla,lay_2,lay_roja,lay_azul;
        lay_gol=(LinearLayout)view.findViewById(R.id.lay_gol);
        lay_gol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(0,jugador);
                dismiss();
            }
        });
        lay_parada=(LinearLayout)view.findViewById(R.id.lay_parada);
        lay_parada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(1,jugador);
                dismiss();
            }
        });
        lay_fuera=(LinearLayout)view.findViewById(R.id.lay_fuera);
        lay_fuera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(2,jugador);
                dismiss();
            }
        });
        lay_recu=(LinearLayout)view.findViewById(R.id.lay_recu);
        lay_recu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(3,jugador);
                dismiss();
            }
        });
        lay_blocaje=(LinearLayout)view.findViewById(R.id.lay_blocaje);
        lay_blocaje.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(4,jugador);
                dismiss();
            }
        });
        lay_ataque=(LinearLayout)view.findViewById(R.id.lay_ataque);
        lay_ataque.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(5,jugador);
                dismiss();
            }
        });
        lay_pasos=(LinearLayout)view.findViewById(R.id.lay_pasos);
        lay_pasos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(6,jugador);
                dismiss();
            }
        });
        lay_pisando=(LinearLayout)view.findViewById(R.id.lay_pisando);
        lay_pisando.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(7,jugador);
                dismiss();
            }
        });
        lay_perdida=(LinearLayout)view.findViewById(R.id.lay_perdida);
        lay_perdida.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(8,jugador);
                dismiss();
            }
        });
        lay_ataque2=(LinearLayout)view.findViewById(R.id.lay_ataque2);
        lay_ataque2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(9,jugador);
                dismiss();
            }
        });
        lay_amarilla=(LinearLayout)view.findViewById(R.id.lay_amarilla);
        lay_amarilla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(10,jugador);
                dismiss();
            }
        });
        lay_2=(LinearLayout)view.findViewById(R.id.lay_2);
        lay_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(11,jugador);
                dismiss();
            }
        });
        lay_roja=(LinearLayout)view.findViewById(R.id.lay_roja);
        lay_roja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(12,jugador);
                dismiss();
            }
        });
        lay_azul=(LinearLayout)view.findViewById(R.id.lay_azul);
        lay_azul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fragment.recibirDialog(13,jugador);
                dismiss();
            }
        });


        //////


        return builder.create();
    /////////
    }


}
