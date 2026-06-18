package com.project.adrian.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import com.project.adrian.adapters.AdapterListJugadores;
import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends BaseActivity {
    private ListView list;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private com.project.adrian.database.AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setupToolbar(R.id.toolbar, true);

        db = com.project.adrian.database.AppDatabase.getDatabase(this);
        list = findViewById(R.id.list_jugadores);

        findViewById(R.id.layout_añadir).setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, NuevoJugador.class);
            startActivity(intent);
        });

        list.setOnItemClickListener((adapterView, view, i, l) -> {
            Jugador j = (Jugador) list.getItemAtPosition(i);
            Intent intent = new Intent(MainActivity.this, DatosJugador.class);
            intent.putExtra("jugador", j);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarJugadores();
    }

    private void cargarJugadores() {
        executor.execute(() -> {
            List<Jugador> jugadores = db.jugadorDao().getAll();
            runOnUiThread(() -> {
                AdapterListJugadores adapter = new AdapterListJugadores(MainActivity.this, 0, (ArrayList<Jugador>) jugadores);
                list.setAdapter(adapter);
            });
        });
    }
}
