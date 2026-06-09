package com.project.adrian.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;

import com.project.adrian.adapters.MyArrayAdapter;
import com.project.adrian.database.AppDatabase;
import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends BaseActivity{
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private MyArrayAdapter maa;
    private final ArrayList<Jugador> jugadoresList = new ArrayList<>();
    private AppDatabase db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setupToolbar(R.id.toolbar, true);
        
        db = AppDatabase.getDatabase(this);
        maa = new MyArrayAdapter(this, 0, jugadoresList);

        ListView l=(ListView)findViewById(R.id.list_jugadores);
        l.setAdapter(maa);

        l.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                Jugador seleccionado = jugadoresList.get(position);
                Intent intent = new Intent(getApplicationContext(), DatosJugador.class);
                intent.putExtra("jugador_dorsal", seleccionado.getDorsal());
                startActivity(intent);
            }
        });
        l.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                final int posicion=i;
                final CharSequence[] items = new CharSequence[1];

                items[0] = "Eliminar";


                builder.setItems(items, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                final Jugador aEliminar = jugadoresList.get(posicion);
                                executor.execute(new Runnable() {
                                    @Override
                                    public void run() {
                                        db.jugadorDao().delete(aEliminar);
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                cargarJugadores();
                                            }
                                        });
                                    }
                                });
                            }
                        });

                AlertDialog ad=builder.create();
                ad.show();

                return true;
            }
        });










        LinearLayout ll=(LinearLayout) findViewById(R.id.layout_añadir);
        ll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(),NuevoJugador.class);
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarJugadores();
    }

    private void cargarJugadores() {
        executor.execute(new Runnable() {
            @Override
            public void run() {
                final List<Jugador> jugadores = db.jugadorDao().getAll();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        jugadoresList.clear();
                        jugadoresList.addAll(jugadores);
                        maa.notifyDataSetChanged();
                    }
                });
            }
        });
    }
}
