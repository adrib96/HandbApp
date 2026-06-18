package com.project.adrian.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.project.adrian.handbapp.R;

public class Menu extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        setupToolbar(R.id.toolbar, false);

        findViewById(R.id.l_plantilla).setOnClickListener(view -> {
            Intent i = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(i);
        });

        findViewById(R.id.l_config).setOnClickListener(view -> {
            Intent i = new Intent(getApplicationContext(), Configuracion.class);
            startActivity(i);
        });

        findViewById(R.id.l_partidos).setOnClickListener(view -> 
            Toast.makeText(getApplicationContext(), R.string.proximamente, Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.l_nuevo).setOnClickListener(view -> {
            Intent i = new Intent(getApplicationContext(), Rival_partido.class);
            startActivity(i);
        });
    }
}
