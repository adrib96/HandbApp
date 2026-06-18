package com.project.adrian.activity;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.NumberPicker;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.project.adrian.entities.Partido;
import com.project.adrian.fragments.FragmentDatos;
import com.project.adrian.fragments.FragmentInsercion;
import com.project.adrian.fragments.FragmentMarcador;
import com.project.adrian.fragments.FragmentResumen;
import com.project.adrian.handbapp.R;
import com.project.adrian.interfaces.Comunicador;

import java.io.Serializable;
import java.util.ArrayList;

public class Activity_Partido extends BaseActivity implements Serializable, Comunicador {
    public FragmentMarcador fragmentMarcador = new FragmentMarcador();
    public FragmentDatos fragmentDatos = new FragmentDatos();
    public FragmentResumen fragmentResumen = new FragmentResumen();
    public FragmentInsercion fragmentInsercion = new FragmentInsercion();
    
    TextView tv_resulLocal, tv_resulVisitante;
    TextView tv_nomlocal, tv_nomvisitante;

    String tiempoActual = "00:00";
    boolean parado = true;
    Chronometer crono;
    long tiempo = 0;
    long MAXTIME = 1800000;
    boolean limiteAlcanzado = false;
    
    public Partido p;
    public int partidoId;
    private com.project.adrian.database.AppDatabase db;
    private final java.util.concurrent.ExecutorService executor = java.util.concurrent.Executors.newSingleThreadExecutor();
    private SectionsPagerAdapter mSectionsPagerAdapter;

    public FragmentDatos getFragmentDatos() {
        Fragment f = getSupportFragmentManager().findFragmentByTag("android:switcher:" + R.id.container + ":" + 1);
        return (f instanceof FragmentDatos fd) ? fd : fragmentDatos;
    }

    public FragmentResumen getFragmentResumen() {
        Fragment f = getSupportFragmentManager().findFragmentByTag("android:switcher:" + R.id.container + ":" + 2);
        return (f instanceof FragmentResumen fr) ? fr : fragmentResumen;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partido);
        setupToolbar(R.id.toolbar, true);

        db = com.project.adrian.database.AppDatabase.getDatabase(this);
        partidoId = getIntent().getIntExtra("partido_id", -1);

