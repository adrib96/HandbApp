package com.project.adrian.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.project.adrian.handbapp.R;

public class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupSystemWindows();
    }

    protected void setupSystemWindows() {
        Window window = getWindow();
        
        // 1. IMPORTANTE: Permitimos que el color de fondo se dibuje detrás de la barra de estado
        WindowCompat.setDecorFitsSystemWindows(window, false);
        
        // 2. Hacemos la barra de estado transparente para que se vea el azul de nuestra App detrás
        window.setStatusBarColor(android.graphics.Color.TRANSPARENT);
        
        // 3. Iconos blancos para que se vean sobre el azul
        new WindowInsetsControllerCompat(window, window.getDecorView()).setAppearanceLightStatusBars(false);
    }

    @Override
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        applyToolbarPadding();
    }

    @Override
    public void setContentView(View view) {
        super.setContentView(view);
        applyToolbarPadding();
    }

    @Override
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        super.setContentView(view, params);
        applyToolbarPadding();
    }

    /**
     * Este método busca la Toolbar y le añade un margen interno superior (padding)
     * igual al tamaño de la barra de notificaciones. Así el texto "Match" baja 
     * a su sitio pero el color azul sigue rellenando todo el fondo hasta arriba.
     */
    private void applyToolbarPadding() {
        final View toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(toolbar, (v, insets) -> {
                androidx.core.graphics.Insets systemBars = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars());
                
                // 1. Obtenemos la altura base de la Toolbar (normalmente 56dp)
                // Si no está definida, usamos un valor estándar por defecto
                int actionBarSize = (int) (56 * getResources().getDisplayMetrics().density);
                
                // 2. La nueva altura total será: Altura de la Toolbar + Altura de la barra de sistema
                ViewGroup.LayoutParams lp = v.getLayoutParams();
                if (lp != null) {
                    lp.height = actionBarSize + systemBars.top;
                    v.setLayoutParams(lp);
                }

                // 3. Aplicamos el padding superior para que el texto y botones bajen
                v.setPadding(v.getPaddingLeft(), systemBars.top, v.getPaddingRight(), v.getPaddingBottom());
                
                return insets;
            });
        }
    }

    protected void setupToolbar(int toolbarId, boolean showUpButton) {
        Toolbar toolbar = findViewById(toolbarId);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null && showUpButton) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setDisplayShowHomeEnabled(true);
            }
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
