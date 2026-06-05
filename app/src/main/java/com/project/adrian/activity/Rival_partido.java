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

import com.project.adrian.activity.Activity_Partido;
import com.project.adrian.activity.Menu;
import com.project.adrian.entities.Jugador;
import com.project.adrian.entities.Partido;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Rival_partido extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        final ArrayList<Partido> arr2=new ArrayList<Partido>();
        final ArrayList<Jugador> arr=new ArrayList<Jugador>();

        try
        {
            ObjectInputStream ois=new ObjectInputStream(openFileInput("partidos.dat"));

            while (true) {
                Partido p = (Partido) ois.readObject();
                arr2.add(p);
            }


        }
        catch (Exception ex)
        {
            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
        }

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



        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rival_partido);

        Button aceptar=(Button)findViewById(R.id.bt_aceptar);
        Button cancelar=(Button)findViewById(R.id.bt_cancelar);
        final EditText rival=(EditText)findViewById(R.id.et_rival);
        final RadioButton rlocal=(RadioButton)findViewById(R.id.rb_local);
        final RadioButton rvisitante=(RadioButton)findViewById(R.id.rb_visitante);
        cancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(getApplicationContext(),Menu.class);
                finish();
                startActivity(i);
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
                        for(int j=0;j<arr.size();j++){
                            if(arr.get(j).getPosicion().equalsIgnoreCase("portero")){
                                convocados.add(arr.get(j));
                            }
                        }
                        for(int k=0;k<arr.size();k++){
                            if(!arr.get(k).getPosicion().equalsIgnoreCase("portero")){
                                convocados.add(arr.get(k));
                            }

                        }
                        p2.equipo=convocados;
                        System.out.print(p2.equipo.size());
                        p2.setNombreRival(rival.getText().toString());
                        System.out.print(arr.size());


                        try
                        {
                            ObjectOutputStream oos=new ObjectOutputStream(openFileOutput("partidos.dat", Context.MODE_PRIVATE));

                            for (int i = 0; i < arr2.size(); i++) {
                                oos.writeObject(arr2.get(i));
                            }
                            oos.writeObject(p2);
                            oos.close();


                        }
                        catch (Exception ex)
                        {
                            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
                        }


                        Intent i =new Intent(getApplicationContext(),Activity_Partido.class);
                        finish();
                        startActivity(i);

                    }
                }else{
                    Toast.makeText(getApplicationContext(), "POR FAVOR RELLENA TODOS LOS CAMPOS", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }
}
