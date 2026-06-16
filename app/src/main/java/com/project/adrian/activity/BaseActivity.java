package com.project.adrian.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.project.adrian.handbapp.R;

public class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupSystemWindows();
    }

    protected void setupSystemWindows() {
        Window window = getWindow();
        // Permitimos que el contenido se dibuje detrás de las barras del sistema
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.setStatusBarColor(Color.TRANSPARENT);
    }

    @Override
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        applyToolbarInsets();
    }

    @Override
    public void setContentView(View view) {
        super.setContentView(view);
        applyToolbarInsets();
    }

    @Override
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        super.setContentView(view, params);
        applyToolbarInsets();
    }

    private void applyToolbarInsets() {
        final View toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            ViewCompat.setOnApplyWindowInsetsListener(toolbar, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                
                // Calculamos la altura original de la Toolbar (normalmente 56dp)
                // Si la altura es 0 o wrap_content, usamos el valor por defecto de Android
                int toolbarHeight = v.getLayoutParams().height;
                if (toolbarHeight <= 0) {
                    // Valor por defecto aproximado de ?attr/actionBarSize
                    toolbarHeight = (int) (56 * getResources().getDisplayMetrics().density);
                }

                // Ajustamos la altura total de la Toolbar: Altura Original + Altura de la barra de estado
                v.getLayoutParams().height = toolbarHeight + systemBars.top;
                
                // Aplicamos el padding superior para empujar el título y botones hacia abajo
                v.setPadding(v.getPaddingLeft(), systemBars.top, v.getPaddingRight(), v.getPaddingBottom());
                
                v.requestLayout();
                return insets;
            });
        }

        View content = findViewById(android.R.id.content);
        if (content != null) {
            ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(0, 0, 0, systemBars.bottom);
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
