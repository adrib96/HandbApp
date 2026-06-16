package com.project.adrian.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.project.adrian.activity.Activity_Partido;
import com.project.adrian.fragments.FragmentInsercion;
import com.project.adrian.handbapp.R;

public class DialogAccionesPortero extends DialogFragment implements View.OnClickListener {

    private int jugador;
    private FragmentInsercion fragment;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            jugador = getArguments().getInt("jugador");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Activity_Partido activity = (Activity_Partido) getActivity();
        if (activity != null) {
            fragment = activity.fragmentInsercion;
        }

        LayoutInflater inflater = LayoutInflater.from(requireContext());
        View view = inflater.inflate(R.layout.dialog_acciones_portero, null);

        setupClickListeners(view);

        return new AlertDialog.Builder(requireContext())
                .setView(view)
                .create();
    }

    private void setupClickListeners(View view) {
        int[] ids = {
                R.id.lay_gol, R.id.lay_parada, R.id.lay_fuera, R.id.lay_recu,
                R.id.lay_perdida, R.id.lay_amarilla, R.id.lay_2, R.id.lay_roja,
                R.id.lay_golcontra, R.id.lay_paradacontra, R.id.lay_golpenal, R.id.lay_paradapenal
        };

        for (int id : ids) {
            View v = view.findViewById(id);
            if (v != null) {
                v.setOnClickListener(this);
            }
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        int action = -1;

        if (id == R.id.lay_gol) action = 0;
        else if (id == R.id.lay_parada) action = 1;
        else if (id == R.id.lay_fuera) action = 2;
        else if (id == R.id.lay_recu) action = 3;
        else if (id == R.id.lay_perdida) action = 4;
        else if (id == R.id.lay_amarilla) action = 5;
        else if (id == R.id.lay_2) action = 6;
        else if (id == R.id.lay_roja) action = 7;
        else if (id == R.id.lay_golcontra) action = 9;
        else if (id == R.id.lay_paradacontra) action = 10;
        else if (id == R.id.lay_golpenal) action = 11;
        else if (id == R.id.lay_paradapenal) action = 12;

        if (action != -1 && fragment != null) {
            fragment.recibirDialogPortero(action, jugador);
        }
        dismiss();
    }
}
