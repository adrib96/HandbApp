package com.project.adrian.activity;

import android.content.Intent;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.project.adrian.handbapp.R;

public class Inicio extends AppCompatActivity {
    private static int SPLASH_TIME=3500;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);
        //getActionBar().hide();


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i=new Intent(Inicio.this,Menu.class);
                startActivity(i);
                finish();
            }
        },SPLASH_TIME);
    }
}
