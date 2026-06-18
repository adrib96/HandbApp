package com.project.adrian.activity;

import android.os.Bundle;
import android.widget.TextView;

import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

public class DatosJugador extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datos);
        setupToolbar(R.id.toolbar, true);

        Jugador j = (Jugador) getIntent().getSerializableExtra("jugador");
        if (j != null) {
            ((TextView) findViewById(R.id.tv2_nombre)).setText(j.getNombre());
            ((TextView) findViewById(R.id.tv_dorsal)).setText(j.getDorsal());
            ((TextView) findViewById(R.id.tv2_posicion)).setText(j.getPosicion());
            ((TextView) findViewById(R.id.tv2_perfil)).setText(j.getPerfil());

            // Actualizar imagen de camiseta según posición
            android.widget.ImageView ivCamiseta = findViewById(R.id.imageView7);
            String pos = j.getPosicion() != null ? j.getPosicion().toLowerCase() : "";
            if (pos.contains("portero") || pos.contains("portera")) {
                ivCamiseta.setImageResource(R.drawable.camiseta_portero_moderna);
            } else {
                ivCamiseta.setImageResource(R.drawable.camiseta_moderna);
            }
        }
    }
}
