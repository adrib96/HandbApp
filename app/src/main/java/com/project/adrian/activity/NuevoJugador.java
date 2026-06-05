package com.project.adrian.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.project.adrian.activity.MainActivity;
import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class NuevoJugador extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nuevo_jugador);
        Button cancelar=(Button)findViewById(R.id.b_cancelar);
        cancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(getApplicationContext(),MainActivity.class);
                finish();
                startActivity(i);
            }
        });


        final EditText nombre = (EditText) findViewById(R.id.et_nombre);
        final EditText apellidos = (EditText) findViewById(R.id.et_apellidos);
        final Spinner posicion = (Spinner) findViewById(R.id.spinner);
        final RadioGroup rg = (RadioGroup) findViewById(R.id.rg);
        final EditText dorsal=(EditText)findViewById(R.id.et_dorsal);


        String[] letra = {"", "Central", "Lateral", "Extremo", "Pivote", "Portero"};
        posicion.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, letra));

    //Lectura
        final ArrayList<Jugador> arr = new ArrayList<Jugador>();
        try {
            ObjectInputStream ois =
                    new ObjectInputStream(
                            openFileInput("prueba_int.dat"));

            while (true) {
                Jugador j2 = (Jugador) ois.readObject();
                arr.add(j2);
            }


        } catch (Exception ex) {
            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
        }


        //

    //Escritura
        Button guardar = (Button) findViewById(R.id.b_guardar);
        guardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (comprobar() == true) {
                    RadioButton rb = (RadioButton)findViewById(rg.getCheckedRadioButtonId());

                    Jugador j = new Jugador(nombre.getText() + " " + apellidos.getText(), posicion.getSelectedItem().toString(), rb.getText().toString(),dorsal.getText().toString());

                    try {

                        ObjectOutputStream oos =
                                new ObjectOutputStream(
                                        openFileOutput("prueba_int.dat", Context.MODE_PRIVATE));

                        arr.add(j);
                        for (int i = 0; i < arr.size(); i++) {


                            oos.writeObject(arr.get(i));
                        }
                        oos.close();
                    } catch (Exception ex) {
                        Log.e("Ficheros", "Error al escribir fichero a memoria interna");
                    }
                    Toast.makeText(getApplicationContext(), "Jugador añadido", Toast.LENGTH_LONG).show();
                    Intent i = new Intent(getApplicationContext(), MainActivity.class);
                    finish();
                    startActivity(i);
                }else{
                      Toast.makeText(getApplicationContext(), "Rellene todos los campos correctamente", Toast.LENGTH_LONG).show();
                }


            }
        });


    }

    public boolean comprobar() {
        boolean cnombre = false, capellidos = false, cposicion = false,cdorsal = false, cperfil = false;

        EditText nombre = (EditText) findViewById(R.id.et_nombre);
        EditText apellidos = (EditText) findViewById(R.id.et_apellidos);
        EditText dorsal = (EditText) findViewById(R.id.et_dorsal);
        Spinner posicion = (Spinner) findViewById(R.id.spinner);
        RadioButton diestro = (RadioButton) findViewById(R.id.rb_diestro);
        RadioButton zurdo = (RadioButton) findViewById(R.id.rb_zurdo);


        if (!nombre.getText().toString().equals("")) {
            cnombre = true;
        }
        if (!apellidos.getText().toString().equals("")) {
            capellidos = true;
        }
        if (!dorsal.getText().toString().equals("")) {
            cdorsal = true;
        }
        if (!posicion.getSelectedItem().toString().equals("")) {
            cposicion = true;
        }
        if (diestro.isChecked() == true || zurdo.isChecked() == true) {
            cperfil = true;
        }
        if (cnombre == true && capellidos == true && cdorsal == true && cperfil == true && cposicion == true) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event)
    {
        if ((keyCode == KeyEvent.KEYCODE_BACK))
        {
            Intent i=new Intent(getApplicationContext(),MainActivity.class);
            finish();
            startActivity(i);
            return true;

        }

        return super.onKeyDown(keyCode, event);
    }

}
