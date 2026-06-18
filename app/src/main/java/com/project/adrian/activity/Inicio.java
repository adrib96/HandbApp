package com.project.adrian.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import com.project.adrian.handbapp.R;

public class Inicio extends BaseActivity {
    private static final int SPLASH_TIME = 3500;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent i = new Intent(Inicio.this, Menu.class);
            startActivity(i);
            finish();
        }, SPLASH_TIME);
    }
}
