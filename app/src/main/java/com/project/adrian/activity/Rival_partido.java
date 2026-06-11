package com.project.adrian.activity;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import com.project.adrian.database.AppDatabase;
import com.project.adrian.entities.EstadisticaJugador;
import com.project.adrian.entities.Jugador;
import com.project.adrian.entities.Partido;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Rival_partido extends BaseActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private AppDatabase db;
    private final ArrayList<Jugador> arrJugadores = new ArrayList<>();
    private final ArrayList<Partido> arrPartidos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rival_partido);
        setupToolbar(R.id.toolbar, true);
        
        db = AppDatabase.getDatabase(this);
        cargarDatos();

        Button aceptar=(Button)findViewById(R.id.bt_aceptar);
        Button cancelar=(Button)findViewById(R.id.bt_cancelar);
        final EditText rival=(EditText)findViewById(R.id.et_rival);
        final RadioButton rlocal=(RadioButton)findViewById(R.id.rb_local);
        final RadioButton rvisitante=(RadioButton)findViewById(R.id.rb_visitante);
        cancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        aceptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Partido p2;
                if (rlocal.isChecked() == true || rvisitante.isChecked() == true) {
                    if(!rival.getText().toString().equals("")){
                        p2=new  Partido();
                        if(rlocal.isChecked()==true) {
                            p2.setEquipoLocal(true);
                        }else{
                            p2.setEquipoLocal(false);
                        }
                        ArrayList<Jugador>convocados=new ArrayList<>();
                        for(int j=0;j<arrJugadores.size();j++){
                            if(arrJugadores.get(j).getPosicion().equalsIgnoreCase("portero")){
                                convocados.add(arrJugadores.get(j));
                            }
                        }
                        for(int k=0;k<arrJugadores.size();k++){
                            if(!arrJugadores.get(k).getPosicion().equalsIgnoreCase("portero")){
                                convocados.add(arrJugadores.get(k));
                            }

                        }
                        p2.equipo=convocados;
                        p2.setNombreRival(rival.getText().toString());


                        final Partido finalP = p2;
                        executor.execute(new Runnable() {
                            @Override
                            public void run() {
                                // Insertar partido y obtener su ID
                                long partidoId = db.partidoDao().insert(finalP);
                                
                                // Crear estadísticas iniciales para cada convocado
                                for (Jugador jug : convocados) {
                                    boolean esPortero = jug.getPosicion().equalsIgnoreCase("portero");
                                    EstadisticaJugador stats = new EstadisticaJugador((int)partidoId, jug.getDorsal(), esPortero);
                                    db.estadisticaDao().insert(stats);
                                }

                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Intent i = new Intent(getApplicationContext(), Activity_Partido.class);
                                        i.putExtra("partido_id", (int)partidoId);
                                        finish();
                                        startActivity(i);
                                    }
                                });
                            }
                        });

                    }
                }else{
                    Toast.makeText(getApplicationContext(), "POR FAVOR RELLENA TODOS LOS CAMPOS", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }

    private void cargarDatos() {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                // Cargar jugadores de Room
                List<Jugador> jugadores = db.jugadorDao().getAll();
                arrJugadores.clear();
                arrJugadores.addAll(jugadores);

                // Cargar partidos de fichero (por ahora)
                try {
                    ObjectInputStream ois = new ObjectInputStream(openFileInput("partidos.dat"));
                    arrPartidos.clear();
                    while (true) {
                        Partido p = (Partido) ois.readObject();
                        arrPartidos.add(p);
                    }
                } catch (Exception ex) {
                    Log.e("Ficheros", "Error al leer fichero de partidos");
                }
            }
        });
    }
}
