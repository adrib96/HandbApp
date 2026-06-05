package com.project.adrian.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import com.project.adrian.entities.Jugador;
import com.project.adrian.handbapp.R;

import java.io.ObjectInputStream;
import java.util.ArrayList;

public class DatosJugador extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datos);

        int posicion=getIntent().getIntExtra("jugador",0);


        final ArrayList<Jugador> arr=new ArrayList<Jugador>();
        try
        {
            ObjectInputStream ois =
                    new ObjectInputStream(
                            openFileInput("prueba_int.dat"));

            while (true) {
                Jugador j = (Jugador) ois.readObject();
                arr.add(j);
            }


        }
        catch (Exception ex)
        {
            Log.e("Ficheros", "Error al leer fichero desde memoria interna");
        }

        Jugador j=arr.get(posicion);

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
