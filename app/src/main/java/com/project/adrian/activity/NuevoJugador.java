package com.project.adrian.activity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NuevoJugador extends BaseActivity {

    private EditText etNombre, etDorsal;
    private Spinner spPosicion;
    private RadioGroup rgPerfil;
    
    private com.project.adrian.database.AppDatabase db;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nuevo_jugador);
        setupToolbar(R.id.toolbar, true);

        db = com.project.adrian.database.AppDatabase.getDatabase(this);

        etNombre = findViewById(R.id.et_nombre);
        etDorsal = findViewById(R.id.et_dorsal);
        spPosicion = findViewById(R.id.spinner);
        rgPerfil = findViewById(R.id.rg);

        findViewById(R.id.b_cancelar).setOnClickListener(v -> finish());
        findViewById(R.id.b_guardar).setOnClickListener(v -> guardarJugador());
    }

    private void guardarJugador() {
        String nombre = etNombre.getText().toString().trim();
        String dorsal = etDorsal.getText().toString().trim();
        
        if (nombre.isEmpty() || dorsal.isEmpty()) {
            Toast.makeText(this, "Nombre y Dorsal son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Jugador j = new Jugador();
        j.setNombre(nombre);
        j.setDorsal(dorsal);
        j.setPosicion(spPosicion.getSelectedItem().toString());
        
        int selectedProfileId = rgPerfil.getCheckedRadioButtonId();
        if (selectedProfileId == R.id.rb_zurdo) {
            j.setPerfil("Zurdo");
        } else {
            j.setPerfil("Diestro");
        }

        executor.execute(() -> {
            if (db.jugadorDao().getByDorsal(dorsal) != null) {
                runOnUiThread(() -> Toast.makeText(NuevoJugador.this, R.string.error_dorsal_existente, Toast.LENGTH_SHORT).show());
            } else {
                db.jugadorDao().insert(j);
                runOnUiThread(() -> {
                    Toast.makeText(NuevoJugador.this, "Jugador guardado", Toast.LENGTH_SHORT).show();
                    finish();
                });
            }
        });
    }
}
