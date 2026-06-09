package com.project.adrian.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.project.adrian.handbapp.R;

public class Menu extends BaseActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        setupToolbar(R.id.toolbar, false);

        LinearLayout lplantilla=(LinearLayout) findViewById(R.id.l_plantilla);
        lplantilla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(i);

            }
        });


        LinearLayout lconfig=(LinearLayout) findViewById(R.id.l_config);
        lconfig.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(getApplicationContext(),Configuracion.class);
                startActivity(i);
            }
        });

        LinearLayout lpartidos=(LinearLayout) findViewById(R.id.l_partidos);
        lpartidos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(), "Proximamente", Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayout lnuevo=(LinearLayout) findViewById(R.id.l_nuevo);
        lnuevo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(getApplicationContext(),Rival_partido.class);
                startActivity(i);
            }
        });
    }
}