        executor.execute(() -> {
            if (partidoId != -1) {
                p = db.partidoDao().getById(partidoId);
            }
            
            if (p == null) {
                java.util.List<Partido> partidos = db.partidoDao().getAll();
                if (!partidos.isEmpty()) {
                    p = partidos.get(0);
                    partidoId = p.id;
                }
            }

            if (p != null) {
                java.util.List<com.project.adrian.entities.Jugador> equipo = db.jugadorDao().getJugadoresByPartido(partidoId);
                p.setEquipo(new ArrayList<>(equipo));
            }

            runOnUiThread(() -> {
                if (p != null) {
                    fragmentMarcador = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
                    if (fragmentMarcador != null && fragmentMarcador.getView() != null) {
                        tv_nomlocal = fragmentMarcador.getView().findViewById(R.id.tv_nomLocal);
                        tv_nomvisitante = fragmentMarcador.getView().findViewById(R.id.tv_nomVisitante);
                        tv_resulLocal = fragmentMarcador.getView().findViewById(R.id.tv_resulLocal);
                        tv_resulVisitante = fragmentMarcador.getView().findViewById(R.id.tv_resulVisitante);
                        crono = fragmentMarcador.getView().findViewById(R.id.cronometro);

                        if (p.equipoLocal) {
                            if (tv_nomlocal != null) tv_nomlocal.setText(R.string.tu_equipo);
                            if (tv_nomvisitante != null) tv_nomvisitante.setText(p.nombreRival);
                        } else {
                            if (tv_nomlocal != null) tv_nomlocal.setText(p.nombreRival);
                            if (tv_nomvisitante != null) tv_nomvisitante.setText(R.string.tu_equipo);
                        }
                        
                        setupCronometroLogic();
                    }
                    setupViewPager();
                }
            });
        });
    }

    private void setupCronometroLogic() {
        final Vibrator v = (Vibrator) getSystemService(VIBRATOR_SERVICE);
        if (crono != null) {
            crono.setBase(SystemClock.elapsedRealtime());

            crono.setOnClickListener(view -> {
                if (parado) {
                    if (limiteAlcanzado) {
                        limiteAlcanzado = false;
                        if (v != null) v.cancel();
                        if (tiempo >= MAXTIME) {
                            MAXTIME += 1800000;
                        }
                    }
                    crono.setBase(SystemClock.elapsedRealtime() - tiempo);
                    crono.start();
                    parado = false;
                } else {
                    crono.stop();
                    tiempo = SystemClock.elapsedRealtime() - crono.getBase();
                    parado = true;
                    tiempoActual = obtenTiempo();
                }
            });

            crono.setOnLongClickListener(view -> {
                mostrarDialogoAjusteTiempo();
                return true;
            });

            crono.setOnChronometerTickListener(chronometer -> {
                tiempoActual = crono.getText().toString();
                long limite = SystemClock.elapsedRealtime() - crono.getBase();

                if (v != null && limite > MAXTIME + 3000) {
                    v.cancel();
                }
                if (limite > MAXTIME && !limiteAlcanzado) {
                    if (v != null) v.vibrate(1500);
                    crono.stop();
                    limiteAlcanzado = true;
                    parado = true;
                    tiempo = limite;
                }
            });
        }
    }

    private void setupViewPager() {
        mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        ViewPager mViewPager = findViewById(R.id.container);
        mViewPager.setAdapter(mSectionsPagerAdapter);
        mViewPager.setOffscreenPageLimit(2);

        TabLayout tabLayout = findViewById(R.id.tabs);
        if (tabLayout != null) {
            mViewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
            tabLayout.addOnTabSelectedListener(new TabLayout.ViewPagerOnTabSelectedListener(mViewPager));
        }
    }

    private void mostrarDialogoAjusteTiempo() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_ajuste_tiempo, null);
        
        final NumberPicker npMinutos = dialogView.findViewById(R.id.np_minutos);
        final NumberPicker npSegundos = dialogView.findViewById(R.id.np_segundos);

        npMinutos.setMinValue(0);
        npMinutos.setMaxValue(60);
        npSegundos.setMinValue(0);
        npSegundos.setMaxValue(59);

        long tiempoActualMilis = parado ? tiempo : (SystemClock.elapsedRealtime() - crono.getBase());
        int minActuales = (int) (tiempoActualMilis / 1000) / 60;
        int segActuales = (int) (tiempoActualMilis / 1000) % 60;

        if (minActuales >= 60) {
            minActuales = 60;
            segActuales = 0;
            npSegundos.setMaxValue(0);
        }

        npMinutos.setValue(minActuales);
        npSegundos.setValue(segActuales);

        npMinutos.setOnValueChangedListener((picker, oldVal, newVal) -> {
            if (newVal == 60) {
                npSegundos.setValue(0);
                npSegundos.setMaxValue(0);
            } else if (npSegundos.getMaxValue() == 0) {
                npSegundos.setMaxValue(59);
            }
        });

        builder.setView(dialogView)
                .setTitle("Establecer tiempo")
                .setPositiveButton("Aceptar", (dialog, id) -> {
                    int minutos = npMinutos.getValue();
                    int segundos = npSegundos.getValue();

                    long totalMilis = (minutos * 60L + segundos) * 1000L;

                    crono.stop();
                    crono.setBase(SystemClock.elapsedRealtime() - totalMilis);
                    tiempo = totalMilis;
                    parado = true;
                    
                    MAXTIME = totalMilis < 1800000 ? 1800000 : 3600000;

                    limiteAlcanzado = totalMilis >= MAXTIME;
                    tiempoActual = String.format(java.util.Locale.getDefault(), "%02d:%02d", minutos, segundos);
                    
                    if (!limiteAlcanzado) {
                        Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
                        if (vibrator != null) vibrator.cancel();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    public void golLocal(){
        if (p != null) p.marcadorLocal++;
        FragmentMarcador fm = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
        if (fm != null) fm.sumarLocal();
    }
    
    @Override
    public void golVisitante(){
        if (p != null) p.marcadorVisitante++;
        FragmentMarcador fm = (FragmentMarcador) getSupportFragmentManager().findFragmentById(R.id.fragmentMarcador);
        if (fm != null) fm.sumarVisitante();
    }

    public String obtenTiempo(){
        if (crono == null) return tiempoActual;
        long currentMilis = parado ? tiempo : (SystemClock.elapsedRealtime() - crono.getBase());
        int minutes = (int) (currentMilis / 1000) / 60;
        int seconds = (int) (currentMilis / 1000) % 60;
        return String.format(java.util.Locale.getDefault(), "%02d:%02d", minutes, seconds);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_partido, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public class SectionsPagerAdapter extends FragmentPagerAdapter {
        public SectionsPagerAdapter(FragmentManager fm) {
            super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        }

        @NonNull
        @Override
        public Fragment getItem(int position) {
            return switch (position) {
                case 0 -> {
                    Bundle data = new Bundle();
                    data.putSerializable("partido", p);
                    fragmentInsercion.setArguments(data);
                    yield fragmentInsercion;
                }
                case 1 -> fragmentDatos;
                case 2 -> fragmentResumen;
                default -> new Fragment();
            };
        }

        @Override
        public int getCount() {
            return 3;
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return switch (position) {
                case 0 -> "Insercion";
                case 1 -> "Datos";
                case 2 -> "Resumen";
                default -> null;
            };
        }
    }
}
