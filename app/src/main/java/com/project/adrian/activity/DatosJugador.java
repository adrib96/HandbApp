package com.project.adrian.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import com.project.adrian.database.AppDatabase;
import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DatosJugador extends BaseActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datos);
        setupToolbar(R.id.toolbar, true);

        db = AppDatabase.getDatabase(this);
        final String jugadorDorsal = getIntent().getStringExtra("jugador_dorsal");

        if (jugadorDorsal != null) {
            executor.execute(new Runnable() {
                @Override
                public void run() {
                    final Jugador j = db.jugadorDao().getByDorsal(jugadorDorsal);
                    if (j != null) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mostrarDatos(j);
                            }
                        });
                    }
                }
            });
        }
    }

    private void mostrarDatos(Jugador j) {
        TextView tv2_nombre=(TextView)findViewById(R.id.tv2_nombre);
        TextView tv2_posicion=(TextView)findViewById(R.id.tv2_posicion);
        TextView tv2_perfil=(TextView)findViewById(R.id.tv2_perfil);
        TextView tv_dorsal=(TextView)findViewById(R.id.tv_dorsal);

        ImageView camiseta=(ImageView)findViewById(R.id.imageView7);


        tv2_nombre.setText(j.nombre);
        tv2_posicion.setText(j.posicion);
        tv2_perfil.setText(j.perfil);
        tv_dorsal.setText(j.dorsal);
        if(j.posicion.equalsIgnoreCase("portero")){
            camiseta.setImageResource(R.drawable.sudadera);
        }else{
            camiseta.setImageResource(R.drawable.camiseta);
        }
    }
}
