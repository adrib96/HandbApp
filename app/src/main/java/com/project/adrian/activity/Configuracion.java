 package com.project.adrian.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;

import com.project.adrian.handbapp.R;

import java.io.ObjectOutputStream;
import java.util.Locale;

public class Configuracion extends AppCompatActivity {

    private static Locale locale;
    private static Configuration config = new Configuration();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracion);

        LinearLayout lb=(LinearLayout)findViewById(R.id.l_borrar);
        LinearLayout li=(LinearLayout)findViewById(R.id.l_idioma);


        lb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AlertDialog.Builder builder = new AlertDialog.Builder(Configuracion.this);
                builder.setMessage(R.string.dialog_estasSeguro)
                        .setPositiveButton(R.string.dialog_aceptar, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                                try {

                                    ObjectOutputStream oos =
                                            new ObjectOutputStream(
                                                    openFileOutput("prueba_int.dat", Context.MODE_PRIVATE));
                                    oos.close();



                                } catch (Exception ex) {
                                    Log.e("Ficheros", "Error al escribir fichero a memoria interna");
                                }

                            }
                        })
                        .setNegativeButton(R.string.dialog_cancelar, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                            }
                        });
                AlertDialog ad=builder.create();
                ad.show();
                // Create the AlertDialog object and return it



            }
        });




        li.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                AlertDialog.Builder builder = new AlertDialog.Builder(Configuracion.this);

                final String[] items = new String[2];

                items[0] ="Español";
                items[1] ="English";


                builder.setTitle(R.string.dialog_idioma)
                        .setSingleChoiceItems(items, 0, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                                switch(which){
                                    case 0:
                                        locale = new Locale("es");
                                        config.locale =locale;
                                        break;
                                    case 1:
                                        locale = new Locale("en");
                                        config.locale =locale;
                                        break;

                                }
                                getResources().updateConfiguration(config, null);
                                Intent refresh = new Intent(Configuracion.this, Configuracion.class);
                                startActivity(refresh);
                                finish();


                            }
                        });


                AlertDialog ad=builder.create();
                ad.show();
            }



            }
        );



    }
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK)) {
            Intent i = new Intent(getApplicationContext(), Menu.class);
            finish();
            startActivity(i);
            return true;

        }

        return super.onKeyDown(keyCode, event);
    }
}
