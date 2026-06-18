package com.project.adrian.activity;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.cardview.widget.CardView;

import com.project.adrian.handbapp.R;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Configuracion extends BaseActivity {

    private com.project.adrian.database.AppDatabase db;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracion);
        setupToolbar(R.id.toolbar, true);

        db = com.project.adrian.database.AppDatabase.getDatabase(this);

        View lBorrar = findViewById(R.id.l_borrar);
        lBorrar.setOnClickListener(view -> mostrarDialogoBorrar());

        View lIdioma = findViewById(R.id.l_idioma);
        lIdioma.setOnClickListener(view -> mostrarDialogoIdioma());
    }

    private void mostrarDialogoBorrar() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.tv_borrar)
                .setMessage(R.string.dialog_estasSeguro)
                .setPositiveButton(R.string.dialog_aceptar, (dialog, which) -> {
                    executor.execute(() -> {
                        db.clearAllTables();
                        runOnUiThread(() -> Toast.makeText(Configuracion.this, "Registros eliminados", Toast.LENGTH_SHORT).show());
                    });
                })
                .setNegativeButton(R.string.dialog_cancelar, null)
                .show();
    }

    private void mostrarDialogoIdioma() {
        final String[] idiomas = {"Español", "English"};
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_idioma)
                .setItems(idiomas, (dialog, which) -> {
                    // Lógica para cambiar idioma si se requiere en el futuro
                    Toast.makeText(Configuracion.this, "Seleccionado: " + idiomas[which], Toast.LENGTH_SHORT).show();
                })
                .show();
    }
}
