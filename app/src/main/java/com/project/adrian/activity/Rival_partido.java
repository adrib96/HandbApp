package com.project.adrian.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import com.project.adrian.entities.Partido;
import com.project.adrian.handbapp.R;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Rival_partido extends BaseActivity {

    private EditText etRival;
    private RadioButton rbLocal;
    private com.project.adrian.database.AppDatabase db;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rival_partido);
        setupToolbar(R.id.toolbar, true);

        db = com.project.adrian.database.AppDatabase.getDatabase(this);
        etRival = findViewById(R.id.et_rival);
        rbLocal = findViewById(R.id.rb_local);

        findViewById(R.id.bt_cancelar).setOnClickListener(v -> finish());
        findViewById(R.id.bt_aceptar).setOnClickListener(v -> confirmarPartido());
    }

    private void confirmarPartido() {
        String rival = etRival.getText().toString().trim();
        if (rival.isEmpty()) {
            Toast.makeText(this, "Introduce el nombre del rival", Toast.LENGTH_SHORT).show();
            return;
        }

        executor.execute(() -> {
            Partido p = new Partido();
            p.nombreRival = rival;
            p.equipoLocal = rbLocal.isChecked();
            p.marcadorLocal = 0;
            p.marcadorVisitante = 0;
            
            long id = db.partidoDao().insert(p);
            int partidoId = (int) id;

            // Asociar todos los jugadores existentes al nuevo partido
            java.util.List<com.project.adrian.entities.Jugador> todosLosJugadores = db.jugadorDao().getAll();
            for (com.project.adrian.entities.Jugador j : todosLosJugadores) {
                String pos = j.posicion != null ? j.posicion.toLowerCase() : "";
                boolean esPortero = pos.contains("portero") || pos.contains("portera");
                
                com.project.adrian.entities.EstadisticaJugador stats = 
                    new com.project.adrian.entities.EstadisticaJugador(partidoId, j.dorsal, esPortero);
                db.estadisticaDao().insert(stats);
            }
            
            runOnUiThread(() -> {
                Intent intent = new Intent(Rival_partido.this, Activity_Partido.class);
                intent.putExtra("partido_id", partidoId);
                startActivity(intent);
                finish();
            });
        });
    }
}
