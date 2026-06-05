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
import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity{


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final ArrayList<Jugador> arr=new ArrayList<Jugador>();
        try
        {
            ObjectInputStream ois=new ObjectInputStream(openFileInput("prueba_int.dat"));

            while (true) {
                Jugador j = (Jugador) ois.readObject();
                arr.add(j);
            }


        }
        catch (Exception ex)
        {
            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
        }


        MyArrayAdapter maa=new MyArrayAdapter(this,0,arr);

        ListView l=(ListView)findViewById(R.id.list_jugadores);
        l.setAdapter(maa);









        l.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                int seleccionado =position;
                Intent intent=new Intent(getApplicationContext(),DatosJugador.class);
                intent.putExtra("jugador",seleccionado);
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

                                arr.remove(posicion);
                                try {

                                    ObjectOutputStream oos =
                                            new ObjectOutputStream(
                                                    openFileOutput("prueba_int.dat", Context.MODE_PRIVATE));

                                    for (int i = 0; i < arr.size(); i++) {


                                        oos.writeObject(arr.get(i));
                                    }
                                    oos.close();
                                } catch (Exception ex) {
                                    Log.e("Ficheros", "Error al escribir fichero a memoria interna");
                                }
                                Intent i=new Intent(getApplicationContext(),MainActivity.class);
                                finish();
                                startActivity(i);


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
                finish();
                startActivity(i);

            }
        });






    }
}
